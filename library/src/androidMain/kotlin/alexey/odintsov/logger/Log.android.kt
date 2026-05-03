package alexey.odintsov.logger

import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter

private var dateTimeFormatter: DateTimeFormatter =
    DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSSS").withZone(ZoneId.systemDefault())

actual fun getDateTime(): String {

    return dateTimeFormatter.format(Instant.ofEpochMilli(System.currentTimeMillis()))
}

actual fun outputLog(level: Log.Level, message: String, formattedMessage: String) {
    when (level) {
        Log.Level.VERBOSE -> android.util.Log.v(null, message)
        Log.Level.DEBUG -> android.util.Log.d(null, message)
        Log.Level.INFO -> android.util.Log.i(null, message)
        Log.Level.WARN -> android.util.Log.w(null, message)
        Log.Level.ERROR -> android.util.Log.e(null, message)
    }
}