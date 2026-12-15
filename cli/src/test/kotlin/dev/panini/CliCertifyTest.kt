package dev.panini

import kotlin.test.Test
import kotlin.test.assertTrue

class CliCertifyTest {
    @Test fun `certify prints each word with its derived form and sutra trail`() {
        val file = kotlin.io.path.createTempFile(suffix = ".pvm").toFile().apply {
            writeText("द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।\n")
            deleteOnExit()
        }
        val output = runCli(arrayOf("--certify", file.path))
        assertTrue(output.any { it.startsWith("द्वि+औट् → ") }, output.take(5).toString())
        assertTrue(output.any { it.startsWith("युज्+णिच्+लोट्+सिप् → ") })
        // Trail lines name a sūtra number first: "3.4.78 — …".
        assertTrue(output.any { Regex("""^\d\.\d\.\d+ — """).containsMatchIn(it) })
    }
}
