package ru.korobeynikov.p22flowerrorcancelrepeat

import android.accounts.NetworkErrorException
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
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.retry
import kotlinx.coroutines.flow.retryWhen
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scope = CoroutineScope(Job())

        /*Операторы retry и retryWhen
        val flow = flow {
            delay(0.5.seconds)
            emit("1")
            delay(0.5.seconds)
            emit("2")

            1 / 0

            delay(0.5.seconds)
            emit("3")
            delay(0.5.seconds)
            emit("4")
        }
        */

        /*Оператор catch
        val flow = flow {
            delay(0.5.seconds)
            emit("1")
            delay(0.5.seconds)
            emit("2")
            delay(0.5.seconds)
            emit("a")
            delay(0.5.seconds)
            emit("4")
        }
         */

        val flow = flow {
            delay(0.5.seconds)
            emit("1")
            delay(0.5.seconds)
            emit("2")

            if (currentCoroutineContext().isActive) {
                1 / 0

                delay(0.5.seconds)
                emit("3")
                delay(0.5.seconds)
                emit("4")
            }
        }

        scope.launch {
            /*try-catch
            try {
                flow.collect { element ->
                    log("collect $element")
                }
            } catch (e: Exception) {
                log("exception $e")
            }
             */

            /*Оператор catch не сработает
            flow.catch { error ->
                log("catch $error")
            }.map {
                it.toInt()
            }.collect { element ->
                log("collect $element")
            }
             */

            /*Оператор catch сработает
            flow.map {
                it.toInt()
            }.catch { error ->
                log("catch $error")
            }.collect { element ->
                log("collect $element")
            }
             */

            /*Несколько операторов catch
            flow.catch { error ->
                log("catch $error")
            }.map {
                it.toInt()
            }.catch { error ->
                log("catch2 $error")
            }.collect { element ->
                log("collect $element")
            }
             */

            /*Оператор retry
            flow.retry(2) { error ->
                error !is ArithmeticException
            }.collect { element ->
                log("collect $element")
            }
             */

            /*Оператор retry с задержкой
            flow.retry(2) { error ->
                if(error is NetworkErrorException){
                    delay(5.seconds)
                    true
                } else false
            }.collect { element ->
                log("collect $element")
            }
             */

            /*Оператор retryWhen
            flow.retryWhen { cause, attempt ->
                cause is NetworkErrorException && attempt < 5
            }.collect { element ->
                log("collect $element")
            }
             */

            //Приостановка работы Flow через отмену корутины
            flow.collect { element ->
                if (element == "2") {
                    this@launch.cancel()
                }
                log("collect $element")
            }
        }

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("scope = $scope")
            }
        }
    }

    private fun log(text: String) {
        Log.d("myLogs", text)
    }
}