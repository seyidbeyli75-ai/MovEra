package com.example.movera.screen.commentscreen


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.movera.R
import com.example.movera.customComponent.CustomText
import com.example.movera.ui.theme.Grey2A
import com.example.movera.ui.theme.Yellow_Base

@Composable
fun CommentScreen(
    state: CommentsUiState,
    event: (CommentsEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(color = Color.Black)
            .statusBarsPadding(),
        contentPadding = PaddingValues(bottom = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { event(CommentsEvent.BackClick) }) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_go_back),
                        contentDescription = "Go Back",
                        tint = Color.Unspecified
                    )
                }
                Spacer(Modifier.width(8.dp))
                CustomText(
                    text = "Comments",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = { }) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_sharing),
                        contentDescription = "Share",
                        tint = Color.Unspecified
                    )
                }
                Image(
                    painter = painterResource(R.drawable.acc_image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                )
            }
        }

        if (state.isLoading) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Yellow_Base)
                }
            }
        } else if (state.errorMessage != null) {
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CustomText(
                        text = state.errorMessage,
                        color = Color.Gray,
                        fontSize = 14.sp
                    )
                }
            }
        } else {
            items(state.comments) { commentItem ->
                val isLiked = commentItem.id in state.likedCommentIds

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(Grey2A)
                        .padding(12.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    AsyncImage(
                        model = "https://image.tmdb.org/t/p/w200${commentItem.authorDetails?.avatarPath}",
                        contentDescription = commentItem.author,
                        placeholder = painterResource(R.drawable.acc_image),
                        error = painterResource(R.drawable.acc_image),
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                    )

                    Spacer(Modifier.width(10.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = commentItem.author.orEmpty(),
                                color = Color.White,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            val rating = commentItem.authorDetails?.rating
                            if (rating != null && rating > 0.0) {
                                Text(
                                    text = rating.toString(),
                                    color = Yellow_Base,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        val dateText = commentItem.createdAt?.take(10).orEmpty()
                        if (dateText.isNotBlank()) {
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = dateText,
                                color = Color.Gray,
                                fontSize = 11.sp
                            )
                        }

                        Spacer(Modifier.height(6.dp))

                        Text(
                            text = commentItem.content.orEmpty(),
                            color = Color.LightGray,
                            fontSize = 13.sp
                        )

                        Spacer(Modifier.height(6.dp))

                        IconButton(
                            onClick = {
                                event(CommentsEvent.OnLikeClick(commentItem.id.orEmpty()))
                            },
                            modifier = Modifier.size(28.dp)
                        ) {
                            Icon(
                                imageVector = if (isLiked) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                                contentDescription = "Like",
                                tint = if (isLiked) Color.Red else Color.Gray
                            )
                        }
                    }
                }
            }
        }

        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Black)
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = state.commentInput,
                    onValueChange = { event(CommentsEvent.OnCommentInputChange(it)) },
                    modifier = Modifier.weight(1f),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    placeholder = {
                        Text(
                            text = "Add comment...",
                            color = Color.Gray
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color.White,
                        unfocusedTextColor = Color.White,
                        cursorColor = Yellow_Base,
                        focusedBorderColor = Yellow_Base,
                        unfocusedBorderColor = Color.Gray,
                        focusedContainerColor = Grey2A,
                        unfocusedContainerColor = Grey2A
                    )
                )

                Spacer(Modifier.width(10.dp))

                IconButton(
                    onClick = {
                        if (state.commentInput.isNotBlank()) {
                            event(CommentsEvent.OnSendComment)
                        }
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(Yellow_Base)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_send),
                        contentDescription = "Send",
                        tint = Color.Black
                    )
                }
            }
        }
    }
}