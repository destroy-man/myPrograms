package ru.korobeynikov.p09builderslaunchandasync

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
import kotlinx.coroutines.CoroutineStart
import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    private val formatter = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
    private val scope = CoroutineScope(Job())
    private var job: Job? = null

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
                    onRun2()
                }) {
                    Text("Run2")
                }
            }
        }
    }

    private fun onRun() {
        /*Запуск корутины launch с приостановкой (join)
        scope.launch {
            log("parent coroutine, start")

            val job = launch {
                log("child coroutine, start")
                TimeUnit.MILLISECONDS.sleep(1000)
                log("child coroutine, end")
            }

            log("parent coroutine, wait until child completes")
            job.join()

            log("parent coroutine, end")
        }
         */

        /*Параллельное выполнение корутин launch
        scope.launch {
            log("parent coroutine, start")

            val job = launch {
                TimeUnit.MILLISECONDS.sleep(1000)
            }

            val job2 = launch {
                TimeUnit.MILLISECONDS.sleep(1500)
            }

            log("parent coroutine, wait until child complete")
            job.join()
            job2.join()

            log("parent coroutine, end")
        }
         */

        /*Запуск отложенной корутины
        log("onRun, start")
        job = scope.launch(start = CoroutineStart.LAZY) {
            log("coroutine, start")
            TimeUnit.MILLISECONDS.sleep(1000)
            log("coroutine, end")
        }
        log("onRun, end")
         */

        /*Запуск корутины async
        scope.launch {
            log("parent coroutine, start")

            val deferred = async {
                log("child coroutine, start")
                TimeUnit.MILLISECONDS.sleep(1000)
                log("child coroutine, end")
                "async result"
            }

            log("parent coroutine, wait until child returns result")
            val result = deferred.await()
            log("parent coroutine, child returns: $result")

            log("parent coroutine, end")
        }
         */

        /*Последовательное выполнение suspend функций
        scope.launch {
            log("parent coroutine, start")

            val data = getData()
            val data2 = getData2()
            val result = "$data, $data2"
            log("parent coroutine, child returns: $result")

            log("parent coroutine, end")
        }
         */

        //Параллельное выполнение корутин async
        scope.launch {
            log("parent coroutine, start")

            val data = async { getData() }
            val data2 = async { getData2() }

            log("parent coroutine, wait until children return result")
            val result = "${data.await()}, ${data2.await()}"
            log("parent coroutine, child returns: $result")

            log("parent coroutine, end")
        }
    }

    private fun onRun2() {
        log("onRun2, start")
        job?.start()
        log("onRun2, end")
    }

    private suspend fun getData(): String {
        delay(1.seconds)
        return "data"
    }

    private suspend fun getData2(): String {
        delay(1.5.seconds)
        return "data2"
    }

    private fun log(text: String) {
        Log.d("myLogs", "${formatter.format(Date())} $text [${Thread.currentThread().name}]")
    }
}