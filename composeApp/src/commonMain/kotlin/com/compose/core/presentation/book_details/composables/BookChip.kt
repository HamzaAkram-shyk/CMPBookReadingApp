package com.compose.core.presentation.book_details.composables

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.compose.core.presentation.DesertWhite
import com.compose.core.presentation.LightBlue
import org.jetbrains.compose.ui.tooling.preview.Preview


enum class ChipSize(val dpValue: Dp) {
    SMALL(50.dp), REGULAR(70.dp), LARGE(100.dp)
}


@Composable
fun BookChip(
    modifier: Modifier = Modifier,
    size: ChipSize = ChipSize.REGULAR,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .size(size.dpValue)
            .clip(RoundedCornerShape(14.dp))
            .background(LightBlue)
            .padding(horizontal = 8.dp),
        contentAlignment = Alignment.Center,
    ) {
        content()
    }
}


@Composable
@Preview
fun BookChipPreview() {
    Column(
        Modifier.fillMaxSize().background(DesertWhite),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        TitleChip(title = "Rating") {
            BookChip(Modifier.wrapContentHeight(), ChipSize.LARGE) {
                Text(text = "Hello World!!")
            }
        }

    }

}


@Composable
fun CenterComposable(modifier: Modifier = Modifier, content: @Composable BoxScope.() -> Unit) {
    Box(modifier = modifier, contentAlignment = Alignment.Center, content = content)
}