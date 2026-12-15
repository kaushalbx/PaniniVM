package dev.panini.derivation

import dev.panini.dhatupatha.DhatuPatha
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UpasargaShatvaTest {
    private val engine = SandhiEngine()
    private fun root(id: String) = requireNotNull(DhatuPatha.find(id))

    @Test fun `8_3_65 the s of listed roots after an in-final upasarga`() {
        assertEquals("निषिञ्चति", engine.joinPrefix("नि", "सिञ्चति", root("06.0170")))
        // 8.4.41 then retroflexes the following dental.
        assertEquals("अभिष्टौति", engine.joinPrefix("अभि", "स्तौति", root("02.0038")))
        // After अ there is no इण्.
        assertEquals("प्रसिञ्चति", engine.joinPrefix("प्र", "सिञ्चति", root("06.0170")))
        // स्था's present does not begin with स्.
        assertEquals("अधितिष्ठति", engine.joinPrefix("अधि", "तिष्ठति", root("01.1077")))
    }

    @Test fun `8_3_66 sad except after prati`() {
        assertEquals("निषीदति", engine.joinPrefix("नि", "सीदति", root("01.0990")))
        assertEquals("प्रतिसीदति", engine.joinPrefix("प्रति", "सीदति", root("01.0990")))
    }

    @Test fun `8_3_70 after pari ni vi`() {
        assertEquals("परिषेवते", engine.joinPrefix("परि", "सेवते", root("01.0574")))
        assertEquals("निषेवते", engine.joinPrefix("नि", "सेवते", root("01.0574")))
        // अभि is not परि/नि/वि.
        assertEquals("अभिसेवते", engine.joinPrefix("अभि", "सेवते", root("01.0574")))
    }

    @Test fun `8_3_63 the s across the at augment`() {
        // With speech continuing the pada-final त् is द् (8.2.39); only the stem is asserted.
        assertTrue(engine.joinPrefix("नि", "असिञ्चत्", root("06.0170")).startsWith("न्यषिञ्च"))
        assertTrue(engine.joinPrefix("अभि", "असुनोत्", root("05.0001")).startsWith("अभ्यषुणो"))
        assertTrue(engine.joinPrefix("नि", "असीदत्", root("01.0990")).startsWith("न्यषीद"))
        assertTrue(engine.joinPrefix("प्रति", "असीदत्", root("01.0990")).startsWith("प्रत्यसीद"))
        assertEquals("पर्यषेवत", engine.joinPrefix("परि", "असेवत", root("01.0574")))
    }

    @Test fun `8_3_71 sivadi across at take the first option by default`() {
        assertEquals("व्यषहत", engine.joinPrefix("वि", "असहत", root("01.0988")))
        // अभि is not परि/नि/वि: neither 8.3.70 nor 8.3.71.
        assertEquals("अभ्यसहत", engine.joinPrefix("अभि", "असहत", root("01.0988")))
    }

    @Test fun `8_3_77 skabh after vi`() {
        // 8.3.77 gives ष्; the श्ना's न stays by 8.4.39 (क्षुभ्नादि is an ākṛtigaṇa; the Kāśikā cites विष्कभ्नाति).
        assertEquals("विष्कभ्नाति", engine.joinPrefix("वि", "स्कभ्नाति", root("09.0009")))
    }
}
