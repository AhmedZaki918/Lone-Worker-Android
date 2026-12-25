package com.example.loneworker.presentation.home

import com.example.loneworker.util.AuthField

sealed class HomeIntent {
    object RescueTeam : HomeIntent()
    object StartTimer : HomeIntent()
    data class DisplayError(
        var message : String
    ) : HomeIntent()
    data class UpdateTextField(
        var textFieldType: AuthField,
        var value: String
    ) : HomeIntent()

}