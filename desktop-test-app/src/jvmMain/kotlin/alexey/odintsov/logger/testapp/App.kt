package alexey.odintsov.logger.testapp

import alexey.odintsov.logger.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
@Preview
fun App() {
    Column(
        modifier = Modifier
            .safeContentPadding()
            .fillMaxSize(),
    ) {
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