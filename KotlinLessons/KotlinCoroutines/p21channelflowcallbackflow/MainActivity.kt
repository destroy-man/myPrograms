package ru.korobeynikov.p21channelflowcallbackflow

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.channelFlow
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scope = CoroutineScope(Job())

        /*Самописный channelFlow
        val flow = flow {
            coroutineScope {
                val channel = produce {
                    launch {
                        delay(1.seconds)
                        send(1)
                    }
                    launch {
                        delay(1.seconds)
                        send(2)
                    }
                    launch {
                        delay(1.seconds)
                        send(3)
                    }
                }
                channel.consumeEach { element ->
                    emit(element)
                }
            }
        }
         */

        //channelFlow
        val flow = channelFlow {
            launch {
                delay(1.seconds)
                send(1)
            }
            launch {
                delay(1.seconds)
                send(2)
            }
            launch {
                delay(1.seconds)
                send(3)
            }
        }

        scope.launch {
            flow.collect { element ->
                log(element.toString())
            }
        }

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("scope = $scope")
                /*callbackFlow
                CallbackFLowScreen {
                    log("Нажатие на кнопку")
                }
                 */
            }
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", text)
    }
}