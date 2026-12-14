package com.example.movera.screen.actormoviesscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movera.api.Resource
import com.example.movera.data.local.BookmarkDao
import com.example.movera.data.local.BookmarkedMovieEntity
import com.example.movera.model.PersonMoviesResponseModel
import com.example.movera.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ActorMoviesViewModel @Inject constructor(
    private val repository: AppRepository,
    private val bookmarkDao: BookmarkDao
) : ViewModel() {

    private val _actorMoviesUiState = MutableStateFlow(ActorMoviesUiState())
    val actorMoviesUiState: StateFlow<ActorMoviesUiState> get() = _actorMoviesUiState

    init {
        observeBookmarkedMovies()
    }

    private fun observeBookmarkedMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            bookmarkDao.getAllBookmarkedMovies().collect { movies ->
                val ids = movies.map { it.id }.toSet()
                _actorMoviesUiState.update { state ->
                    state.copy(bookmarkedIds = ids)
                }
            }
        }
    }

    fun getActorMovies(personId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getActorMovies(personId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _actorMoviesUiState.update {
                            it.copy(isLoading = true, errorMessage = null)
                        }
                    }

                    is Resource.Error -> {
                        _actorMoviesUiState.update {
                            it.copy(isLoading = false, errorMessage = resource.message)
                        }
                    }

                    is Resource.Success -> {
                        _actorMoviesUiState.update {
                            it.copy(
                                isLoading = false,
                                personId = personId,
                                actorMovies = resource.data,
                                actorMovieDetail = resource.data,
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    fun loadActorMovieData(personId: Int) {
        getActorMovies(personId)
    }

    fun onEvent(event: ActorMoviesEvent) {
        when (event) {
            is ActorMoviesEvent.LoadActorMovies -> getActorMovies(event.personId)
            is ActorMoviesEvent.GetActorMovies -> getActorMovies(event.personId)
            ActorMoviesEvent.ToggleBookmark -> {
                _actorMoviesUiState.update { it.copy(isBookmarked = !it.isBookmarked) }
            }
            ActorMoviesEvent.ToggleOverview -> {
                _actorMoviesUiState.update { it.copy(isOverviewExpanded = !it.isOverviewExpanded) }
            }
            is ActorMoviesEvent.OnBookmarkClick -> {
                if (event.movieId == 0) return
                viewModelScope.launch(Dispatchers.IO) {
                    val isBookmarked = event.movieId in _actorMoviesUiState.value.bookmarkedIds
                    if (isBookmarked) {
                        bookmarkDao.deleteMovieById(event.movieId)
                    } else {
                        val entity = BookmarkedMovieEntity(
                            id = event.movieId,
                            title = event.title,
                            posterPath = event.posterPath,
                            voteAverage = event.voteAverage
                        )
                        bookmarkDao.insertMovie(entity)
                    }
                }
            }
            ActorMoviesEvent.BackClick -> Unit
            else -> {}
        }
    }
}

data class ActorMoviesUiState(
    val personId: Int = 0,
    val isLoading: Boolean = false,
    val actorMovieDetail: PersonMoviesResponseModel? = null,
    val bookmarkedIds: Set<Int> = emptySet(),
    val isMoviesLoading: Boolean = false,
    val actorMovies: PersonMoviesResponseModel? = null,
    val isBookmarked: Boolean = false,
    val isOverviewExpanded: Boolean = false,
    val errorMessage: String? = null
)

sealed interface ActorMoviesEvent {
    data class LoadActorMovies(val personId: Int) : ActorMoviesEvent
    data object ToggleBookmark : ActorMoviesEvent
    data class OnBookmarkClick(
        val movieId: Int,
        val title: String,
        val posterPath: String?,
        val voteAverage: Double
    ) : ActorMoviesEvent
    data class GetActorMovies(val personId: Int) : ActorMoviesEvent
    data object ToggleOverview : ActorMoviesEvent
    data object BackClick : ActorMoviesEvent
}