package ru.korobeynikov.p32workmanagertransmissionreceptiondata.workers

import android.content.Context
import android.util.Log
import androidx.work.Data
import androidx.work.Worker
import androidx.work.WorkerParameters
import ru.korobeynikov.p32workmanagertransmissionreceptiondata.Constants
import java.util.concurrent.TimeUnit

class MyWorker2(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        Log.d(Constants.TAG, "${javaClass.simpleName} start")
        TimeUnit.SECONDS.sleep(2)
        Log.d(Constants.TAG, "${javaClass.simpleName} end")

        val output = Data.Builder().putString("keyA", "value2")
            .putInt("keyB", 2)
            .putString("keyD", "valueD")
            .build()
        return Result.success(output)
    }

    override fun onStopped() {
        super.onStopped()
        Log.d(Constants.TAG, "${javaClass.simpleName} onStopped")
    }
}