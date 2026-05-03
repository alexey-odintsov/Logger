package alexey.odintsov.logger.androidtestapp

import alexey.odintsov.logger.Log
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier
            .padding(innerPadding)
            .fillMaxSize()) {
            Button(onClick = { Log.v("Verbose message")}) {
                Text("Verbose message")
            }
            Button(onClick = { Log.d("Debug message")}) {
                Text("Debug message")
            }
            Button(onClick = { Log.i("Info message")}) {
                Text("Info message")
            }
            Button(onClick = { Log.w("Warning message")}) {
                Text("Warning message")
            }
            Button(onClick = { Log.e("Error message")}) {
                Text("Error message")
            }
        }
    }
}
