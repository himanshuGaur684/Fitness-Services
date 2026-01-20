package dev.himanshu.fitnessservices

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import dev.himanshu.fitnessservices.ui.theme.FitnessServicesTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            FitnessServicesTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                    }) { innerPadding ->

                    MainScreen(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize(),
                        onStartedServiceStart = { },
                        onStartedServiceStop = { },
                        onBoundServiceStartClick = { },
                        onBoundServiceStopClick = { },
                        onForegroundServiceStartClick = { },
                        onForegroundServiceStopClick = { },
                    )
                }
            }
        }
    }

    override fun onDestroy() {
//        stopService(startedServiceIntent)
        Log.d("startService", "onDestroy: ")
        super.onDestroy()
    }
}



