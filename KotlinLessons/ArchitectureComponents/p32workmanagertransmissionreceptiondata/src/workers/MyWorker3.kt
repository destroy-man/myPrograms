package ru.korobeynikov.p32workmanagertransmissionreceptiondata.workers

import android.content.Context
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters
import ru.korobeynikov.p32workmanagertransmissionreceptiondata.Constants
import java.util.concurrent.TimeUnit

class MyWorker3(context: Context, workerParams: WorkerParameters) : Worker(context, workerParams) {

    override fun doWork(): Result {
        Log.d(Constants.TAG, "${javaClass.simpleName} start")
        TimeUnit.SECONDS.sleep(3)

        //OverwritingInputMerger
        //Log.d(Constants.TAG,"work3, data ${inputData.keyValueMap}")

        //ArrayCreatingInputMerger
        val valueA = inputData.getNullableStringArray("keyA")
        val valueB = inputData.getIntArray("keyB")
        val valueC = inputData.getNullableStringArray("keyC")
        val valueD = inputData.getNullableStringArray("keyD")
        Log.d(
            Constants.TAG, "value a = ${valueA.contentToString()},\n" +
                    "value b = ${valueB.contentToString()}\n" +
                    "value c = ${valueC.contentToString()}\n" +
                    "value d = ${valueD.contentToString()}"
        )

        Log.d(Constants.TAG, "${javaClass.simpleName} end")
        return Result.success()
    }

    override fun onStopped() {
        super.onStopped()
        Log.d(Constants.TAG, "${javaClass.simpleName} onStopped")
    }
}