package ru.korobeynikov.p17coroutinescopesupervisorscope

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineName
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.supervisorScope
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    private val handler = CoroutineExceptionHandler { context, throwable ->
        log("$throwable was handled in Coroutine_${context[CoroutineName]?.name}")
    }

    //private val scope = CoroutineScope(Job()) coroutineScope
    private val scope = CoroutineScope(Job() + handler)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Button(onClick = {
                    onRun()
                }) {
                    Text("Run")
                }
            }
        }
    }

    private fun onRun() {
        scope.launch(CoroutineName("1")) {
            /*coroutineScope
            try {
                //twoCoroutines() coroutineScope в suspend функции
                coroutineScope {
                    launch(CoroutineName("1_1")) {
                        delay(0.5.seconds)
                        log("coroutine 1_1")
                    }
                    launch(CoroutineName("1_2")) {
                        delay(1.seconds)
                        log("coroutine 1_2")
                        "a".toInt()
                    }
                }
            } catch (e: Exception) {
                log("$e was handled in Coroutine_${coroutineContext[CoroutineName]?.name}")
            }
             */

            //supervisorScope
            supervisorScope {
                launch(CoroutineName("1_1")) {
                    delay(0.5.seconds)
                    log("coroutine 1_1")
                }
                launch(CoroutineName("1_2")) {
                    delay(1.seconds)
                    log("coroutine 1_2")
                    "a".toInt()
                }
            }
            launch(CoroutineName("1_3")) {
                delay(1.5.seconds)
                log("coroutine 1_3")
            }
            launch(CoroutineName("1_4")) {
                delay(2.seconds)
                log("coroutine 1_4")
            }
        }
    }

    private suspend fun twoCoroutines() {
        coroutineScope {
            launch(CoroutineName("1_1")) {
                delay(0.5.seconds)
                log("coroutine 1_1")
            }
            launch(CoroutineName("1_2")) {
                delay(1.seconds)
                log("coroutine 1_2")
                "a".toInt()
            }
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", text)
    }
}