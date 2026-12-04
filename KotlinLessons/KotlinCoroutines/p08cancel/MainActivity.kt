package ru.korobeynikov.p08cancel

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    private val formatter = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
    private val scope = CoroutineScope(Job())

    var job: Job? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Row(modifier = Modifier.safeContentPadding()) {
                Button(onClick = {
                    onRun()
                }) {
                    Text("Run")
                }
                Button(onClick = {
                    onCancel()
                }) {
                    Text("Cancel")
                }
            }
        }
    }

    private fun onRun() {
        /*Запуск 2х корутин
        log("onRun, start")
        scope.launch {
            log("coroutine, start")
            TimeUnit.MILLISECONDS.sleep(1000)
            log("coroutine, end")
        }
        log("onRun, middle")
        scope.launch {
            log("coroutine2, start")
            TimeUnit.MILLISECONDS.sleep(1500)
            log("coroutine2, end")
        }
        log("onRun, end")
         */

        /*Запуск корутины с отменой и проверкой isActive
        log("onRun, start")
        job = scope.launch {
            log("coroutine, start")
            var x = 0
            while (x < 5 && isActive) {
                TimeUnit.SECONDS.sleep(1)
                log("coroutine, ${x++}, isActive = $isActive")
            }
            log("coroutine, end")
        }
        log("onRun, end")
         */

        //Запуск корутины с отменяемой suspend функцией
        log("onRun, start")
        job = scope.launch {
            log("coroutine, start")
            var x = 0
            while (x < 5) {
                delay(1.seconds)
                log("coroutine, ${x++}, isActive = $isActive")
            }
            log("coroutine, end")
        }
        log("onRun, end")
    }

    private fun onCancel() {
        log("onCancel")
        job?.cancel()
    }

    override fun onStop() {
        super.onStop()
        log("onStop")
        scope.cancel()
    }

    private fun log(text: String) {
        Log.d("myLogs", "${formatter.format(Date())} $text [${Thread.currentThread().name}]")
    }
}