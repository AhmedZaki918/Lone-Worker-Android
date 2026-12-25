package com.example.loneworker.util

enum class AuthField {
    NAME,
    TIMER,
    LOCATION
}

enum class RescuerTeam {
    _1st_MEMBER,
    _1st_PHONE,
    _2nd_MEMBER,
    _2nd_PHONE,
    _3rd_MEMBER,
    _3rd_PHONE
}


enum class ErrorNames(val value: String) {
    REQUIRED_FIELDS("0"),
    PERMISSION_DENIED("1"),
    THREE_DIGITS_ONLY("2"),
    REQUIRED_INPUT("3")
}


enum class RequestState {
    IDLE,
    LOADING,
    SUCCESS,
    ERROR
}

enum class ActionLabel(val value: String) {
    SUCCESS("SUCCESS"),
    ERROR("ERROR")
}

