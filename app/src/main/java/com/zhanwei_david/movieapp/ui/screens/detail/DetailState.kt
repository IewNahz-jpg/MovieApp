package com.zhanwei_david.movieapp.ui.screens.detail

import com.zhanwei_david.movieapp.data.model.Detail

internal sealed interface DetailState {
    data object Loading : DetailState
    data class Ready(val detail: Detail) : DetailState
    data class Error(val message: Int) : DetailState
}
