package alexey.odintsov.logger.androidtestapp

import alexey.odintsov.logger.Log
import android.app.Application

class App: Application() {
    override fun onCreate() {
        super.onCreate()
        Log.init(
            logFileName = filesDir.absolutePath + "/logger_test_app.txt",
            printToConsole = true,
        )
    }
}