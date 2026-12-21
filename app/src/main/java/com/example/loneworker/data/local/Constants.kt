package com.example.loneworker.data.local

import androidx.datastore.preferences.core.stringPreferencesKey

object Constants {

    // Data Store fields
    const val PREFERENCE_NAME = "lone_worker_preferences"
    val NAME_KEY = stringPreferencesKey(name = "first_name")
}