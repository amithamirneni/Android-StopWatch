package com.example.stopwatch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stopwatch.ui.theme.StopWatchTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val viewModel : StopWatchViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StopWatchTheme {
                App(viewModel)
            }
        }
    }
}

 @Composable
 fun App(viewModel: StopWatchViewModel){
     var time by remember { mutableStateOf(0L) }
     viewModel.time.collectAsState().value.let {
         time = it
     }

     val minutes = (time/60000).toString().padStart(2,'0')
     val seconds = ((time/1000)%60).toString().padStart(2,'0')
     val millis = ((time % 1000) / 10).toString().padStart(2, '0')


     Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceEvenly, horizontalAlignment = Alignment.CenterHorizontally){
         Text(text = "$minutes:$seconds:$millis", modifier = Modifier.padding(16.dp), fontSize = 78.sp)
         val currentTime by viewModel.time.collectAsState() // Using delegate for conciseness
         val isRunning = viewModel.isRunning // Assuming isRunning is a simple Boolean property in VM
         val scope = rememberCoroutineScope()

         Row(
             modifier = Modifier.fillMaxWidth(),
             horizontalArrangement = Arrangement.SpaceEvenly
         ) {
             // Resume Button
             if (!isRunning && currentTime != 0L) {
                 Button(onClick = {
                     scope.launch {
                         viewModel.start() // Or resume if you have a separate resume function
                     }
                 }) {
                     Text(text = "Resume")
                 }
             }

             // Start/Stop/Reset Button
             Button(onClick = {
                 scope.launch {
                     if (isRunning) {
                         viewModel.pause()
                     } else if (currentTime != 0L) { // Condition for "Reset"
                         viewModel.reset()
                     } else { // Condition for "Start"
                         viewModel.start()
                     }
                 }
             }) {
                 val buttonText = if (isRunning) {
                     "Stop"
                 } else if (currentTime != 0L) {
                     "Reset"
                 } else {
                     "Start"
                 }
                 Text(text = buttonText)
             }
         }
     }
 }

@Preview(showSystemUi = true)
@Composable
fun previewfun(){
    //App(viewModel)
}