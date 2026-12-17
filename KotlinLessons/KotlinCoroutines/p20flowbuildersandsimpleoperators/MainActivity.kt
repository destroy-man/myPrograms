package ru.korobeynikov.p20flowbuildersandsimpleoperators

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
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.count
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlin.text.uppercase

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val scope = CoroutineScope(Job())

        /*Билдер flow
        val flow = flow {
            emit("a")
            emit("b")
            emit("c")
        }
         */

        //asFlow
        //val flow = listOf("a", "b", "c").asFlow()

        //flowOf
        //val flow = flowOf("a", "b", "c")

        //Оператор map
        //val flow = flowOf(1, 2, 3).map { it * 10 }

        val flowStrings = flow {
            emit("abc")
            emit("def")
            emit("ghi")
        }

        scope.launch {
            /*Применение самописных Intermediate операторов
            flowStrings.uppercase().startAndEndWith("start", "end").collect { element ->
                log(element)
            }
             */

            /*Оператор count
            val count = flowOf("a", "b", "c").count()
            log("count flow elements = $count")
             */

            //Применение самописного Terminal оператора
            val result = flowStrings.join()
            log("result = $result")
        }

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("scope = $scope")
            }
        }
    }

    //Реализация Intermediate оператора для Flow. Перевод строки в верхний регистр (uppercase)
    fun Flow<String>.uppercase(): Flow<String> = flow {
        collect {
            emit(it.uppercase())
        }
    }

    //Реализация Intermediate оператора для Flow. Добавление первой и последней строки для основного текста (startWith и endWith)
    fun Flow<String>.startAndEndWith(start: String = "", end: String = ""): Flow<String> = flow {
        if (start.isNotEmpty()) emit(start)
        collect {
            emit(it)
        }
        if (end.isNotEmpty()) emit(end)
    }

    //Реализация Terminal оператора для Flow
    suspend fun Flow<String>.join(): String {
        val sb = StringBuilder()
        collect {
            sb.append(it).append(",")
        }
        return sb.toString().substring(0..<sb.length - 1)
    }

    private fun log(text: String) {
        Log.d("myLogs", text)
    }
}