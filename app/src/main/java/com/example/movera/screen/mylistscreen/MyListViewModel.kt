package com.example.movera.screen.mylistscreen


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movera.data.local.BookmarkDao
import com.example.movera.data.local.BookmarkedMovieEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyListViewModel @Inject constructor(
    private val bookmarkDao: BookmarkDao
) : ViewModel() {

    private val _uiState = MutableStateFlow(MyListUiState())
    val uiState: StateFlow<MyListUiState> get() = _uiState

    init {
        observeBookmarkedMovies()
    }

    private fun observeBookmarkedMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            bookmarkDao.getAllBookmarkedMovies().collect { movies ->
                _uiState.update { state ->
                    state.copy(
                        movies = movies,
                        isEmpty = movies.isEmpty()
                    )
                }
            }
        }
    }

    fun onEvent(event: MyListEvent) {
        when (event) {
            is MyListEvent.RemoveMovie -> {
                viewModelScope.launch(Dispatchers.IO) {
                    bookmarkDao.deleteMovieById(event.movieId)
                }
            }
            is MyListEvent.MovieClick -> Unit
            MyListEvent.BackClick -> Unit
        }
    }
}

data class MyListUiState(
    val movies: List<BookmarkedMovieEntity> = emptyList(),
    val isEmpty: Boolean = true
)

sealed interface MyListEvent {
    data class MovieClick(val movieId: Int) : MyListEvent
    data class RemoveMovie(val movieId: Int) : MyListEvent
    data object BackClick : MyListEvent
}