package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

/** 6.4.24 अनिदितां हल उपधायाः क्ङिति before kit kṛt affixes. */
class AniditLopaTest {
    private val engine = KrdantaEngine()
    private fun form(d: String, s: Samjna) = engine.derive(KrdantaDerivationRequest(dhatu = d, samjna = s)).final.surface

    @Test fun `the nasal drops before kit kta and ktva`() {
        assertEquals("बद्ध", form("बन्ध्", Samjna.KTA))
        assertEquals("बद्ध्वा", form("बन्ध्", Samjna.KTVA))
        assertEquals("स्रस्त", form("स्रंस्", Samjna.KTA))
        assertEquals("ध्वस्त", form("ध्वंस्", Samjna.KTA))
        assertEquals("रक्त", form("रञ्ज्", Samjna.KTA))
    }

    @Test fun `an odit root takes na for the nishtha ta (8_2_45)`() {
        assertEquals("भग्न", form("भञ्ज्", Samjna.KTA))
    }

    @Test fun `ktva with it is not kit so the nasal stays (1_2_18)`() {
        assertEquals("स्रंसित्वा", form("स्रंस्", Samjna.KTVA))
    }

    @Test fun `an idit root keeps its num`() {
        assertEquals("नन्दित", form("नन्द्", Samjna.KTA))
    }
}

class JantaKtvaTest {
    private val engine = KrdantaEngine()
    private fun forms(d: String) = engine.deriveAll(KrdantaDerivationRequest(dhatu = d, samjna = Samjna.KTVA))
        .map { it.final.surface }.toSet()

    @Test fun `a ja-final root keeps its nasal optionally before ktva (6_4_32)`() {
        assertEquals(setOf("रङ्क्त्वा", "रक्त्वा"), forms("रञ्ज्"))
        assertEquals(setOf("भङ्क्त्वा", "भक्त्वा"), forms("भञ्ज्"))
    }

    @Test fun `skand keeps its nasal before ktva (6_4_31)`() {
        assertTrue(forms("स्कन्द्").all { "न्" in it || "ं" in it }, forms("स्कन्द्").toString())
    }
}

/** 6.4.25 दंशसञ्जस्वञ्जां शपि: the upadhā nasal falls before शप्, which is not kit or ṅit. */
class DamshaShapiTest {
    @Test fun `damsh drops its nasal before shap`() {
        val form = TingantaEngine().derive(TingantaDerivationRequest("दंश्", dev.panini.core.Vacana.EKAVACANA,
            dev.panini.core.Purusha.PRATHAMA, dev.panini.core.Lakara.LAT, pada = dev.panini.core.PadaType.PARASMAIPADA)).final.surface
        assertEquals("दशति", form)
    }
}
