package com.compose.core.domain

import com.compose.core.presentation.UiText


fun DataError.asUIText(): UiText {
    when (this) {
        DataError.Local.DISK_NOT_LOAD -> UiText.DynamicString("DiskNotLoaded")
        DataError.Remote.NO_INTERNET -> UiText.DynamicString("NO Internet")
        DataError.Remote.SERVER -> UiText.DynamicString("Server Error")
        DataError.Remote.UNKNOWN -> UiText.DynamicString("Unknown Error")
        DataError.Remote.SERIALIZATION -> UiText.DynamicString("Serialization Error")
    }
    return UiText.DynamicString("UnKnown Error")
}