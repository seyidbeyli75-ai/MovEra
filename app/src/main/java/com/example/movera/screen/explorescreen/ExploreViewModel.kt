package com.example.movera.screen.explorescreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movera.api.Resource
import com.example.movera.model.MovieResponseModel
import com.example.movera.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import kotlin.collections.orEmpty

@HiltViewModel
class ExploreViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {


    private val _exploreUiState= MutableStateFlow<ExploreUiState>(ExploreUiState())
    val exploreUiState: StateFlow<ExploreUiState> get()= _exploreUiState


    fun getPlayingMovies(){
        viewModelScope.launch ( Dispatchers.IO ){
            repository.getPlayingMovies().collect {resource ->
                when(resource){
                    is Resource.Error -> {
                        _exploreUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _exploreUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _exploreUiState.update {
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

    fun getPopulaMovies(){
        viewModelScope.launch ( Dispatchers.IO ){
            repository.getPopulaMovies().collect {resource ->
                when(resource){
                    is Resource.Error -> {
                        _exploreUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _exploreUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _exploreUiState.update {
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


    fun getTopMovies(){
        viewModelScope.launch ( Dispatchers.IO ){
            repository.getTopMovies().collect {resource ->
                when(resource){
                    is Resource.Error -> {
                        _exploreUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _exploreUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _exploreUiState.update {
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
    fun onEvent(event: ExploreEvent) {
        when (event) {
            is ExploreEvent.SearchingMovie -> {
                _exploreUiState.update {
                    it.copy(
                        searchingMovie = event.searching_movie,
                        errorMessage = null
                    )
                }
            }

           is ExploreEvent.getPopulaMovies->getPopulaMovies()
           is ExploreEvent.getTopMovies->getTopMovies()

           is ExploreEvent.getPlayingMovies->getPlayingMovies()


            else -> {}
        }
    }
}


data class ExploreUiState(
    val searchingMovie: String = "",
    val popularMovies : List<MovieResponseModel> = emptyList(),
    val playingMovies : List<MovieResponseModel> = emptyList(),
    val topMovies : List<MovieResponseModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

sealed interface ExploreEvent {
    object getPopulaMovies : ExploreEvent
    object getPlayingMovies : ExploreEvent

    object getTopMovies : ExploreEvent

    data class SearchingMovie(val searching_movie: String) : ExploreEvent




}