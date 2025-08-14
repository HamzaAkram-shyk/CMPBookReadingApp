package com.compose.core.presentation.book_details.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.room.util.TableInfo
import bookreaderapp.composeapp.generated.resources.Res
import bookreaderapp.composeapp.generated.resources.book_error_2
import bookreaderapp.composeapp.generated.resources.chip_name
import coil3.compose.rememberAsyncImagePainter
import com.compose.core.presentation.DarkBlue
import com.compose.core.presentation.DesertWhite
import com.compose.core.presentation.SandYellow
import com.compose.core.presentation.commonuis.PulseAnimation
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.core.scope.Scope


@Composable
fun BlurImageBackgroundScreen(
    modifier: Modifier = Modifier,
    imageUrl: String,
    isFavorite: Boolean = false,
    onFavoriteClick: (Boolean) -> Unit,
    onBackClick: () -> Unit,
    uiContent: @Composable ColumnScope.() -> Unit
) {

    var imageLoadResult by remember {
        mutableStateOf<Result<Painter>?>(null)
    }
    val painter = rememberAsyncImagePainter(
        model = imageUrl,
        onSuccess = {
            imageLoadResult =
                if (it.painter.intrinsicSize.width > 1 && it.painter.intrinsicSize.height > 1) {
                    Result.success(it.painter)
                } else {
                    Result.failure(Exception("Unable to Load"))
                }
        },
        onError = {
            it.result.throwable.printStackTrace()
            imageLoadResult = Result.failure(Exception("Unable to Load"))
        },
    )
    Box(modifier = modifier) {
        Column(Modifier.fillMaxSize()) {
            Box(
                Modifier.fillMaxWidth().weight(0.3F).background(DarkBlue)
            ) {
                Column(Modifier.fillMaxSize()) {
                    AnimatedVisibility(imageLoadResult?.isSuccess == true) {
                        Image(
                            painter = painter,
                            contentDescription = null,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize().blur(20.dp)
                        )
                    }
                }
            }
            Box(
                Modifier.fillMaxWidth().weight(0.7F).background(DesertWhite)
            )
        }
        Column(
            Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(
                Modifier.fillMaxHeight(0.13F).background(Color.Green)
            )
            Card(
                modifier = Modifier.width(200.dp)
                    .aspectRatio(2 / 3F),
                elevation = 10.dp,
                shape = RoundedCornerShape(8.dp)
            ) {
                Box(Modifier.fillMaxSize()) {
                    AnimatedContent(targetState = imageLoadResult) { result ->
                        when {
                            result == null -> {
                                CenterComposable(Modifier.fillMaxSize()) {
                                    PulseAnimation(Modifier.size(60.dp))
                                }
                            }

                            result.isSuccess -> {
                                Image(
                                    painter = painter,
                                    contentDescription = null,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            else -> {
                                CenterComposable(Modifier.fillMaxSize()) {
                                    Image(
                                        painter = painterResource(Res.drawable.book_error_2),
                                        contentDescription = null,
                                        contentScale = ContentScale.Fit,
                                        modifier = Modifier.fillMaxSize(0.7F)
                                    )
                                }
                            }
                        }
                    }
                    IconButton(
                        onClick = { onFavoriteClick(!isFavorite) },
                        Modifier.padding(6.dp)
                            .align(Alignment.BottomEnd)
                            .background(
                                brush = Brush.radialGradient(
                                    colors = listOf(
                                        SandYellow, Color.Transparent
                                    ),
                                    radius = 70F
                                )
                            )
                    ) {
                        Icon(
                            if (isFavorite) Icons.Outlined.Favorite else Icons.Outlined.FavoriteBorder,
                            contentDescription = null,
                            tint = Color.Red
                        )
                    }
                }

            }
            Spacer(Modifier.height(10.dp))
            uiContent()
        }

        CenterComposable(
            Modifier
                .statusBarsPadding()
                .padding(horizontal = 12.dp, vertical = 8.dp)
                .size(40.dp)
                .align(Alignment.TopStart)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            DesertWhite, Color.Black
                        ),
                        radius = 70F
                    ),
                    shape = CircleShape
                )
                .clickable(onClick = onBackClick)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Default.KeyboardArrowLeft,
                contentDescription = null
            )
        }

    }


}


@OptIn(ExperimentalLayoutApi::class)
@Preview
@Composable
fun Preview() {
    var isFavor by rememberSaveable { mutableStateOf(false) }
    BlurImageBackgroundScreen(
        modifier = Modifier.fillMaxSize(),
        imageUrl = stringResource(
            Res.string.chip_name,
        ), isFavorite = isFavor,
        onBackClick = {

        },
        onFavoriteClick = { isFav ->
            isFavor = isFav
        }
    ) {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(ChipSize.REGULAR.dpValue),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp)
        ) {
            items(100) {
                BookChip {
                    Text("Chip $it")
                }
            }
        }

//        FlowRow(Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.Center) {
//            repeat(10) {
//                BookChip(modifier = Modifier.padding(4.dp), size = ChipSize.REGULAR) {
//                    Text("Chip $it")
//                }
//            }
//
//        }

    }
}