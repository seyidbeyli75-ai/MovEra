package com.example.movera.screen.topdetailscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movera.R
import com.example.movera.customComponent.CustomButton
import com.example.movera.customComponent.CustomImageIMDB
import com.example.movera.customComponent.CustomImageRank
import com.example.movera.customComponent.CustomText
import com.example.movera.screen.explorescreen.ExploreEvent
import com.example.movera.screen.explorescreen.ExploreUiState
import com.example.movera.screen.letscreen.LetEvent
import com.example.movera.screen.playingdetailscreen.PlayingDetailEvent
import com.example.movera.screen.playingdetailscreen.PlayingDetailUiState
import com.example.movera.ui.theme.Grey3F
import com.example.movera.ui.theme.Yellow_Base

@Composable
fun TopDetailScreen(
    state: TopDetailUiState,
    event: (TopDetailEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        item(span = { GridItemSpan(2) }) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick ={ event(TopDetailEvent.HomeClick) }
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_go_back),
                            contentDescription = "Go Back",
                            tint = Color.Unspecified
                        )}
                    Spacer(Modifier.width(8.dp))
                    CustomText(
                        text = stringResource(R.string.top_10_movies_txt),
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_sharing),
                            contentDescription = "Searching",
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


                Spacer(Modifier.height(10.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    item {
                        Button(
                            onClick = { },
                            modifier = Modifier.height(34.dp),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Yellow_Base,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = stringResource(R.string.top_10_global_txt),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    item {
                        Button(
                            onClick = { },
                            modifier = Modifier.height(34.dp),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Grey3F,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = stringResource(R.string.action_sci_fi_txt),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    item {
                        Button(
                            onClick = { },
                            modifier = Modifier.height(34.dp),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Grey3F,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = stringResource(R.string.family_animation_txt),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }


                    item {
                        Button(
                            onClick = { },
                            modifier = Modifier.height(34.dp),
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Grey3F,
                                contentColor = Color.White
                            )
                        ) {
                            Text(
                                text = stringResource(R.string.popular_movies_txt),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(Grey3F)
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_statistics),
                        contentDescription = null,
                        tint = Color.Unspecified,
                        modifier = Modifier.size(28.dp)
                    )

                    Spacer(Modifier.width(10.dp))

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        CustomText(
                            text = stringResource(R.string.refreshed_txt),
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(2.dp))
                        Text(
                            text = stringResource(R.string.based_on_txt),
                            color = Color.White.copy(alpha = 0.75f),
                            fontSize = 12.sp,
                            maxLines = 1,
                            fontWeight = FontWeight.W400,
                            overflow = TextOverflow.Ellipsis,
                            softWrap = false
                        )
                    }

                    Spacer(Modifier.width(8.dp))

                    Button(
                        onClick = {},
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Yellow_Base,
                            contentColor = Color.Black
                        ),
                        modifier = Modifier.height(24.dp)
                    ) {
                        Text(
                            text = "LIVE",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.W700,
                            color = Color.White,
                            maxLines = 1,
                            softWrap = false
                        )
                    }
                }
            }
        }

        itemsIndexed(state.topMovies.take(10)) { index, movie ->
            val isBookmarked = movie.id != null && state.bookmarkedMovieIds.contains(movie.id)

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(2f / 3f)
            ) {
                CustomImageRank(
                    movie = movie,
                    rank = index + 1,
                    modifier = Modifier.fillMaxSize()
                )

                IconButton(
                    onClick = { event(TopDetailEvent.ToggleBookmark(movie)) },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(Color.Black.copy(alpha = 0.65f))
                ) {
                    Icon(
                        imageVector = if (isBookmarked) {
                            Icons.Rounded.Bookmark
                        } else {
                            Icons.Rounded.BookmarkBorder
                        },
                        contentDescription = if (isBookmarked) "Remove from My List" else "Add to My List",
                        tint = if (isBookmarked) Yellow_Base else Color.White,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}