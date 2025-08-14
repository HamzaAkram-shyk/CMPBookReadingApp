package com.compose.core.presentation.book_details

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import bookreaderapp.composeapp.generated.resources.Res
import bookreaderapp.composeapp.generated.resources.chip_name
import com.compose.core.domain.Book
import com.compose.core.presentation.SandYellow
import com.compose.core.presentation.book_details.composables.BlurImageBackgroundScreen
import com.compose.core.presentation.book_details.composables.BookChip
import com.compose.core.presentation.book_details.composables.ChipSize
import com.compose.core.presentation.book_details.composables.TitleChip
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import kotlin.math.roundToInt


@Composable
fun BookDetailsScreen(
    modifier: Modifier = Modifier,
    book: Book?,
    onFavoriteClick: (Boolean) -> Unit,
    onBackClick: () -> Unit,
) {
    BlurImageBackgroundScreen(
        modifier = modifier
            .fillMaxSize(),
        imageUrl = book?.imageUrl.toString(),
        isFavorite = false,
        onBackClick = onBackClick,
        onFavoriteClick = onFavoriteClick
    ) {
        Text(
            book?.bookTitle ?: "",
            fontSize = 30.sp,
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 10.dp),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            book?.authors?.joinToString(",").toString(),
            fontSize = 18.sp
        )
        Row(Modifier.padding(top = 10.dp)) {
            TitleChip(
                title = "Rating",
                modifier = Modifier.padding(horizontal = 4.dp)
            ) {
                BookChip(size = ChipSize.REGULAR) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(book?.averageRating?.roundToInt().toString())
                        Icon(
                            Icons.Default.Star,
                            contentDescription = null,
                            tint = SandYellow,
                            modifier = Modifier.size(15.dp),
                        )
                    }
                }

            }
            TitleChip(
                title = "Pages",
                modifier = Modifier.padding(horizontal = 4.dp)
            ) { BookChip(size = ChipSize.REGULAR) { Text(book?.numPages.toString()) } }
        }
        LazyVerticalGrid(
            columns = GridCells.Adaptive(ChipSize.SMALL.dpValue),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxSize()
                .windowInsetsPadding(WindowInsets.navigationBars),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
        ) {
            items(items = book?.languages ?: listOf()) { item ->
                BookChip {
                    Text(item)
                }
            }

        }
    }


}


@Preview
@Composable
fun Preview() {
    // BookDetailsScreen(Modifier.fillMaxSize(), null)
}