package dev.panini.derivation

import dev.panini.core.Lakara
import dev.panini.core.Prayoga
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** 3.1.67 सार्वधातुके यक् with 1.3.13 भावकर्मणोः, and the aṅga rules यक् brings. */
class PassiveTingantaTest {
    private val engine = TingantaEngine()

    private fun passive(dhatu: String, lakara: Lakara = Lakara.LAT, vacana: Vacana = Vacana.EKAVACANA, causative: Boolean = false) =
        engine.derive(TingantaDerivationRequest(dhatu, vacana, Purusha.PRATHAMA, lakara,
            sanadiPratyayas = if (causative) listOf("णिच्") else emptyList(), prayoga = Prayoga.KARMANI))

    @Test fun `the root takes yak and the changes yak causes`() {
        for ((dhatu, form) in mapOf("लभ्" to "लभ्यते", "डुकृञ्" to "क्रियते", "स्मृ" to "स्मर्यते", "श्रु" to "श्रूयते", "जि" to "जीयते",
            "दा" to "दीयते", "स्था" to "स्थीयते", "पा" to "पीयते", "ग्रह्" to "गृह्यते", "प्रच्छ्" to "पृच्छ्यते", "वच्" to "उच्यते",
            "यज्" to "इज्यते", "बन्ध्" to "बध्यते", "भू" to "भूयते", "गुण" to "गुण्यते")) {
            val result = passive(dhatu)
            assertEquals(form, result.final.surface, dhatu)
            assertTrue(result.applications.any { it.sutra == "3.1.67" }, dhatu)
        }
    }

    @Test fun `a causative drops ni before yak`() {
        for ((dhatu, form) in mapOf("युज्" to "योज्यते", "डुकृञ्" to "कार्यते", "स्था" to "स्थाप्यते", "भू" to "भाव्यते", "नी" to "नाय्यते",
            "वच्" to "वाच्यते", "ग्रह्" to "ग्राह्यते", "बन्ध्" to "बन्ध्यते")) assertEquals(form, passive(dhatu, causative = true).final.surface, dhatu)
    }

    @Test fun `the endings follow an a-stem whatever the root's gana`() {
        for ((dhatu, forms) in mapOf(
            "लभ्" to listOf("लभ्यते", "लभ्येते", "लभ्यन्ते", "लभ्यताम्", "लभ्येताम्", "लभ्यन्ताम्", "अलभ्यत", "अलभ्येताम्", "अलभ्यन्त"),
            "क्री" to listOf("क्रीयते", "क्रीयेते", "क्रीयन्ते", "क्रीयताम्", "क्रीयेताम्", "क्रीयन्ताम्", "अक्रीयत", "अक्रीयेताम्", "अक्रीयन्त"),
            "अद्" to listOf("अद्यते", "अद्येते", "अद्यन्ते", "अद्यताम्", "अद्येताम्", "अद्यन्ताम्", "आद्यत", "आद्येताम्", "आद्यन्त")))
            assertEquals(forms, listOf(Lakara.LAT, Lakara.LOT, Lakara.LANG).flatMap { lakara ->
                Vacana.entries.map { passive(dhatu, lakara, it).final.surface } }, dhatu)
    }

    @Test fun `vidhiling joins the ending after yak`() {
        for ((dhatu, form) in mapOf("लभ्" to "लभ्येत", "डुकृञ्" to "क्रियेत", "स्मृ" to "स्मर्येत", "श्रु" to "श्रूयेत", "जि" to "जीयेत",
            "दा" to "दीयेत", "स्था" to "स्थीयेत", "ग्रह्" to "गृह्येत", "भू" to "भूयेत", "अद्" to "अद्येत"))
            assertEquals(form, passive(dhatu, Lakara.LING).final.surface, dhatu)
        assertEquals("कार्येत", passive("डुकृञ्", Lakara.LING, causative = true).final.surface)
        assertEquals(listOf("क्रियेत", "क्रियेयाताम्", "क्रियेरन्"), Vacana.entries.map { passive("डुकृञ्", Lakara.LING, it).final.surface })
    }

    /** 3.4.116 लिङाशिषि: the benedictive is ārdhadhātuka, so the passive takes no यक्. */
    @Test fun `the passive benedictive takes no yak`() {
        assertEquals("कृषीष्ट", engine.derive(TingantaDerivationRequest("डुकृञ्", Vacana.EKAVACANA, Purusha.PRATHAMA, Lakara.LING,
            prayoga = Prayoga.KARMANI, ashis = true)).final.surface)
    }

    private fun three(dhatu: String, lakara: Lakara) = Vacana.entries.map { passive(dhatu, lakara, it).final.surface }

    @Test fun `the ardhadhatuka lakaras take no yak, only the atmanepada`() {
        for ((dhatu, forms) in mapOf(
            "लभ्" to listOf("लप्स्यते", "लप्स्येते", "लप्स्यन्ते"), "डुकृञ्" to listOf("करिष्यते", "करिष्येते", "करिष्यन्ते"),
            "हन्" to listOf("हनिष्यते", "हनिष्येते", "हनिष्यन्ते"), "दृश्" to listOf("द्रक्ष्यते", "द्रक्ष्येते", "द्रक्ष्यन्ते")))
            assertEquals(forms, three(dhatu, Lakara.LRT), dhatu)
        assertEquals(listOf("अकरिष्यत", "अकरिष्येताम्", "अकरिष्यन्त"), three("डुकृञ्", Lakara.LRNG))
        assertEquals(listOf("नेता", "नेतारौ", "नेतारः"), three("नी", Lakara.LUT))
        assertEquals(listOf("द्रष्टा", "द्रष्टारौ", "द्रष्टारः"), three("दृश्", Lakara.LUT))
        assertEquals(listOf("चक्रे", "चक्राते", "चक्रिरे"), three("डुकृञ्", Lakara.LIT))
        assertEquals("कारयिष्यते", passive("डुकृञ्", Lakara.LRT, causative = true).final.surface)
    }

    @Test fun `lung has cin before ta, and sic elsewhere`() {
        for ((dhatu, forms) in mapOf(
            "लभ्" to listOf("अलाभि", "अलप्साताम्", "अलप्सत"), "डुकृञ्" to listOf("अकारि", "अकृषाताम्", "अकृषत"),
            "भू" to listOf("अभावि", "अभविषाताम्", "अभविषत"),
            "स्था" to listOf("अस्थायि", "अस्थिषाताम्", "अस्थिषत"), "डुदाञ्" to listOf("अदायि", "अदिषाताम्", "अदिषत"),
            "ग्रह्" to listOf("अग्राहि", "अग्रहीषाताम्", "अग्रहीषत"), "दृश्" to listOf("अदर्शि", "अदृक्षाताम्", "अदृक्षत")))
            assertEquals(forms, three(dhatu, Lakara.LUNG), dhatu)
        for ((dhatu, form) in mapOf("जि" to "अजायि", "वच्" to "अवाचि", "पठ्" to "अपाठि", "लिख्" to "अलेखि", "युज्" to "अयोजि"))
            assertEquals(form, passive(dhatu, Lakara.LUNG).final.surface, dhatu)
        val applied = passive("डुकृञ्", Lakara.LUNG).applications.map { it.sutra }
        assertTrue(applied.containsAll(listOf("3.1.66", "6.4.104")), "$applied")
        assertEquals("अकारि", passive("डुकृञ्", Lakara.LUNG, causative = true).final.surface)
    }

    @Test fun `the passive aorist of a causative and of han is derived`() {
        assertEquals("अकारयिषाताम्", passive("डुकृञ्", Lakara.LUNG, Vacana.DVIVACANA, causative = true).final.surface)
        assertEquals("अवधि", passive("हन्", Lakara.LUNG).final.surface)
    }

    @Test fun `the same rules correct the active`() {
        fun active(dhatu: String, lakara: Lakara, vacana: Vacana = Vacana.EKAVACANA, pada: dev.panini.core.PadaType? = null) =
            engine.derive(TingantaDerivationRequest(dhatu, vacana, Purusha.PRATHAMA, lakara, pada = pada)).final.surface
        assertEquals("करिष्यति", active("डुकृञ्", Lakara.LRT))
        assertEquals("करिष्येते", active("डुकृञ्", Lakara.LRT, Vacana.DVIVACANA, dev.panini.core.PadaType.ATMANEPADA))
        assertEquals("हनिष्यति", active("हन्", Lakara.LRT))
        assertEquals("द्रक्ष्यति", active("दृश्", Lakara.LRT))
        assertEquals("द्रष्टा", active("दृश्", Lakara.LUT))
        assertEquals("अद्राक्षीत्", active("दृश्", Lakara.LUNG))
        assertEquals("मुद्रयिष्येते", active("मुद्र्", Lakara.LRT, Vacana.DVIVACANA, dev.panini.core.PadaType.ATMANEPADA))
    }
}
