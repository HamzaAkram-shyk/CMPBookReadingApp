package com.compose.core.presentation.book_list.composables

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.TextField
import androidx.compose.material.TextFieldDefaults
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.compose.core.presentation.DarkBlue
import org.jetbrains.compose.ui.tooling.preview.Preview


@Composable
fun BookSearchBar(
    modifier: Modifier = Modifier,
    query: String,
    onTextChange: (String) -> Unit,
    onImeSearchClick: () -> Unit,
) {
    TextField(
        value = query,
        onValueChange = onTextChange,
        singleLine = true,
        colors = TextFieldDefaults.textFieldColors(
            backgroundColor = Color.White,
            textColor = Color.Gray,
            cursorColor = DarkBlue,
            focusedLabelColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent
        ),
        shape = RoundedCornerShape(8.dp),

        keyboardOptions = KeyboardOptions(
            keyboardType = KeyboardType.Text,
            imeAction = ImeAction.Search
        ),
        keyboardActions = KeyboardActions(
            onSearch = {
                onImeSearchClick()
            }
        ),

        leadingIcon = {
            Icon(
                Icons.Default.Search, contentDescription = null, Modifier.size(18.dp)
                    .clickable { })
        },
        trailingIcon = {
            AnimatedVisibility(visible = query.isNotBlank()) {
                Icon(
                    Icons.Default.Close, contentDescription = null, Modifier.size(18.dp)
                        .clickable {
                            onTextChange("")
                            onImeSearchClick()
                        }
                )
            }

        },
        placeholder = { Text(text = "Search any Book...") },
        modifier = modifier

    )

}


@Composable
@Preview
fun BookSearchBarPreview() {
    var text by remember { mutableStateOf("") }
    BookSearchBar(modifier = Modifier.fillMaxWidth(), query = text, onTextChange = { newText ->
        text = newText
    }) {

    }
}