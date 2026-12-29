package com.avinexaz.chessai

import java.io.File

class StockfishEngine(private val enginePath: String) {

    private var process: Process? = null

    fun start(): Boolean {
        return try {
            val engine = File(enginePath)
            if (!engine.exists()) return false

            process = ProcessBuilder(engine.absolutePath)
                .redirectErrorStream(true)
                .start()

            send("uci")
            true
        } catch (e: Exception) {
            false
        }
    }

    fun send(command: String) {
        process?.outputStream?.let {
            it.write("$command\n".toByteArray())
            it.flush()
        }
    }

    fun stop() {
        try {
            send("quit")
            process?.destroy()
            process = null
        } catch (_: Exception) {
        }
    }
}
