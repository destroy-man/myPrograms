package ru.korobeynikov.p11dispatchers

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.asCoroutineDispatcher
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlin.coroutines.resume
import kotlin.coroutines.suspendCoroutine

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //val scope = CoroutineScope(Dispatchers.Default)
        //val scope = CoroutineScope(Dispatchers.IO)
        /*Корутина с одним потоком
        val scope = CoroutineScope(Executors.newSingleThreadExecutor().asCoroutineDispatcher())
        repeat(12) { index ->
            scope.launch {
                log("coroutine $index, start")
                TimeUnit.MILLISECONDS.sleep(100)
                log("coroutine $index, end")
            }
        }
         */

        var data by mutableStateOf("")
        /*Корутина выполняющаяся в Main потоке
        val scope = CoroutineScope(Dispatchers.Main)
        scope.launch {
            data = getData()
        }
         */

        val scope = CoroutineScope(Dispatchers.Unconfined)
        scope.launch {
            log("start coroutine")
            data = getData()
            log("end coroutine")
        }

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("scope = $scope")
                Text("data = $data")
            }
        }
    }

    private suspend fun getData() = suspendCancellableCoroutine {
        log("suspend function, start")
        thread {
            log("suspend function, background work")
            TimeUnit.MILLISECONDS.sleep(1000)
            it.resume("Data!")
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", "$text [${Thread.currentThread().name}]")
    }
}