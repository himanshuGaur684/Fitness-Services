package dev.himanshu.fitnessservices

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun MainScreen(
    modifier: Modifier = Modifier,
    onStartedServiceStart: () -> Unit,
    onStartedServiceStop: () -> Unit,
    onBoundServiceStartClick: () -> Unit,
    onBoundServiceStopClick: () -> Unit,
    onForegroundServiceStartClick: () -> Unit,
    onForegroundServiceStopClick: () -> Unit
) {
    Column(modifier = modifier.fillMaxSize()) {
        StartedService(
            onStart = onStartedServiceStart,
            onEnd = onStartedServiceStop
        )
        BoundService(
            onStart = onBoundServiceStartClick,
            onEnd = onBoundServiceStopClick
        )
        ForegroundService(
            onStart = onForegroundServiceStartClick,
            onEnd = onForegroundServiceStopClick
        )
    }
}