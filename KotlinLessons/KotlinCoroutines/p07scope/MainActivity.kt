package ru.korobeynikov.p07scope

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
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    val tag = "myLogs"
    private val scope = CoroutineScope(Job())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val job = scope.launch {
            delay(3.seconds)
            Log.d(tag, "$this")
            Log.d(tag, "first parent coroutine")
            launch {
                delay(3.seconds)
                Log.d(tag, "first child coroutine")
            }
        }
        scope.launch {
            delay(3.seconds)
            Log.d(tag, "second coroutine")
        }
        scope.launch {
            delay(3.seconds)
            Log.d(tag, "third coroutine")
        }

        Log.d(tag, "$job")

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("scope = $scope")
            }
        }
    }

    override fun onStop() {
        super.onStop()
        scope.cancel()
    }
}