package com.example.loneworker.presentation.rescue_team

sealed class TeamIntent{
    data class UpdateTextField(
        var username: String = "",
        var phoneNumber: String = "",
        var priority: Byte
    ) : TeamIntent()

    object Save : TeamIntent()
    data class ImportContact( var priority: Byte) : TeamIntent()
}