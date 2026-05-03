package alexey.odintsov.logger.testapp

import alexey.odintsov.logger.Log
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Log.init(
        logFileName = System.getProperty("user.home") + "/logger_test_app.txt",
        printToConsole = true,
        printTraceElements = false,
        fileLogLevel = Log.Level.DEBUG
    )

    Log.i("Start application")

    Window(
        onCloseRequest = ::exitApplication,
        title = "Logger test app",
    ) {
        Log.i("Recompose window")
        App()
    }
}