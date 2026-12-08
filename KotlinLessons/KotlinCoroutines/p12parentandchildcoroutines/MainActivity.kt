package ru.korobeynikov.p12parentandchildcoroutines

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
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    private val formatter = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scope = CoroutineScope(Job())

        val job = scope.launch {
            log("parent start")
            launch {
                log("child start")
                delay(1.seconds)
                log("child end")
            }
            log("parent end")
        }

        scope.launch {
            delay(0.5.seconds)
            log("parent job is active: ${job.isActive}")
            delay(1.seconds)
            log("parent job is active: ${job.isActive}")
        }

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("scope = $scope")
            }
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", "${formatter.format(Date())} $text")
    }
}