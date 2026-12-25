package com.example.loneworker.data.repository

import com.example.loneworker.data.local.Constants.FULL_NAME
import com.example.loneworker.data.local.Constants.LOCATION
import com.example.loneworker.data.local.Constants.TIMER
import com.example.loneworker.util.AuthField
import com.example.loneworker.util.DataStoreRepo
import javax.inject.Inject

class HomeRepo @Inject constructor(
    private val dataStore: DataStoreRepo
) {

    suspend fun isInputValid(
        map: HashMap<AuthField, String>,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        val name = map[AuthField.NAME]
        val timer = map[AuthField.TIMER]
        val location = map[AuthField.LOCATION]

        if (name?.isNotEmpty() == true && timer?.isNotEmpty() == true &&
            location?.isNotEmpty() == true
        ) {
            saveUserByDataStore(
                fullName = name,
                timer = timer,
                location = location
            )
            onSuccess.invoke()
        } else {
            onError.invoke()
        }
    }


    suspend fun saveUserByDataStore(
        fullName: String,
        timer: String,
        location: String
    ) {
        dataStore.apply {
            writeString(FULL_NAME, fullName)
            writeString(TIMER, timer)
            writeString(LOCATION, location)
        }
    }
}