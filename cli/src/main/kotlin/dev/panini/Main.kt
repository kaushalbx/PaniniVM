package dev.panini

import java.io.FileDescriptor
import java.io.FileOutputStream
import java.io.PrintStream
import java.nio.charset.StandardCharsets
import kotlin.system.exitProcess

/** With this, anywhere on the command line, only Pāṇini's own sūtras are asked and no vārttika. */
private const val SUTRAS_ONLY = "--sutras-only"

fun main(received: Array<String>) {
    val given = WindowsArguments.asTyped(received)
    // Before anything of the grammar is loaded, which reads it once.
    if (SUTRAS_ONLY in given) System.setProperty(dev.panini.ashtadhyayi.vartika.VartikaSetting.PROPERTY, "off")
    val args = given.filter { it != SUTRAS_ONLY }.toTypedArray()
    val output = PrintStream(FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8)
    System.setOut(output)

    val exitCode = try { CliApplication(output = output).run(args) } catch (failure: dev.panini.execution.HostException) {
        System.err.println("Error: ${failure.message}")
        1
    }
    if (exitCode != 0) exitProcess(exitCode)
}
