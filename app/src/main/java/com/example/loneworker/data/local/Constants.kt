package com.example.loneworker.data.local

import androidx.datastore.preferences.core.stringPreferencesKey

object Constants {

    // Data Store fields
    const val PREFERENCE_NAME = "lone_worker_preferences"

    val FULL_NAME = stringPreferencesKey(name = "full_name")
    val TIMER = stringPreferencesKey(name = "timer")
    val LOCATION = stringPreferencesKey("location")

    val FIRST_NAME = stringPreferencesKey(name = "first_name")
    val FIRST_PHONE = stringPreferencesKey(name = "first_phone")
    val SECOND_NAME = stringPreferencesKey(name = "second_name")
    val SECOND_PHONE = stringPreferencesKey(name = "second_phone")
    val THIRD_NAME = stringPreferencesKey(name = "third_name")
    val THIRD_PHONE = stringPreferencesKey(name = "third_phone")

    // Timer Format
    const val HOURS_FORMAT = "%02d:%02d:%02d"
    const val MINUTES_FORMAT =  "%02d:%02d"

    // Priorities
    const val HIGH_PRIORITY: Byte = 1
    const val MEDIUM_PRIORITY: Byte = 2
    const val LOW_PRIORITY: Byte = 3
}