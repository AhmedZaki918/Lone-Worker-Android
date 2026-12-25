package com.example.loneworker.presentation.home

import androidx.lifecycle.viewModelScope
import com.example.loneworker.data.local.Constants.FULL_NAME
import com.example.loneworker.data.local.Constants.LOCATION
import com.example.loneworker.data.local.Constants.TIMER
import com.example.loneworker.data.repository.HomeRepo
import com.example.loneworker.presentation.navigation.Screen
import com.example.loneworker.util.ActionLabel
import com.example.loneworker.util.AuthField
import com.example.loneworker.util.BaseViewModel
import com.example.loneworker.util.DataStoreRepo
import com.example.loneworker.util.ErrorNames
import com.example.loneworker.util.RequestState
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
class HomeViewModel @Inject constructor(
    private val homeRepo: HomeRepo,
    private val dataStore: DataStoreRepo
) : BaseViewModel<HomeIntent>() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _effects = MutableSharedFlow<UiEffect>()
    val effects = _effects.asSharedFlow()

    init {
        updateUserData()
    }


    override fun onIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.UpdateTextField -> updateTextField(intent.textFieldType, intent.value)
            is HomeIntent.RescueTeam -> sendEffect(UiEffect.Navigate(Screen.TEAM_SCREEN.route))
            is HomeIntent.StartTimer -> checkUserInput()
            is HomeIntent.DisplayError -> displayErrorOnUi(intent.message)
        }
    }

    private fun checkUserInput(){
        viewModelScope.launch {
            val hashMap = HashMap<AuthField, String>()

            uiState.value.apply {
                hashMap[AuthField.NAME] = name
                hashMap[AuthField.TIMER] = timer
                hashMap[AuthField.LOCATION] = location
            }

            homeRepo.isInputValid(
                map = hashMap,
                onSuccess = {
                    sendEffect(UiEffect.Navigate(Screen.TIMER_SCREEN.route))
                },
                onError = {
                    displayErrorOnUi(ErrorNames.REQUIRED_FIELDS.value)
                }
            )
        }
    }

    private fun sendEffect(effect: UiEffect) {
        viewModelScope.launch {
            _effects.emit(effect)
        }
    }


    private fun updateTextField(
        textFieldType: AuthField,
        value: String
    ) {
        viewModelScope.launch {
            when (textFieldType) {
                AuthField.NAME -> {
                    _uiState.update {
                        it.copy(name = value)
                    }
                }

                AuthField.TIMER -> {
                    _uiState.update {
                        it.copy(timer = value)
                    }
                }

                AuthField.LOCATION -> {
                    _uiState.update {
                        it.copy(location = value)
                    }
                }
                else -> Unit
            }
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
            it.copy(homeState = state)
        }
    }

    fun updateUserData(){
        viewModelScope.launch {
            combine(
                dataStore.readString(FULL_NAME),
                dataStore.readString(TIMER),
                dataStore.readString(LOCATION)
            ) { name, timer, location ->

                _uiState.update {
                    it.copy(
                        name = name,
                        timer = timer,
                        location = location
                    )
                }

            }.collectLatest {  }
        }
    }
}