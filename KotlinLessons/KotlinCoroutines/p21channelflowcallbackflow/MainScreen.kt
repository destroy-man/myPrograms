package ru.korobeynikov.p21channelflowcallbackflow

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.debounce
import kotlin.time.Duration.Companion.milliseconds

@OptIn(FlowPreview::class)
@Composable
fun CallbackFLowScreen(log: () -> Unit) {
    var clickListener by remember { mutableStateOf<(() -> Unit)?>(null) }
    val clickFlow = remember {
        callbackFlow {
            clickListener = {
                trySend(Unit)
            }
            awaitClose {
                clickListener = null
            }
        }
    }

    LaunchedEffect(clickFlow) {
        clickFlow.debounce(500.milliseconds).collect {
            log()
        }
    }

    Button(onClick = {
        clickListener?.invoke()
    }) {
        Text("Нажми меня")
    }
}