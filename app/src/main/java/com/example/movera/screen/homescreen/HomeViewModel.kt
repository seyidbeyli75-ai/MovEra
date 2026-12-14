package com.example.movera.screen.homescreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movera.api.Resource
import com.example.movera.model.MovieResponseModel
import com.example.movera.model.MovieResponseModelItem
import com.example.movera.repository.AppRepository
import com.example.movera.screen.letscreen.LetEvent
import com.example.movera.screen.loginscreen.LoginEffect
import com.example.movera.screen.loginscreen.LoginEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {


    private val _homeUiState= MutableStateFlow<HomeUiState>(HomeUiState())
    val homeUiState: StateFlow<HomeUiState> get()= _homeUiState
    fun getPlayingMovies(){
        viewModelScope.launch ( Dispatchers.IO ){
            repository.getPlayingMovies().collect {resource ->
                when(resource){
                    is Resource.Error -> {
                        _homeUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _homeUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _homeUiState.update {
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
                        _homeUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _homeUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _homeUiState.update {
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
                        _homeUiState.update {
                            it.copy(
                                isLoading = false,
                                errorMessage = resource.message
                            )
                        }
                    }

                    Resource.Loading->{
                        _homeUiState.update {
                            it.copy(
                                isLoading = true
                            )
                        }
                    }
                    is Resource.Success ->{
                        val movies = resource.data
                            .flatMap { it.results.orEmpty() }
                            .filterNotNull()

                        _homeUiState.update {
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


    fun onEvent(event: HomeEvent) {
        when (event) {


            HomeEvent.getPopulaMovies->getPopulaMovies()
            HomeEvent.getTopMovies->getTopMovies()

            HomeEvent.getPlayingMovies->getPlayingMovies()




            else -> {}
        }
    }
}


data class HomeUiState(
    val searching_product: String = "",
    val popularMovies : List<MovieResponseModel> = emptyList(),
    val playingMovies : List<MovieResponseModel> = emptyList(),
    val topMovies : List<MovieResponseModel> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

sealed interface HomeEvent {
    object getPopulaMovies : HomeEvent
    data class MovieClick(val movieId: Int) : HomeEvent
    object getPlayingMovies : HomeEvent

    object getTopMovies : HomeEvent
    data object TopDetailClick : HomeEvent
    data object PlayingDetailClick : HomeEvent



    data class OnChangeSearchingMovie(val searching_movie: String) : HomeEvent




}

