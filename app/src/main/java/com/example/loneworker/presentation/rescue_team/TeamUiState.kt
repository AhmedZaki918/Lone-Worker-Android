package com.example.loneworker.presentation.rescue_team

import com.example.loneworker.util.RequestState

data class TeamUiState(
    val teamState: RequestState = RequestState.IDLE,
    val rescueTeam: RescueTeam = RescueTeam(),
    val priority : Byte = 0
)

data class RescueTeam(
    val firstRescuer : String = "",
    val firstPhoneNumber : String = "",
    val secondRescuer : String = "",
    val secondPhoneNumber : String = "",
    val thirdRescuer : String = "",
    val thirdPhoneNumber : String = "",
)
