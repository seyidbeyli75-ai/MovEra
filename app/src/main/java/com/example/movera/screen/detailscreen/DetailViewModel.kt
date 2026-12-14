package com.example.movera.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movera.api.Resource
import com.example.movera.data.local.BookmarkDao
import com.example.movera.data.local.BookmarkedMovieEntity
import com.example.movera.model.CreditsResponseModel
import com.example.movera.model.DetailResponseModel
import com.example.movera.model.VideoResponseModel
import com.example.movera.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    private val repository: AppRepository,
    private val bookmarkDao: BookmarkDao
) : ViewModel() {

    private val _detailUiState = MutableStateFlow(DetailUiState())
    val detailUiState: StateFlow<DetailUiState> get() = _detailUiState

    private var bookmarkedIds: Set<Int> = emptySet()

    init {
        observeBookmarkedMovies()
    }

    private fun observeBookmarkedMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            bookmarkDao.getAllBookmarkedMovies().collect { movies ->
                bookmarkedIds = movies.map { it.id }.toSet()
                syncBookmarkState()
            }
        }
    }

    private fun syncBookmarkState() {
        _detailUiState.update { state ->
            val currentId = state.movieDetail?.id ?: state.movieId
            state.copy(isBookmarked = currentId != 0 && currentId in bookmarkedIds)
        }
    }

    fun getMovieDetail(movieId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getMovieDetail(movieId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _detailUiState.update {
                            it.copy(isLoading = true, errorMessage = null)
                        }
                    }

                    is Resource.Error -> {
                        _detailUiState.update {
                            it.copy(isLoading = false, errorMessage = resource.message)
                        }
                    }

                    is Resource.Success -> {
                        val detail = resource.data
                        val resolvedId = detail?.id ?: movieId
                        _detailUiState.update {
                            it.copy(
                                isLoading = false,
                                movieId = resolvedId,
                                movieDetail = detail,
                                isBookmarked = resolvedId != 0 && resolvedId in bookmarkedIds,
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    fun getMovieCredits(movieId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getMovieCredits(movieId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _detailUiState.update { it.copy(isCreditsLoading = true) }
                    }

                    is Resource.Error -> {
                        _detailUiState.update { it.copy(isCreditsLoading = false) }
                    }

                    is Resource.Success -> {
                        _detailUiState.update {
                            it.copy(
                                isCreditsLoading = false,
                                credits = resource.data
                            )
                        }
                    }
                }
            }
        }
    }

    fun getMovieVideos(movieId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getMovieVideos(movieId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _detailUiState.update { it.copy(isVideosLoading = true) }
                    }

                    is Resource.Error -> {
                        _detailUiState.update { it.copy(isVideosLoading = false) }
                    }

                    is Resource.Success -> {
                        _detailUiState.update {
                            it.copy(
                                isVideosLoading = false,
                                videos = resource.data
                            )
                        }
                    }
                }
            }
        }
    }

    fun loadAllMovieData(movieId: Int) {
        getMovieDetail(movieId)
        getMovieCredits(movieId)
        getMovieVideos(movieId)
    }

    private fun toggleBookmark() {
        val currentState = _detailUiState.value
        val detail = currentState.movieDetail
        val targetId = detail?.id ?: currentState.movieId
        if (targetId == 0) return

        viewModelScope.launch(Dispatchers.IO) {
            if (targetId in bookmarkedIds) {
                bookmarkDao.deleteMovieById(targetId)
            } else if (detail != null) {
                val entity = BookmarkedMovieEntity(
                    id = targetId,
                    title = detail.title.orEmpty(),
                    posterPath = detail.posterPath,
                    voteAverage = detail.voteAverage ?: 0.0
                )
                bookmarkDao.insertMovie(entity)
            }
        }
    }

    fun onEvent(event: DetailEvent) {
        when (event) {
            is DetailEvent.GetMovieDetail -> getMovieDetail(event.movieId)
            is DetailEvent.GetMovieCredits -> getMovieCredits(event.movieId)
            is DetailEvent.GetMovieVideos -> getMovieVideos(event.movieId)
            is DetailEvent.LoadMovieDetails -> loadAllMovieData(event.movieId)
            DetailEvent.ToggleBookmark -> toggleBookmark()
            DetailEvent.ToggleOverview -> {
                _detailUiState.update { it.copy(isOverviewExpanded = !it.isOverviewExpanded) }
            }
            DetailEvent.CommentClick -> Unit
            DetailEvent.BackClick -> Unit
            else -> {}
        }
    }
}

data class DetailUiState(
    val movieId: Int = 0,
    val movieDetail: DetailResponseModel? = null,
    val credits: CreditsResponseModel? = null,
    val videos: VideoResponseModel? = null,
    val isLoading: Boolean = false,
    val isCreditsLoading: Boolean = false,
    val isVideosLoading: Boolean = false,
    val isBookmarked: Boolean = false,
    val isOverviewExpanded: Boolean = false,
    val errorMessage: String? = null
)

sealed interface DetailEvent {
    data class GetMovieDetail(val movieId: Int) : DetailEvent
    data class GetMovieCredits(val movieId: Int) : DetailEvent
    data class GetMovieVideos(val movieId: Int) : DetailEvent
    data class ActorClick(val personId: Int) : DetailEvent
    data class LoadMovieDetails(val movieId: Int) : DetailEvent
    data object ToggleBookmark : DetailEvent
    data object ToggleOverview : DetailEvent
    data object CommentClick : DetailEvent
    data object BackClick : DetailEvent
}