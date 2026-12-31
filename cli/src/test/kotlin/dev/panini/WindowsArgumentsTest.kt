package dev.panini

import java.io.File
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals
import kotlin.test.assertNull

class WindowsArgumentsTest {
    @Test fun `only what follows the main class is an argument`() {
        assertContentEquals(arrayOf("--paradigm", "राम"), WindowsArguments.afterMainClass(listOf("java", "-cp", "x", "dev.panini.MainKt", "--paradigm", "राम")))
        assertNull(WindowsArguments.afterMainClass(listOf("java", "-jar", "other.jar", "राम")))
    }

    /** Through a Java of its own, since only then does the command line pass through the launcher. */
    @Test fun `a Devanagari argument arrives as it was typed`() {
        val java = File(System.getProperty("java.home"), "bin/java").path
        val process = ProcessBuilder(java, "-XX:TieredStopAtLevel=1", "--enable-native-access=ALL-UNNAMED", "-cp", System.getProperty("panini.cli.test.classpath"),
            "dev.panini.MainKt", "--derive", "राम", "SASTHI", "BAHUVACANA").redirectErrorStream(true).start()
        val said = process.inputStream.bufferedReader(Charsets.UTF_8).readLines()
        process.waitFor()
        assertEquals("SASTHI BAHUVACANA: रामाणाम्", said.first())
    }
}
