package com.example.loneworker.presentation.home

import com.example.loneworker.util.RequestState

data class HomeUiState(
    val homeState: RequestState = RequestState.IDLE,
    val timer : String = "",
    val location : String = "",
    val name : String = ""
)