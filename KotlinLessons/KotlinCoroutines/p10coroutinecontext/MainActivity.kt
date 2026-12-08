package ru.korobeynikov.p10coroutinecontext

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.EmptyCoroutineContext

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val userData = UserData(1, "name1", 10)
        //Контекст из 1 элемента
        //val scope = CoroutineScope(Dispatchers.Default)

        //val scope = CoroutineScope(Job() + Dispatchers.Default + userData)
        //log("context = ${scope.coroutineContext}")
        //log("context = ${scope.coroutineContext[UserData]}")

        //val scope = CoroutineScope(EmptyCoroutineContext)

        /*Scope с неизменяемым контекстом
        val scope = CoroutineScope(Dispatchers.Main)
        log("scope, ${contextToString(scope.coroutineContext)}")
        scope.launch {
            log("coroutine, level1, ${contextToString(coroutineContext)}")
            launch {
                log("coroutine, level2, ${contextToString(coroutineContext)}")
                launch {
                    log("coroutine, level3, ${contextToString(coroutineContext)}")
                }
            }
        }
         */

        //Scope с изменяемым контекстом
        val scope = CoroutineScope(Job() + Dispatchers.Main)
        log("scope, ${contextToString(scope.coroutineContext)}")
        scope.launch {
            log("coroutine, level1, ${contextToString(coroutineContext)}")
            launch(userData) {
                log("coroutine, level2, ${contextToString(coroutineContext)}")
                launch(Dispatchers.Default) {
                    log("coroutine, level3, ${contextToString(coroutineContext)}")
                }
            }
        }

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("scope = $scope")
            }
        }
    }

    private fun contextToString(context: CoroutineContext): String {
        return if (context[UserData] != null) {
            "Job = ${context[Job]}, Dispatcher = ${context[ContinuationInterceptor]}, " +
                    "userData = ${context[UserData]}"
        } else {
            "Job = ${context[Job]}, Dispatcher = ${context[ContinuationInterceptor]}"
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", text)
    }
}