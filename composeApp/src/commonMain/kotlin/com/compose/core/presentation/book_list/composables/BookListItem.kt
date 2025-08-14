package com.compose.core.presentation.book_list.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.ModalDrawer
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bookreaderapp.composeapp.generated.resources.Res
import bookreaderapp.composeapp.generated.resources.book_error_2

import coil3.compose.rememberAsyncImagePainter
import com.compose.core.domain.Book
import com.compose.core.presentation.LightBlue
import com.compose.core.presentation.SandYellow
import com.compose.core.Utils
import com.compose.core.presentation.commonuis.PulseAnimation
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun BookListItem(
    modifier: Modifier = Modifier,
    book: Book? = null,
    onClick: () -> Unit,
) {
    Card(
        modifier
            .height(150.dp)
            .clickable(onClick = onClick),
        backgroundColor = LightBlue,
        shape = RoundedCornerShape(10.dp),
        elevation = 2.dp,
    ) {
        Row(
            Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier.height(100.dp).clip(RoundedCornerShape(4.dp)),
                contentAlignment = Alignment.Center
            ) {
                var imageLoadResult by remember {
                    mutableStateOf<Result<Painter>?>(null)
                }
                val painter = rememberAsyncImagePainter(
                    model = book?.imageUrl.toString(),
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
                when (val result = imageLoadResult) {
                    null -> PulseAnimation(Modifier.size(60.dp))
                    else -> Image(
                        painter = if (result.isSuccess) painter
                        else painterResource(Res.drawable.book_error_2),
                        contentDescription = book?.bookTitle,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.aspectRatio(
                            ratio = 0.65F,
                            matchHeightConstraintsFirst = true
                        )
                    )


                }


            }


            Column(
                Modifier.weight(1F)
                    .fillMaxHeight()
                    .padding(horizontal = 10.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = book?.bookTitle.toString(),
                    style = TextStyle.Default.copy(fontSize = 17.sp)
                )
                book?.authors?.firstOrNull()?.let { author ->
                    Text(
                        text = author,
                        style = TextStyle.Default.copy(fontSize = 13.sp)
                    )
                }
                book?.averageRating?.let { rating ->
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(text = rating.toString())
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = SandYellow,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }
            }
            Image(
                Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null, contentScale = ContentScale.Fit,
                modifier = Modifier.size(28.dp)
            )

        }
    }

}


@Composable
@Preview
fun BookListItemPreview() {

    BookListItem(
        Modifier,
        book = Utils.getBooks()[3]
    ) {

    }
}