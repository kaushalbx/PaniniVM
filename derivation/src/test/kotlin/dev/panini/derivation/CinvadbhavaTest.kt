package dev.panini.derivation

import dev.panini.core.Lakara
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * 6.4.62 स्यसिच्सीयुट्तासिषु भावकर्मणोरुपदेशेऽज्झनग्रहदृशां वा चिण्वदिट् च: in the passive a vowel-final root optionally
 * takes the चिण् treatment with इट्; the ordinary form comes first. And 3.4.116 लिङाशिषि: the passive benedictive
 * is ārdhadhātuka, without यक्.
 */
class CinvadbhavaTest {
    private val engine = TingantaEngine()

    private fun passive(root: String, lakara: Lakara, vacana: Vacana = Vacana.EKAVACANA, ashis: Boolean = false) =
        engine.deriveAll(TingantaDerivationRequest(root, vacana, Purusha.PRATHAMA, lakara, prayoga = Prayoga.KARMANI, ashis = ashis))
            .map { it.final.surface }

    @Test fun `before स्य`() {
        assertEquals(listOf("दास्यते", "दायिष्यते"), passive("दा", Lakara.LRT))
        assertEquals(listOf("चेष्यते", "चायिष्यते"), passive("चि", Lakara.LRT))
        assertEquals(listOf("करिष्यते", "कारिष्यते"), passive("कृ", Lakara.LRT))
    }

    @Test fun `before तास्`() {
        assertEquals(listOf("कर्ता", "कारिता"), passive("कृ", Lakara.LUT))
        assertEquals(listOf("नेता", "नायिता"), passive("नी", Lakara.LUT))
    }

    @Test fun `before सिच्`() {
        assertEquals(listOf("अकृषाताम्", "अकारिषाताम्"), passive("कृ", Lakara.LUNG, Vacana.DVIVACANA))
        assertEquals(listOf("अदिषाताम्", "अदायिषाताम्"), passive("दा", Lakara.LUNG, Vacana.DVIVACANA))
    }

    @Test fun `हन्, ग्रह् and दृश्`() {
        assertEquals(listOf("हनिष्यते", "घानिष्यते"), passive("हन्", Lakara.LRT))
        assertEquals(listOf("ग्रहीष्यते", "ग्राहिष्यते"), passive("ग्रह्", Lakara.LRT))
        assertEquals(listOf("द्रक्ष्यते", "दर्शिष्यते"), passive("दृश्", Lakara.LRT))
        assertEquals(listOf("हन्ता", "घानिता"), passive("हन्", Lakara.LUT))
    }

    @Test fun `भू takes no वुक् before the इट् of सिच्`() =
        assertEquals(listOf("अभविषाताम्", "अभाविषाताम्"), passive("भू", Lakara.LUNG, Vacana.DVIVACANA))

    @Test fun `a consonant-final root has no option`() = assertEquals(listOf("पक्ष्यते"), passive("पच्", Lakara.LRT))

    @Test fun `the passive benedictive`() {
        assertEquals(listOf("दासीष्ट", "दायिषीष्ट"), passive("दा", Lakara.LING, ashis = true))
        assertEquals(listOf("कृषीष्ट", "कारिषीष्ट"), passive("कृ", Lakara.LING, ashis = true))
        assertEquals(listOf("पक्षीष्ट"), passive("पच्", Lakara.LING, ashis = true))
    }
}
