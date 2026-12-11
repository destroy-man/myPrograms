package ru.korobeynikov.p18channels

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
import kotlinx.coroutines.channels.Channel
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

        /*Отправка одного элемента в канал и получение этого элемента из канала
        val channel = Channel<Int>()
        scope.launch {
            delay(0.3.seconds)
            log("send 5")
            channel.send(5)
            log("send, done")
        }
        scope.launch {
            delay(1.seconds)
            log("receive")
            val i = channel.receive()
            log("receive $i, done")
        }
         */

        /*
        //val channel = Channel<Int>(2) Канал с фиксированным элементов
        //val channel = Channel<Int>(Channel.CONFLATED) Канал хранит 1 значение, каждый send переписывает предыдущее значение
        //val channel = Channel<Int>(Channel.UNLIMITED) Канал ограничен размером памяти
        val channel = Channel<Int>(Channel.BUFFERED) Канал с размером 64 (можно изменить в JVM)
        scope.launch {
            repeat(7) { element ->
                delay(0.3.seconds)
                log("send $element")
                channel.send(element)
            }
            log("close")
            channel.close()
        }
        scope.launch {
            for(element in channel){
                log("received $element")
                delay(1.seconds)
            }
        }
         */

        //Отмена канала
        val channel = Channel<Int>(2)
        scope.launch {
            repeat(7) { element ->
                delay(0.3.seconds)
                log("send $element")
                channel.send(element)
            }
            log("cancel")
            channel.cancel()
        }
        scope.launch {
            for (element in channel) {
                log("received $element")
                delay(1.seconds)
            }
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