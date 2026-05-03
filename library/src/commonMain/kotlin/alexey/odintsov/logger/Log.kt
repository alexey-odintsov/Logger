package alexey.odintsov.logger

import java.io.File
import java.io.FileWriter


object Log {
    private const val MAX_FILE_SIZE = 5_000_000L

    enum class Level {
        VERBOSE,
        DEBUG,
        INFO,
        WARN,
        ERROR,
    }

    private var file: File? = null
    private var fw: FileWriter? = null
    private var printToConsole: Boolean = false
    private var printTraceElements: Boolean = false
    private var fileLogLevel: Level = Level.DEBUG

    fun init(
        logFileName: String? = null,
        printToConsole: Boolean = false,
        printTraceElements: Boolean = false,
        fileLogLevel: Level = Level.DEBUG
    ) {
        if (logFileName != null) {
            file = File(logFileName)
        }
        val f = file ?: return

        fw = FileWriter(file, true)
        if (!f.parentFile.exists()) {
            f.parentFile.mkdirs()
        }
        if (!f.exists()) {
            f.createNewFile()
        }

        this.printToConsole = printToConsole
        this.printTraceElements = printTraceElements
        this.fileLogLevel = fileLogLevel
    }

    fun v(message: String) = log(message, Level.VERBOSE)
    fun d(message: String) = log(message, Level.DEBUG)
    fun i(message: String) = log(message, Level.INFO)
    fun w(message: String) = log(message, Level.WARN)
    fun e(message: String) = log(message, Level.ERROR)

    /**
     * Writes raw message to file
     */
    fun r(message: String) {
        writeLog(message)
    }

    /**
     * Writes log message to file
     */
    fun log(
        message: String,
        level: Level = Level.DEBUG
    ) {
        val formattedMessage = if (printTraceElements) {
            val stackTrace = Thread.currentThread().stackTrace
            val element = stackTrace[3]
            val className = element.className.substringAfterLast('.')
            val methodName = element.methodName
            val lineNumber = element.lineNumber
            "${getDateTime()} ${level.name} [$className][$methodName#$lineNumber] $message"
        } else {
            "${getDateTime()} ${level.name} $message"
        }
        if (printToConsole) {
            outputLog(level, message, formattedMessage)
        }
        if (level >= fileLogLevel) {
            writeLog(formattedMessage)
        }
    }



    private fun writeLog(text: String) {
        if (file == null) {
            println(text)
            // todo Rotate log file
        } else if ((file?.length() ?: 0) > MAX_FILE_SIZE) {
            fw?.write("\r\n$text")
            fw?.flush()
        } else {
            fw?.append("\r\n$text")
            fw?.flush()
        }
    }
}

expect fun getDateTime(): String
expect fun outputLog(level: Log.Level, message: String, formattedMessage: String)