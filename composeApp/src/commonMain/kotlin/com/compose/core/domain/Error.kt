package com.compose.core.domain

interface Error


sealed interface DataError : Error {
    enum class Remote: DataError{
       NO_INTERNET,
       SERVER,
       UNKNOWN,
       SERIALIZATION
   }
    enum class Local: DataError{
        DISK_NOT_LOAD
    }

}

