package ru.korobeynikov.p32workmanagertransmissionreceptiondata.workers

import android.content.Context
import android.util.Log
import androidx.work.Data
import androidx.work.Worker
import androidx.work.WorkerParameters
import ru.korobeynikov.p32workmanagertransmissionreceptiondata.Constants
import java.util.concurrent.TimeUnit

class MyWorker1(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        Log.d(Constants.TAG, "${javaClass.simpleName} start")
        TimeUnit.SECONDS.sleep(1)

        /*Получение отправленных данных
        val valueA = inputData.getString("keyA")
        val valueB = inputData.getInt("keyB",0)
        Log.d(Constants.TAG, "value a = $valueA, value b = $valueB")
         */

        Log.d(Constants.TAG, "${javaClass.simpleName} end")

        /*Отправка данных
        val output = Data.Builder().putString("keyC", "value11").putInt("keyD", 11).build()
        return Result.success(output)
         */

        val output = Data.Builder().putString("keyA", "value1")
            .putInt("keyB", 1)
            .putString("keyC", "valueC")
            .build()
        return Result.success(output)
    }

    override fun onStopped() {
        super.onStopped()
        Log.d(Constants.TAG, "${javaClass.simpleName} onStopped")
    }
}