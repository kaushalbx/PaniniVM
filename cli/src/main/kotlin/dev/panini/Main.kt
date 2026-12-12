package dev.panini

import java.io.FileDescriptor
import java.io.FileOutputStream
import java.io.PrintStream
import java.nio.charset.StandardCharsets
import kotlin.system.exitProcess

fun main(args: Array<String>) {
    val output = PrintStream(FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8)
    System.setOut(output)

    val exitCode = try { CliApplication(output = output).run(args) } catch (failure: dev.panini.execution.HostException) {
        System.err.println("Error: ${failure.message}")
        1
    }
    if (exitCode != 0) exitProcess(exitCode)
}
