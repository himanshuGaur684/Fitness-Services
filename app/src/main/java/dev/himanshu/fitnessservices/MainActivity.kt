package dev.himanshu.fitnessservices

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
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

                    MainScreen(modifier = Modifier
                        .padding(innerPadding)
                        .fillMaxSize())

                }
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        StartedService(onStart = {}, onEnd = {})

        BoundService(onStart = {}, onEnd = {})
        ForegroundService(onStart = {}, onEnd = {})
    }
}

@Composable
private fun StartedService(
    modifier: Modifier = Modifier,
    onStart: () -> Unit,
    onEnd: () -> Unit
) {
    Card(
        modifier = modifier
            .padding(12.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(color = Color.Black)
                .fillMaxWidth(), contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = Modifier.padding(4.dp),
                text = "Timer Service",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = "00:03:45",
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(onClick = onStart) { Text("Start") }
            Spacer(Modifier.width(12.dp))
            Button(onClick = onEnd) { Text("Stop") }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun BoundService(
    modifier: Modifier = Modifier,
    onStart: () -> Unit,
    onEnd: () -> Unit
) {
    Card(
        modifier = modifier
            .padding(12.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(color = Color.Black)
                .fillMaxWidth(), contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = Modifier.padding(4.dp),
                text = "Music Service",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = "Now Playing: Tamsa tat",
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(onClick = onStart) { Text("Play") }
            Spacer(Modifier.width(12.dp))
            Button(onClick = onEnd) { Text("Pause") }
        }
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
private fun ForegroundService(
    modifier: Modifier = Modifier,
    onStart: () -> Unit,
    onEnd: () -> Unit
) {
    Card(
        modifier = modifier
            .padding(12.dp)
            .fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .background(color = Color.Black)
                .fillMaxWidth(), contentAlignment = Alignment.Center
        ) {
            Text(
                modifier = Modifier.padding(4.dp),
                text = "Step Tracker Service",
                color = Color.White,
                style = MaterialTheme.typography.titleLarge
            )
        }
        Spacer(Modifier.height(8.dp))
        Text(
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            text = "Steps: 100",
            style = MaterialTheme.typography.titleLarge
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(onClick = onStart) { Text("Start") }
            Spacer(Modifier.width(12.dp))
            Button(onClick = onEnd) { Text("Stop") }
        }
        Spacer(Modifier.height(8.dp))
    }
}