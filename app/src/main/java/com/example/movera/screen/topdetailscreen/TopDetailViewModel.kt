package com.example.movera.screen.topdetailscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movera.api.Resource
import com.example.movera.data.local.BookmarkDao
import com.example.movera.data.local.BookmarkedMovieEntity
import com.example.movera.model.MovieResponseModel
import com.example.movera.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TopDetailViewModel @Inject constructor(
    private val repository: AppRepository,
    private val bookmarkDao: BookmarkDao
) : ViewModel() {

    private val _topDetailUiState = MutableStateFlow(TopDetailUiState())
    val topDetailUiState: StateFlow<TopDetailUiState> get() = _topDetailUiState

    init {
        observeBookmarkedMovies()
    }

    private fun observeBookmarkedMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            bookmarkDao.getAllBookmarkedMovies()
                .map { entities -> entities.map { it.id }.toSet() }
                .collect { bookmarkedIds ->
                    _topDetailUiState.update {
                        it.copy(bookmarkedMovieIds = bookmarkedIds)
                    }
                }
        }
    }

    private fun toggleBookmark(movie: MovieResponseModel) {
        val movieId = movie.id ?: return
        viewModelScope.launch(Dispatchers.IO) {
            val isAlreadyBookmarked = _topDetailUiState.value.bookmarkedMovieIds.contains(movieId)
            if (isAlreadyBookmarked) {
                bookmarkDao.deleteMovieById(movieId)
            } else {
                val entity = BookmarkedMovieEntity(
                    id = movieId,
                    title = movie.title.orEmpty(),
                    posterPath = movie.posterPath,
                    voteAverage = movie.voteAverage ?: 0.0
                )
                bookmarkDao.insertMovie(entity)
            }
        }
    }

    fun getPlayingMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getPlayingMovies().collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        _topDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading -> {
                        _topDetailUiState.update {
                            it.copy(isLoading = true)
                        }
                    }

                    is Resource.Success -> {
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _topDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                playingMovies = movies,
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    fun getPopulaMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getPopulaMovies().collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        _topDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading -> {
                        _topDetailUiState.update {
                            it.copy(isLoading = true)
                        }
                    }

                    is Resource.Success -> {
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _topDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                popularMovies = movies,
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    fun getTopMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getTopMovies().collect { resource ->
                when (resource) {
                    is Resource.Error -> {
                        _topDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading -> {
                        _topDetailUiState.update {
                            it.copy(isLoading = true)
                        }
                    }

                    is Resource.Success -> {
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _topDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                topMovies = movies,
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    fun onEvent(event: TopDetailEvent) {
        when (event) {
            TopDetailEvent.getPopulaMovies -> getPopulaMovies()
            TopDetailEvent.getTopMovies -> getTopMovies()
            TopDetailEvent.getPlayingMovies -> getPlayingMovies()
            is TopDetailEvent.ToggleBookmark -> toggleBookmark(event.movie)
            else -> {}
        }
    }
}

data class TopDetailUiState(
    val searching_product: String = "",
    val popularMovies: List<MovieResponseModel> = emptyList(),
    val playingMovies: List<MovieResponseModel> = emptyList(),
    val topMovies: List<MovieResponseModel> = emptyList(),
    val bookmarkedMovieIds: Set<Int> = emptySet(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

sealed interface TopDetailEvent {
    object getPopulaMovies : TopDetailEvent
    object getPlayingMovies : TopDetailEvent
    object getTopMovies : TopDetailEvent
    object HomeClick : TopDetailEvent
    data class OnChangeSearchingMovie(val searching_movie: String) : TopDetailEvent
    data class ToggleBookmark(val movie: MovieResponseModel) : TopDetailEvent
}