package dev.panini.sutra

import dev.panini.ashtadhyayi.adhyaya2.pada4.Adhyaya2Pada4
import kotlin.test.Test
import kotlin.test.assertEquals

class SamasaPada4CanonicalIdentityTest {
    @Test
    fun `implemented samasa sutras in 2 4 retain canonical identities`() {
        val expected = linkedMapOf(
            "2.4.2" to "द्वन्द्वश्च प्राणितूर्यसेनाङ्गानाम्",
            "2.4.6" to "जातिरप्राणिनाम्",
            "2.4.17" to "स नपुंसकम्",
            "2.4.29" to "रात्राह्नाहाः पुंसि",
            "2.4.9" to "येषां च विरोधः शाश्वतिकः", "2.4.30" to "अपथं नपुंसकम्",
        )
        val actual = Adhyaya2Pada4.sutras.filter { it.number in expected }.associate { it.number to it.text }
        // One object for one sūtra; what each does is tested by the form benchmark.
        assertEquals(Adhyaya2Pada4.sutras.size, Adhyaya2Pada4.sutras.distinctBy { it.number }.size)

        assertEquals(expected, actual)
    }
}
