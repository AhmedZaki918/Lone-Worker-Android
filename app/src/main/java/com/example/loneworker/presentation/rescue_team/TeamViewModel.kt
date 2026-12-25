package com.example.loneworker.presentation.rescue_team

import androidx.lifecycle.viewModelScope
import com.example.loneworker.data.local.Constants.FIRST_NAME
import com.example.loneworker.data.local.Constants.FIRST_PHONE
import com.example.loneworker.data.local.Constants.HIGH_PRIORITY
import com.example.loneworker.data.local.Constants.MEDIUM_PRIORITY
import com.example.loneworker.data.local.Constants.SECOND_NAME
import com.example.loneworker.data.local.Constants.SECOND_PHONE
import com.example.loneworker.data.local.Constants.THIRD_NAME
import com.example.loneworker.data.local.Constants.THIRD_PHONE
import com.example.loneworker.data.repository.TeamRepo
import com.example.loneworker.util.ActionLabel
import com.example.loneworker.util.BaseViewModel
import com.example.loneworker.util.DataStoreRepo
import com.example.loneworker.util.ErrorNames
import com.example.loneworker.util.RequestState
import com.example.loneworker.util.RescuerTeam
import com.example.loneworker.util.UiEffect
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TeamViewModel @Inject constructor(
    private val teamRepo: TeamRepo,
    private val dataStore: DataStoreRepo
) : BaseViewModel<TeamIntent>() {

    private val _uiState = MutableStateFlow(TeamUiState())
    val uiState: StateFlow<TeamUiState> = _uiState.asStateFlow()

    private val _effects = MutableSharedFlow<UiEffect>()
    val effects = _effects.asSharedFlow()

    init {
        updateUserData()
    }

    override fun onIntent(intent: TeamIntent) {
        when (intent) {
            is TeamIntent.UpdateTextField -> {
                updateTextField(intent.username, intent.phoneNumber, intent.priority)
            }

            is TeamIntent.Save -> checkUserInput()
            is TeamIntent.ImportContact -> {
                _uiState.update {
                    it.copy(
                        priority = intent.priority
                    )
                }
                sendEffect(UiEffect.ImplementPermission)
            }
        }
    }

    private fun updateTextField(
        username: String,
        phoneNumber: String,
        priority: Byte
    ) {
        viewModelScope.launch {
            when (priority) {
                HIGH_PRIORITY -> {
                    _uiState.update {
                        it.copy(
                            rescueTeam = it.rescueTeam.copy(
                                firstRescuer = username,
                                firstPhoneNumber = phoneNumber
                            ),
                            priority = priority
                        )
                    }
                }

                MEDIUM_PRIORITY -> {
                    _uiState.update {
                        it.copy(
                            rescueTeam = it.rescueTeam.copy(
                                secondRescuer = username,
                                secondPhoneNumber = phoneNumber
                            ),
                            priority = priority
                        )
                    }
                }

                else -> {
                    _uiState.update {
                        it.copy(
                            rescueTeam = it.rescueTeam.copy(
                                thirdRescuer = username,
                                thirdPhoneNumber = phoneNumber
                            ),
                            priority = priority
                        )
                    }
                }
            }
        }
    }

    private fun checkUserInput() {
        viewModelScope.launch {
            teamRepo.isInputValid(
                username = uiState.value.rescueTeam.firstRescuer,
                phoneNumber = uiState.value.rescueTeam.firstPhoneNumber,
                onSuccess = {
                    saveRescueTeam()
                },
                onError = {
                    displayErrorOnUi(ErrorNames.REQUIRED_INPUT.value)
                }
            )
        }
    }


    private fun saveRescueTeam() {
        viewModelScope.launch {
            val hashMap = HashMap<RescuerTeam, String>()
            uiState.value.apply {
                hashMap[RescuerTeam._1st_MEMBER] = rescueTeam.firstRescuer
                hashMap[RescuerTeam._1st_PHONE] = rescueTeam.firstPhoneNumber
                hashMap[RescuerTeam._2nd_MEMBER] = rescueTeam.secondRescuer
                hashMap[RescuerTeam._2nd_PHONE] = rescueTeam.secondPhoneNumber
                hashMap[RescuerTeam._3rd_MEMBER] = rescueTeam.thirdRescuer
                hashMap[RescuerTeam._3rd_PHONE] = rescueTeam.thirdPhoneNumber
            }

            teamRepo.saveUserByDataStore(hashMap)
            sendEffect(UiEffect.PobBackStack)
        }
    }

    private fun displayErrorOnUi(message: String) {
        viewModelScope.launch {
            updateState(RequestState.ERROR)
            sendEffect(
                UiEffect.ShowSnackbar(
                    message = message,
                    actionLabel = ActionLabel.ERROR.value
                )
            )
        }
    }


    private fun updateState(state: RequestState) {
        _uiState.update {
            it.copy(teamState = state)
        }
    }

    private fun sendEffect(effect: UiEffect) {
        viewModelScope.launch {
            _effects.emit(effect)
        }
    }


    fun updateUserData() {
        viewModelScope.launch {
            combine(
                dataStore.readString(FIRST_NAME),
                dataStore.readString(FIRST_PHONE),
                dataStore.readString(SECOND_NAME),
                dataStore.readString(SECOND_PHONE),
                dataStore.readString(THIRD_NAME),
                dataStore.readString(THIRD_PHONE)
            ) { values ->

                RescueTeam(
                    firstRescuer = values[0],
                    firstPhoneNumber = values[1],
                    secondRescuer = values[2],
                    secondPhoneNumber = values[3],
                    thirdRescuer = values[4],
                    thirdPhoneNumber = values[5]
                )

            }.collectLatest { rescueTeam ->

                _uiState.update {
                    it.copy(
                        rescueTeam = rescueTeam
                    )
                }
            }
        }
    }
}