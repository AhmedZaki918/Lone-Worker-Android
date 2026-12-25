package com.example.loneworker.data.repository

import com.example.loneworker.data.local.Constants.FIRST_NAME
import com.example.loneworker.data.local.Constants.FIRST_PHONE
import com.example.loneworker.data.local.Constants.SECOND_NAME
import com.example.loneworker.data.local.Constants.SECOND_PHONE
import com.example.loneworker.data.local.Constants.THIRD_NAME
import com.example.loneworker.data.local.Constants.THIRD_PHONE
import com.example.loneworker.util.DataStoreRepo
import com.example.loneworker.util.RescuerTeam
import javax.inject.Inject

class TeamRepo @Inject constructor(
    private val dataStore: DataStoreRepo
) {

     fun isInputValid(
        username: String ,
        phoneNumber : String,
        onSuccess: () -> Unit,
        onError: () -> Unit
    ) {
        if (username.isNotEmpty()  && phoneNumber.isNotEmpty()) {
            onSuccess.invoke()
        } else {
            onError.invoke()
        }
    }


    suspend fun saveUserByDataStore(
        map: HashMap<RescuerTeam, String>
    ) {
        dataStore.apply {
            writeString(FIRST_NAME, map[RescuerTeam._1st_MEMBER]!!)
            writeString(FIRST_PHONE, map[RescuerTeam._1st_PHONE]!!)
            writeString(SECOND_NAME, map[RescuerTeam._2nd_MEMBER]!!)
            writeString(SECOND_PHONE, map[RescuerTeam._2nd_PHONE]!!)
            writeString(THIRD_NAME,  map[RescuerTeam._3rd_MEMBER]!!)
            writeString(THIRD_PHONE, map[RescuerTeam._3rd_PHONE]!!)
        }
    }
}