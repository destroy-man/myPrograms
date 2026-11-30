package ru.korobeynikov.p32workmanagertransmissionreceptiondata

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import androidx.work.ArrayCreatingInputMerger
import androidx.work.Data
import androidx.work.OneTimeWorkRequest
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.setInputMerger
import kotlinx.coroutines.launch
import ru.korobeynikov.p32workmanagertransmissionreceptiondata.workers.MyWorker1
import ru.korobeynikov.p32workmanagertransmissionreceptiondata.workers.MyWorker2
import ru.korobeynikov.p32workmanagertransmissionreceptiondata.workers.MyWorker3
import ru.korobeynikov.p32workmanagertransmissionreceptiondata.workers.MyWorker4

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //val myData = Data.Builder().putString("keyA", "value1").putInt("keyB", 1).build()

        val myWorkRequest1 = OneTimeWorkRequest.Builder(MyWorker1::class)
            //.setInputData(myData) отправка данных в задачу
            .build()
        val myWorkRequest2 = OneTimeWorkRequest.Builder(MyWorker2::class).build()
        val myWorkRequest3 = OneTimeWorkRequest.Builder(MyWorker3::class)
            .setInputMerger(ArrayCreatingInputMerger::class)
            .build()
        val myWorkRequest4 = OneTimeWorkRequest.Builder(MyWorker4::class)
            .setInputMerger(MyMerger::class)
            .build()
        val workManager = WorkManager.getInstance(this)

        //workManager.enqueue(myWorkRequest1)

        workManager.beginWith(listOf(myWorkRequest1, myWorkRequest2))
            .then(listOf(myWorkRequest3, myWorkRequest4))
            .enqueue()

        /*Получение данных из задачи
        lifecycleScope.launch {
            workManager.getWorkInfoByIdFlow(myWorkRequest1.id).collect { workInfo ->
                if(workInfo?.state == WorkInfo.State.SUCCEEDED){
                    val valueC = workInfo.outputData.getString("keyC")
                    val valueD = workInfo.outputData.getInt("keyD",0)
                    Log.d(Constants.TAG, "value c = $valueC, value d = $valueD")
                }
            }
        }
         */

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                Text("work request 1  = $myWorkRequest1")
                Text("work request 2  = $myWorkRequest2")
                Text("work request 3  = $myWorkRequest3")
                Text("work request 4  = $myWorkRequest4")
            }
        }
    }
}