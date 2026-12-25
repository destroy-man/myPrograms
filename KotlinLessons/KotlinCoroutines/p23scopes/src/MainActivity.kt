package ru.korobeynikov.p23scopes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.seconds

class MainActivity : ComponentActivity() {

    //val scope = lifecycleScope
    //val scope = MainScope()
    val scope = CoroutineScope(Job() + Dispatchers.Main) //свой Scope

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        scope.launch {
            while (true) {
                delay(1.seconds)
                Utils.log("work")
            }
        }

        setContent {
            Column(modifier = Modifier.safeContentPadding()) {
                //MainScreen() viewModelScope
                Text("scope = $scope")
            }
        }
    }

    //MainScope и свой Scope
    override fun onStop() {
        super.onStop()
        scope.cancel()
    }
}