package ru.korobeynikov.p14exceptionhandlingnestedcoroutines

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
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    private val handler = CoroutineExceptionHandler { context, throwable ->
        log("$throwable was handled in Coroutine_${context[CoroutineName]?.name}")
    }

    //private val scope = CoroutineScope(Job() + Dispatchers.IO + handler)
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO + handler)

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
        /*Обработка ошибки с помощью try-catch
        scope.launch {
            launch {
                log("coroutine 1_1")
                try {
                    "a".toInt()
                } catch (e: Exception) {
                    log("error $e")
                }
            }
            launch {
                log("coroutine 1_2")
            }
        }
        scope.launch {
            launch {
                log("coroutine 2_1")
            }
            launch {
                log("coroutine 2_2")
            }
        }
         */

        /*Обработка ошибки с помощью CoroutineExceptionHandler
        scope.launch(CoroutineName("1")) {
            launch(CoroutineName("1_1")) {
                TimeUnit.MILLISECONDS.sleep(500)
                log("coroutine 1_1")
                "a".toInt()
            }
            launch(CoroutineName("1_2")) {
                TimeUnit.MILLISECONDS.sleep(1000)
                log("coroutine 1_2")
            }
        }
        scope.launch(CoroutineName("2")) {
            launch(CoroutineName("2_1")) {
                TimeUnit.MILLISECONDS.sleep(1000)
                log("coroutine 2_1")
            }
            launch(CoroutineName("2_2")) {
                TimeUnit.MILLISECONDS.sleep(1000)
                log("coroutine 2_2")
            }
        }
         */

        //Обработка ошибки c использованием Job или SupervisorJob
        scope.launch(CoroutineName("1")) {
            launch(CoroutineName("1_1")) {
                TimeUnit.MILLISECONDS.sleep(1000)
                log("coroutine 1_1\nexception")
                "a".toInt()
            }
            launch(CoroutineName("1_2")) {
                log("coroutine 1_2")
                repeatIsActive()
            }
            repeatIsActive()
        }
        scope.launch(CoroutineName("2")) {
            launch(CoroutineName("2_1")) {
                log("coroutine 2_1")
                repeatIsActive()
            }
            launch(CoroutineName("2_2")) {
                log("coroutine 2_2")
                repeatIsActive()
            }
            repeatIsActive()
        }
    }

    private fun CoroutineScope.repeatIsActive() {
        repeat(5) {
            TimeUnit.MILLISECONDS.sleep(300)
            log("Coroutine_${coroutineContext[CoroutineName]?.name} isActive $isActive")
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", text)
    }
}