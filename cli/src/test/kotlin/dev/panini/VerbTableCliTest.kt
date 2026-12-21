package dev.panini

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class VerbTableCliTest {
    @Test fun `a table shows every option with its accent`() {
        val lines = runCli(arrayOf("--verb-table", "श्रु", "LAT"))
        assertTrue("शृ॒णोति॑ | शृ॒णु॒तः | शृ॒ण्वन्ति॑" in lines, lines.joinToString("\n"))
        assertTrue("शृ॒णोमि॑ | शृ॒णु॒वः, शृ॒ण्वः | शृ॒णु॒मः, शृ॒ण्मः" in lines)
        assertEquals(lines, runCli(arrayOf("--verb-table", "01.1092", "लट्")))
    }

    @Test fun `the json names the sutras that shaped each form`() {
        val json = runCli(arrayOf("--verb-table", "02.0026", "LAT", "--json")).single()
        assertTrue("\"7.1.6\":\"शीङो रुट्\"" in json); assertTrue("\"f\":\"शेरते\"" in json)
    }

    @Test fun `an unknown root or lakara is refused`() {
        assertFailsWith<IllegalStateException> { runCli(arrayOf("--verb-table", "नास्ति", "LAT")) }
        assertFailsWith<IllegalStateException> { runCli(arrayOf("--verb-table", "भू", "XYZ")) }
    }
}
