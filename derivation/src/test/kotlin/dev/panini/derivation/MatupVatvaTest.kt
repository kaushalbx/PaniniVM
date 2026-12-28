package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*
import dev.panini.derivation.DerivationalEnvironment as E

/** मतुप् → वत्: 8.2.9 with यवादि, and 8.2.10–8.2.16, each special sense only when the speaker states it. */
class MatupVatvaTest {
    private fun matup(stem: String, vararg env: E) = TaddhitaEngine().derive(stem, Samjna.MATUP, env.toSet()).final.surface

    @Test fun `after a, m and their upadha, not yavadi (8_2_9)`() {
        assertEquals("रूपवत्", matup("रूप"))
        assertEquals("लक्ष्मीवत्", matup("लक्ष्मी"))
        assertEquals("भास्वत्", matup("भास्"))
        assertEquals("यवमत्", matup("यव"))
        assertEquals("धीमत्", matup("धी"))
    }

    @Test fun `after jhay (8_2_10)`() {
        assertEquals("विद्युत्वत्", matup("विद्युत्"))
        assertEquals("मरुत्वत्", matup("मरुत्"))
        assertEquals("गरुत्मत्", matup("गरुत्"))
    }

    @Test fun `in names and stated forms (8_2_11 to 8_2_14)`() {
        assertEquals("मुनीवत्", matup("मुनि", E.SAMJNA)) // long by 6.3.120: मुनीवती (Kāśikā)
        assertEquals("मुनिमत्", matup("मुनि"))
        assertEquals("अष्ठीवत्", matup("अस्थि", E.SAMJNA))
        assertEquals("चक्रीवत्", matup("चक्र", E.SAMJNA))
        assertEquals("चर्मण्वत्", matup("चर्मन्", E.SAMJNA))
        assertEquals("उदन्वत्", matup("उदक", E.UDADHI))
        assertEquals("राजन्वत्", matup("राजन्", E.SAURAJYA))
    }

    @Test fun `in the Veda (8_2_15, 8_2_16)`() {
        assertEquals("हरिवत्", matup("हरि", E.CHANDAS))
        assertEquals("हरिमत्", matup("हरि"))
        // गिर् is गॄ (शब्दे) + क्विप्, a pada before मतुप्: 8.2.76 lengthens its इ. A bare गिर् is not assumed to be a dhātu.
        assertEquals("गीर्वत्", TaddhitaEngine().derive("गिर्", Samjna.MATUP, setOf(E.CHANDAS),
            sourceDhatuId = "09.0033", sourceSuffixes = setOf(dev.panini.core.KrtAffix.KVIP.upadesha)).final.surface)
        // Kāśikā: अस्थन्वन्तं यदनस्था बिभर्ति; नुट् is asiddha, so it is not itself made व्.
        val asthan = TaddhitaEngine().derive("अस्थन्", Samjna.MATUP, setOf(E.CHANDAS))
        assertEquals("अस्थन्वत्", asthan.final.surface)
        assertTrue(asthan.applications.any { it.sutra == "8.2.16" } && asthan.applications.any { it.sutra == "8.2.7" })
        // अक्षण्वन्तः: the ष of अक्ष reaches the नुट्'s न, which begins the affix and so is not pada-final.
        val akshan = TaddhitaEngine().derive("अक्षन्", Samjna.MATUP, setOf(E.CHANDAS))
        assertEquals("अक्षण्वत्", akshan.final.surface, akshan.applications.map { it.sutra }.toString())
        assertEquals("शीर्षण्वत्", matup("शीर्षन्", E.CHANDAS))
    }
}
