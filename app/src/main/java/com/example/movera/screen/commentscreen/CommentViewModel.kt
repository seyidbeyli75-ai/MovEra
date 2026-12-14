package com.example.movera.screen.commentscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movera.api.Resource
import com.example.movera.model.CommentsResponseModel
import com.example.movera.model.ResultX
import com.example.movera.repository.AppRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommentsViewModel @Inject constructor(
    private val repository: AppRepository
) : ViewModel() {

    private val _commentsUiState = MutableStateFlow(CommentsUiState())
    val commentsUiState: StateFlow<CommentsUiState> get() = _commentsUiState

    fun getComments(movieId: Int) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getComments(movieId).collect { resource ->
                when (resource) {
                    is Resource.Loading -> {
                        _commentsUiState.update {
                            it.copy(isLoading = true, errorMessage = null)
                        }
                    }

                    is Resource.Error -> {
                        _commentsUiState.update {
                            it.copy(isLoading = false, errorMessage = resource.message)
                        }
                    }

                    is Resource.Success -> {
                        _commentsUiState.update {
                            it.copy(
                                isLoading = false,
                                movieId = movieId,
                                movieReviews = resource.data,
                                comments = resource.data?.results.orEmpty(),
                                errorMessage = null
                            )
                        }
                    }
                }
            }
        }
    }

    fun onEvent(event: CommentsEvent) {
        when (event) {
            is CommentsEvent.LoadComments -> getComments(event.movieId)

            is CommentsEvent.OnCommentInputChange -> {
                _commentsUiState.update { it.copy(commentInput = event.text) }
            }

            CommentsEvent.OnSendComment -> {
                val text = _commentsUiState.value.commentInput.trim()
                if (text.isNotEmpty()) {
                    val newComment = ResultX(
                        id = System.currentTimeMillis().toString(),
                        author = "You",
                        content = text,
                        createdAt = "Just now"
                    )
                    _commentsUiState.update {
                        it.copy(
                            comments = listOf(newComment) + it.comments,
                            commentInput = ""
                        )
                    }
                }
            }

            is CommentsEvent.OnLikeClick -> {
                val current = _commentsUiState.value.likedCommentIds
                val next = if (event.commentId in current) current - event.commentId else current + event.commentId
                _commentsUiState.update { it.copy(likedCommentIds = next) }
            }

            CommentsEvent.BackClick -> Unit
            else -> {}
        }
    }
}

data class CommentsUiState(
    val movieId: Int = 0,
    val isLoading: Boolean = false,
    val movieReviews: CommentsResponseModel? = null,
    val comments: List<ResultX> = emptyList(),
    val likedCommentIds: Set<String> = emptySet(),
    val commentInput: String = "",
    val errorMessage: String? = null
)

sealed interface CommentsEvent {
    data class LoadComments(val movieId: Int) : CommentsEvent
    data class OnCommentInputChange(val text: String) : CommentsEvent
    data object OnSendComment : CommentsEvent
    data class OnLikeClick(val commentId: String) : CommentsEvent
    data object BackClick : CommentsEvent
}