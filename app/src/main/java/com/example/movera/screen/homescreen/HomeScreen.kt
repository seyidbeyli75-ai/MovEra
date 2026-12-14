package com.example.movera.screen.homescreen

import android.R.attr.onClick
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
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.movera.R
import com.example.movera.customComponent.CustomButton
import com.example.movera.customComponent.CustomImageIMDB
import com.example.movera.customComponent.CustomText
import com.example.movera.customComponent.CustomTextButton
import com.example.movera.customComponent.CustomTextField
import com.example.movera.screen.fillprofilescreen.FillProfileEvent
import com.example.movera.screen.fillprofilescreen.FillProfileUiState
import com.example.movera.screen.forgotscreen.ForgotEvent
import com.example.movera.ui.theme.Grey3F
import com.example.movera.ui.theme.Yellow_Base

@Composable
fun HomeScreen(
    state: HomeUiState,
    event: (HomeEvent) -> Unit,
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
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.start_stop_image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.size(32.dp)
                )
                Spacer(Modifier.width(8.dp))
                CustomText(
                    text = stringResource(R.string.home_txt),
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.weight(1f))
                IconButton(onClick = { }) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_search),
                        contentDescription = "Searching",
                        tint = Color.Unspecified
                    )
                }
                IconButton(onClick = { }) {
                    Icon(
                        imageVector = ImageVector.vectorResource(R.drawable.ic_notifications),
                        contentDescription = "Notifications",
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
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(470.dp)
            ) {
                Image(
                    painter = painterResource(R.drawable.shawsank_image),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0.0f to Color.Black.copy(alpha = 0.4f),
                                0.4f to Color.Transparent,
                                0.7f to Color.Black.copy(alpha = 0.8f),
                                1.0f to Color.Black
                            )
                        )
                )
                Image(
                    painter = painterResource(id = R.drawable.movera_logo),
                    contentDescription = "M Logo",
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .width(42.dp)
                        .height(42.dp)
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_search),
                            contentDescription = "Searching",
                            tint = Color.Unspecified
                        )
                    }
                    IconButton(onClick = { }) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.ic_notifications),
                            contentDescription = "Notifications",
                            tint = Color.Unspecified
                        )
                    }
                }

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = stringResource(R.string.shawshank_txt),
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(Modifier.height(7.dp))
                    CustomText(
                        text = stringResource(R.string.characteristics_txt),
                        color = Color.White,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.W500
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .width(95.dp)
                                .height(44.dp),
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Yellow_Base,
                                contentColor = Color.White
                            )
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.ic_play),
                                contentDescription = "Play",
                                tint = Color.Unspecified
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "Play", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        }
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .width(110.dp)
                                .height(44.dp),
                            shape = CircleShape,
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 10.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Grey3F,
                                contentColor = Color.White
                            )
                        ) {
                            Icon(
                                imageVector = ImageVector.vectorResource(R.drawable.ic_add),
                                contentDescription = "Add To My List",
                                tint = Color.Unspecified
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(text = "My List", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

            }
        }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CustomText(
                    text = stringResource(R.string.top10_txt),
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                CustomTextButton(
                    text = stringResource(R.string.see_all_txt),
                    onClick = {event(HomeEvent.TopDetailClick) }
                )
            }
        }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.topMovies.take(10)) { item ->
                    CustomImageIMDB(item,
                        modifier = Modifier
                            .width(144.dp)
                            .height(216.dp),
                        onClick = {
                            item.id?.let { id ->
                                event(HomeEvent.MovieClick(movieId = id))
                            }
                        }   )
                                    }
            }
            }
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                CustomText(
                    text = stringResource(R.string.new_releases_txt),
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                CustomTextButton(
                    text = stringResource(R.string.see_all_txt),
                    onClick = {event(HomeEvent.PlayingDetailClick) }
                )
            }
        }
        item {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.popularMovies) { item ->
                    CustomImageIMDB(item,
                        modifier = Modifier
                            .width(144.dp)
                            .height(216.dp),
                        onClick = {
                            item.id?.let { id ->
                                event(HomeEvent.MovieClick(movieId = id))
                            }
                        })
                }
            }
        }
    }
}