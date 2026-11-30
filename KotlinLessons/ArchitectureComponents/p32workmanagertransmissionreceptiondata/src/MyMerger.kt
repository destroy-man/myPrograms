package ru.korobeynikov.p32workmanagertransmissionreceptiondata

import androidx.work.Data
import androidx.work.InputMerger

class MyMerger : InputMerger() {
    override fun merge(inputs: List<Data>): Data {
        val output = Data.Builder()
        val mergedValues = hashMapOf<String, Any?>()
        inputs.forEach { input ->
            mergedValues.putAll(input.keyValueMap)
        }
        output.putAll(mergedValues)
        output.putInt("input_data_count", inputs.size - 1)
        return output.build()
    }
}