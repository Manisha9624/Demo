package com.androidmate.fcmpushnotificationhttpv1

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

import com.androidmate.fcmpushnotificationhttpv1.ui.theme.FcmPushNotificationHttpV1Theme


class MainActivity : ComponentActivity() {

    private val viewModel: ChatViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestNotificationPermissions()
        enableEdgeToEdge()
        setContent {
            FcmPushNotificationHttpV1Theme {
                Surface(
                    color = MaterialTheme.colorScheme.background,
                    modifier = Modifier.fillMaxSize()
                ) {
                    val state = viewModel.state
                    if(state.isEnteringToken){
                        EnterTokenDialog(
                            token = state.remoteToken,
                            onTokenChange = viewModel:: onRemoteTokenChange,
                            onSubmit = viewModel:: onSubmitRemoteToken
                        )
                    } else{
                        ChatScreen(
                            messageText = state.messageText,
                            onMessageSend = {
                                viewModel.sendMessgae(isBroadcast = false)
                            },
                            onMessageBroadcast = {
                                viewModel.sendMessgae(isBroadcast = true)

                                },
                            onMessageChange = viewModel::onMessageChange
                        )
                            }

                    }
                }


            }
        }

    private fun requestNotificationPermissions() {
        if (Build.VERSION.SDK_INT>=Build.VERSION_CODES.TIRAMISU){
            val hasPermission = ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.POST_NOTIFICATIONS
            )== PackageManager.PERMISSION_GRANTED

            if(!hasPermission){
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    0
                )
            }
        }
    }
}


