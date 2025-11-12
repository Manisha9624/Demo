package com.androidmate.fcmpushnotificationhttpv1

import org.w3c.dom.Text

data class ChatState(
    val isEnteringToken: Boolean = true,
    val remoteToken: String = "",
    val messageText: String = ""
)
