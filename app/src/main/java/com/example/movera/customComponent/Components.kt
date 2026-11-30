package com.example.movera.customComponent

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Black
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.example.movera.R
import com.example.movera.customComponent.CustomImageIMDB
import com.example.movera.model.MovieResponseModel
import com.example.movera.model.MovieResponseModelItem
import com.example.movera.navigation.Route
import com.example.movera.ui.theme.Grey2A
import com.example.movera.ui.theme.Grey3D
import com.example.movera.ui.theme.Yellow_Base
import java.util.Locale

@Composable
fun CustomButton(
    text: String = "",
    onClick: () -> Unit = {},
    icon: Int? = null,
    modifier: Modifier = Modifier,
    containerColor: Color = Yellow_Base,
    contentColor: Color = Color.Black,
    fontSize: TextUnit = 30.sp,
    fontWeight: FontWeight = FontWeight.Bold,
    shape: Shape = CircleShape
) {
    Button(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        onClick = onClick,
        contentPadding = PaddingValues(vertical = 16.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Yellow_Base,
            contentColor = Color.Black
        )
    ) {
        Text(text = text, fontWeight = FontWeight.Bold, fontSize = 18.sp)
    }
}

@Composable
fun CustomButton2(
    text: String = "",
    onClick: () -> Unit = {},
    icon: Int = 0,
    modifier: Modifier = Modifier,
    containerColor: Color = Grey2A,
    contentColor: Color = Color.Black,
    fontSize: TextUnit = 30.sp,
    fontWeight: FontWeight = FontWeight.Bold,
    shape: Shape = CircleShape
) {
    Button(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        onClick = onClick,
        contentPadding = PaddingValues(vertical = 16.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Grey2A,
            contentColor = Color.Black
        )
    ) {
        Icon(
            imageVector = ImageVector.vectorResource(id = icon),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = Color.Unspecified
        )
    }
}

@Composable
fun CustomTextField(
    value: String = "",
    onValueChange: (String) -> Unit = {},
    label: String = "",
    shape: Shape? = null,
    labelColor: Color = Color.White,
    labelFontSize: TextUnit = 14.sp,
    leadingIcon: @Composable (() -> Unit)? = null,
    trailingIcon: @Composable (() -> Unit)? = null,
    visualTransformation: VisualTransformation = VisualTransformation.None,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        shape = shape ?: OutlinedTextFieldDefaults.shape,
        visualTransformation = visualTransformation,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Yellow_Base,
            disabledBorderColor = Grey3D,
            unfocusedBorderColor = Color.Gray,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedLabelColor = Color.White,
            unfocusedLabelColor = Color.White
        ),
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    )
}

@Composable
fun CustomTextButton(
    text: String = "",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    TextButton(
        onClick = onClick,
        modifier = modifier
    ) {
        Text(
            text = text,
            color = Yellow_Base,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold


        )
    }
}

@Composable
fun CustomOutlinedButton(
    buttonText: String = "",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier,
    containerColor: Color = Yellow_Base,
    contentColor: Color = Color.Black,
    fontSize: TextUnit = 16.sp,
    fontWeight: FontWeight = FontWeight.Bold

) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        contentPadding = PaddingValues(vertical = 16.dp)
    ) {
        Text(text = buttonText)
    }
}

@Composable
fun CustomText(
    text: String = "",
    modifier: Modifier = Modifier,
    color: Color = Color.White,
    fontSize: TextUnit = 14.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    textAlign: TextAlign = TextAlign.Center
) {
    Text(
        text = text,
        modifier = modifier,
        color = color,
        fontSize = fontSize,
        fontWeight = fontWeight,
        textAlign = textAlign
    )
}

@Composable
fun CustomImageIMDB(
    movie: MovieResponseModel,
    rating: String = "",
    shape: Shape = RoundedCornerShape(12.dp),
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val rating = String.format(Locale.US, "%.1f", movie.voteAverage ?: 0.0)
    Box(
        modifier = modifier
            .clip(shape)
            .background(Black)
            .clickable { onClick() }
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500${movie.posterPath}",

            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        if (rating.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
                    .background(color = Yellow_Base, shape = RoundedCornerShape(6.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                CustomText(
                    text = rating,
                    color = Color.Black,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

data class BottomItem(
    val route: String,
    val title: String,
    val icon: Int
)

@Composable
fun CustomBottomBar(
    items: List<BottomItem>,
    currentRoute: String?,
    onItemClick: (String) -> Unit = {}
) {
    val activeRoutes = setOf(
        Route.HomeRoute.route,
        Route.ExploreRoute.route
    )

    NavigationBar(containerColor = Color.Black) {
        items.forEach { item ->
            val isClickableTab = item.route in activeRoutes
            val isSelected = isClickableTab && currentRoute == item.route

            NavigationBarItem(
                selected = isSelected,
                enabled = isClickableTab,
                onClick = {
                    if (isClickableTab && currentRoute != item.route) {
                        onItemClick(item.route)
                    }
                },
                icon = {
                    Icon(
                        imageVector = ImageVector.vectorResource(id = item.icon),
                        contentDescription = item.title,
                        modifier = Modifier.size(24.dp)
                    )
                },
                label = {
                    Text(
                        text = item.title,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = Yellow_Base,
                    selectedTextColor = Yellow_Base,
                    unselectedIconColor = Color.Gray,
                    unselectedTextColor = Color.Gray,
                    disabledIconColor = Color.Gray,
                    disabledTextColor = Color.Gray,
                    indicatorColor = Color.Transparent
                )
            )
        }
    }
}

@Composable
fun CustomImageRank(
    movie: MovieResponseModel,
    rating: String = "",
    rank: Int? = null,
    showBookmark: Boolean = true,
    shape: Shape = RoundedCornerShape(12.dp),
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val rating = String.format(Locale.US, "%.1f", movie.voteAverage ?: 0.0)
    Box(
        modifier = modifier
            .clip(shape)
            .background(Black)
            .clickable { onClick() }
    ) {
        AsyncImage(
            model = "https://image.tmdb.org/t/p/w500${movie.posterPath}",

            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        if (rating.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(8.dp)
                    .background(color = Yellow_Base, shape = RoundedCornerShape(6.dp))
                    .padding(horizontal = 6.dp, vertical = 2.dp)
            ) {
                CustomText(
                    text = rating,
                    color = Color.Black,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            rank?.let {
                CustomText(
                    text = "#$it",
                    color = Yellow_Base,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp)
                )
            }
        }


        if (showBookmark) {
            Icon(
                imageVector = ImageVector.vectorResource(id = R.drawable.ic_bookmark),
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(10.dp)
                    .size(22.dp)
            )
        }
    }
}

@Composable
fun CustomImagePlaying(
    movie: MovieResponseModel,
    badge: String = "Update ",
    onClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalAlignment = Alignment.Top
    ) {
        Box(
            modifier = Modifier
                .width(130.dp)
                .height(80.dp)
                .clip(RoundedCornerShape(40.dp))
                .background(Color.Black)
        ) {
            AsyncImage(
                model = "https://image.tmdb.org/t/p/w500${movie.backdropPath ?: movie.posterPath ?: ""}",
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(36.dp)
                    .background(Color.Black.copy(alpha = 0.6f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = ImageVector.vectorResource(R.drawable.ic_play),
                    contentDescription = "Play",
                    tint = Color.Unspecified,
                    modifier = Modifier.size(16.dp)
                )
            }
        }

        Spacer(Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = movie.title ?: "",
                    color = Color.White,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(8.dp))
                CustomText(
                    text = movie.releaseDate ?: "",
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
            Text(
                text = movie.originalTitle ?: "",
                color = Color.Gray,
                fontSize = 14.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(6.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .background(Yellow_Base.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
                        .padding(horizontal = 8.dp, vertical = 2.dp)
                ) {
                    CustomText(text = badge, color = Yellow_Base, fontSize = 11.sp)
                }

            }
        }
    }
}
