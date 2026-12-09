package ru.korobeynikov.p13exceptionhandling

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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class MainActivity : ComponentActivity() {

    val handler = CoroutineExceptionHandler { context, throwable ->
        //log("handled $throwable") Обработка ошибки c помощью CoroutineExceptionHandler
        log("first coroutine exception $throwable")
    }

    private val formatter = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())

    //private val scope = CoroutineScope(Job() + handler)
    private val scope = CoroutineScope(SupervisorJob() + handler)
    private val scope2 = CoroutineScope(Job())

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
            try {
                "a".toInt()
            } catch (e: Exception) {
                log("exception $e")
            }
        }
         */

        /*Обработка ошибки c помощью CoroutineExceptionHandler
        scope.launch(handler) {
            "a".toInt()
        }
         */

        /*Обработка ошибки в одном scope
        scope.launch(handler) {
            TimeUnit.MILLISECONDS.sleep(1000)
            "a".toInt()
        }

        scope.launch {
            repeat(5) {
                TimeUnit.MILLISECONDS.sleep(300)
                log("second coroutine isActive $isActive")
            }
        }
         */

        /*Обработка ошибки в 2х scope
        scope.launch {
            TimeUnit.MILLISECONDS.sleep(1000)
            "a".toInt()
        }

        scope2.launch {
            repeat(5) {
                TimeUnit.MILLISECONDS.sleep(300)
                log("second coroutine isActive $isActive")
            }
        }
         */

        //Обработка ошибки с помощью SupervisorJob
        scope.launch {
            TimeUnit.MILLISECONDS.sleep(1000)
            "a".toInt()
        }

        scope.launch {
            repeat(5) {
                TimeUnit.MILLISECONDS.sleep(300)
                log("second coroutine isActive $isActive")
            }
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", "${formatter.format(Date())} $text")
    }
}