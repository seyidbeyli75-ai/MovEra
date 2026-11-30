package com.example.movera.screen.playingdetailscreen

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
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
import com.example.movera.customComponent.CustomImageIMDB
import com.example.movera.customComponent.CustomImagePlaying
import com.example.movera.customComponent.CustomText
import com.example.movera.customComponent.CustomTextButton
import com.example.movera.screen.explorescreen.ExploreEvent
import com.example.movera.screen.explorescreen.ExploreUiState
import com.example.movera.screen.homescreen.HomeEvent
import com.example.movera.screen.homescreen.HomeUiState
import com.example.movera.ui.theme.Grey2A
import com.example.movera.ui.theme.Grey3F
import com.example.movera.ui.theme.GreyEB
import com.example.movera.ui.theme.LightRed
import com.example.movera.ui.theme.Yellow_Base

@Composable
fun PlayingDetailScreen(
    state: PlayingDetailUiState,
    event: (PlayingDetailEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Black)
    ) {
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { event(PlayingDetailEvent.HomeClick) }) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_go_back),
                        contentDescription = "Go Back",
                        tint = Color.Unspecified
                    )
                }
                Spacer(Modifier.width(8.dp))
                CustomText(
                    text = stringResource(R.string.playing_movies_details_txt),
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

        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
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
                        Text(text = stringResource(R.string.all_txt), fontSize = 14.sp, fontWeight = FontWeight.Bold)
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
                        Text(text = stringResource(R.string.episodes_txt), fontSize = 14.sp, fontWeight = FontWeight.Bold)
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
                        Text(text = stringResource(R.string.movies_txt), fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }
                item {
                    Button(
                        onClick = { },
                        modifier = Modifier.height(34.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Grey2A,
                            contentColor = Color.White
                        )
                    ) {
                        Text(
                            text = stringResource(R.string.mark_read_txt),
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = LightRed
                        )
                    }
                }
            }
        }

        item {
            Spacer(Modifier.height(8.dp))
        }

        items(state.playingMovies) { movie ->
            CustomImagePlaying(movie = movie)
        }
    }
}