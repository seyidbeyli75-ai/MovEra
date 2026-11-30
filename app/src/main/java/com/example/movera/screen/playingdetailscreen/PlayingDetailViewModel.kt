package com.example.movera.screen.playingdetailscreen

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
class PlayingDetailViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {


    private val _playingDetailUiState= MutableStateFlow<PlayingDetailUiState>(PlayingDetailUiState())
    val playingDetailUiState: StateFlow<PlayingDetailUiState> get()= _playingDetailUiState
    fun getPlayingMovies(){
        viewModelScope.launch ( Dispatchers.IO ){
            repository.getPlayingMovies().collect {resource ->
                when(resource){
                    is Resource.Error -> {
                        _playingDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _playingDetailUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _playingDetailUiState.update {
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
                        _playingDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _playingDetailUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _playingDetailUiState.update {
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
                        _playingDetailUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _playingDetailUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _playingDetailUiState.update {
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
    fun onEvent(event: PlayingDetailEvent) {
        when (event) {


            PlayingDetailEvent.getPopulaMovies->getPopulaMovies()
            PlayingDetailEvent.getTopMovies->getTopMovies()

            PlayingDetailEvent.getPlayingMovies->getPlayingMovies()


            else -> {}
        }
    }
}


data class PlayingDetailUiState(
    val searching_product: String = "",
    val popularMovies : List<MovieResponseModel> = emptyList(),
    val playingMovies : List<MovieResponseModel> = emptyList(),
    val topMovies : List<MovieResponseModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

sealed interface PlayingDetailEvent {
    object getPopulaMovies : PlayingDetailEvent
    object getPlayingMovies : PlayingDetailEvent

    object getTopMovies : PlayingDetailEvent

    object HomeClick : PlayingDetailEvent
    data class OnChangeSearchingMovie(val searching_movie: String) : PlayingDetailEvent




}