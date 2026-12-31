package dev.panini.derivation

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya3.pada2.AkvesTacchilaSutra
import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals

/** 3.2–3.4: the speaker states the time and the circumstances; the sūtras pick the lakāra. The rows are the Kāśikā's cases:
 * 3.2.113 with यद् beside अभिज्ञा, 3.3.135 क्रियाप्रबन्ध and सामीप्य, 3.3.136 and 3.3.137 the nearer part of a span, 3.3.138 the farther. */
class LakaraSenseEngineTest {
    /** time | circumstances | words beside the verb | lakāras, KRTYA where kṛtya affixes stand too; root after @ */
    private val table = """
        BHUTA|||LUNG
        BHUTA_ANADYATANA|||LANG
        BHUTA_PAROKSHA|||LIT
        VARTAMANA|||LAT
        BHAVISHYAT|||LRT
        BHAVISHYAT_ANADYATANA|||LUT
        BHUTA_ANADYATANA|RATRI_SHESHA_JAGARANA|@वस्|LUNG
        BHUTA_ANADYATANA|RATRI_SHESHA_JAGARANA|@गम्|LANG
        BHUTA_PAROKSHA|LOKA_VIJNATA||LANG
        BHUTA|CHANDAS||LIT LUNG
        BHUTA_ANADYATANA||ABHIJNA|LRT
        BHUTA_ANADYATANA||ABHIJNA यद्|LANG
        BHUTA_ANADYATANA|SAKANKSHA|ABHIJNA यद्|LRT LANG
        BHUTA_PAROKSHA||ह|LANG LIT
        BHUTA_PAROKSHA|PRASHNA_ASANNA||LANG LIT
        BHUTA_PAROKSHA||स्म|LAT
        BHUTA_ANADYATANA||स्म|LAT
        BHUTA|PRSHTA_PRATIVACANA|ननु|LAT
        BHUTA|PRSHTA_PRATIVACANA|न|LAT LUNG
        BHUTA_ANADYATANA||पुरा|LUNG LAT LANG
        BHUTA_PAROKSHA||पुरा|LUNG LAT LIT
        BHUTA_PAROKSHA||पुरा स्म|LAT
        BHAVISHYAT||यावत्|LAT
        BHAVISHYAT||कदा|LAT LRT
        BHAVISHYAT_ANADYATANA||कदा|LAT LUT
        BHAVISHYAT|LIPSA|KIMVRTTA|LAT LRT
        BHAVISHYAT|LIPSYAMANA_SIDDHI||LAT LRT
        BHAVISHYAT|LODARTHA_LAKSHANA||LAT LRT
        BHAVISHYAT|LODARTHA_LAKSHANA URDHVA_MAUHURTIKA||LING LAT LRT
        BHUTA|VARTAMANA_SAMIPYA||LAT LUNG
        BHAVISHYAT|VARTAMANA_SAMIPYA||LAT LRT
        BHAVISHYAT|ASHAMSA||LUNG LAT LRT
        BHAVISHYAT|ASHAMSA|KSHIPRA|LRT
        BHAVISHYAT|ASHAMSA|KSHIPRA ASHAMSA_VACANA|LING
        BHUTA_ANADYATANA|KRIYA_PRABANDHA||LUNG
        BHAVISHYAT_ANADYATANA|KRIYA_PRABANDHA||LRT
        BHAVISHYAT_ANADYATANA|SAMIPYA||LRT
        BHAVISHYAT_ANADYATANA|MARYADA_AVARA||LRT
        BHAVISHYAT_ANADYATANA|MARYADA_AVARA KALA_VIBHAGA||LRT
        BHAVISHYAT_ANADYATANA|MARYADA_AVARA KALA_VIBHAGA AHORATRA||LUT
        BHAVISHYAT_ANADYATANA|MARYADA_PARA KALA_VIBHAGA||LUT LRT
        BHAVISHYAT|HETU_HETUMAT||LING LRT
        BHAVISHYAT|HETU_HETUMAT KRIYATIPATTI||LRNG
        BHUTA|HETU_HETUMAT KRIYATIPATTI||LRNG
        BHUTA|GARHA|अपि|LAT
        BHUTA|GARHA|जातु|LAT
        BHUTA|GARHA|कथम्|LING LAT LUNG
        BHUTA|GARHA KRIYATIPATTI|कथम्|LRNG LING LAT LUNG
        BHUTA|GARHA|KIMVRTTA|LING LRT
        BHAVISHYAT|ANAVAKLPTI||LING LRT
        BHAVISHYAT|ANAVAKLPTI|KIMVRTTA|LING LRT
        BHAVISHYAT|ANAVAKLPTI|किंकिल|LRT
        BHAVISHYAT|ANAVAKLPTI|ASTYARTHA|LRT
        BHAVISHYAT|ANAVAKLPTI|जातु|LING
        BHAVISHYAT|ANAVAKLPTI|यच्च|LING
        BHUTA|GARHA|यच्च|LING
        BHUTA|CITRIKARANA|यत्र|LING
        BHAVISHYAT|CITRIKARANA||LRT
        BHAVISHYAT||उत|LING
        BHAVISHYAT|KRIYATIPATTI|उत|LRNG
        BHUTA|KRIYATIPATTI|उत|LRNG
        BHAVISHYAT|KAMA_PRAVEDANA||LING
        VARTAMANA|KAMA_PRAVEDANA|कच्चित्|LAT
        BHAVISHYAT|SAMBHAVANA||LING
        BHAVISHYAT|SAMBHAVANA|अलम्|LRT
        BHAVISHYAT|SAMBHAVANA|SAMBHAVANA_VACANA|LING LRT
        BHAVISHYAT|SAMBHAVANA|SAMBHAVANA_VACANA यद्|LING
        BHAVISHYAT|KAMA_PRAVEDANA|ICCHARTHA|LING LOT
        BHAVISHYAT||ICCHARTHA_SAMANAKARTRKA|LING
        VARTAMANA||@इष्|LING LAT
        |VIDHI||LING LOT
        |ASHIS||LING LOT
        |PRAISHA||LOT KRTYA
        |PRAISHA URDHVA_MAUHURTIKA||LING LOT KRTYA
        |PRAISHA URDHVA_MAUHURTIKA|स्म|LOT
        |ADHISHTA||LING LOT
        |ADHISHTA|स्म|LOT
        ||KALA_SAMAYA यद्|LING
        |ARHA||LING KRTYA
        |AVASHYAKA||KRTYA
        |SHAKTI||LING KRTYA
        BHUTA||माङ्|LUNG
        BHUTA||माङ् स्म|LANG LUNG
        VARTAMANA|DHATU_SAMBANDHA SAMABHIHARA||LOT
        VARTAMANA|DHATU_SAMBANDHA SAMUCCAYA||LOT LAT
        VARTAMANA|DHATU_SAMBANDHA CHANDAS||LUNG LANG LIT LAT
        VARTAMANA|UPASAMVADA CHANDAS||LET
    """.trimIndent().lines()

    private fun ask(row: String): LakaraAsk {
        val (kala, arthas, words) = row.split("|")
        val said = words.split(" ").filter { it.isNotEmpty() }
        val named = LakaraUpapada.entries.associateBy { it.name }
        return LakaraAsk(kala.takeIf { it.isNotEmpty() }?.let(KriyaKala::valueOf), arthas.split(" ").filter { it.isNotEmpty() }.map(LakaraArtha::valueOf).toSet(),
            said.filter { it !in named && !it.startsWith("@") }.toSet(), said.mapNotNull(named::get).toSet(), said.firstOrNull { it.startsWith("@") }?.drop(1))
    }

    @Test
    fun `the circumstances give the lakaras`() {
        val wrong = table.mapNotNull { row ->
            val got = LakaraSenseEngine().choose(ask(row)).map { it.lakara?.name ?: "KRTYA" }
            row.takeIf { got.toSet() != it.substringAfterLast("|").split(" ").toSet() }?.let { "$it -> $got" }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    private fun form(dhatu: String, ask: LakaraAsk, purusha: Purusha = Purusha.PRATHAMA) =
        LakaraSenseEngine().deriveAll(ask, TingantaDerivationRequest(dhatu, Vacana.EKAVACANA, purusha, Lakara.LAT, pada = PadaType.PARASMAIPADA)).map { (choice, result) -> choice.sutra to result.final.surface }

    @Test
    fun `the verb is made in the lakara chosen`() {
        assertEquals(listOf("3.2.119" to "करोति"), form("08.0010", LakaraAsk(KriyaKala.BHUTA_ANADYATANA, words = setOf("स्म"))))
        assertEquals(listOf("vartika:3.2.110:vasater-lung" to "अवात्सम्"), form("01.1160", LakaraAsk(KriyaKala.BHUTA_ANADYATANA, setOf(LakaraArtha.RATRI_SHESHA_JAGARANA), dhatu = "वस्"), Purusha.UTTAMA))
        assertEquals(listOf("vartika:3.2.111:lokavijnate" to "अरुणत्"), form("07.0001", LakaraAsk(KriyaKala.BHUTA_PAROKSHA, setOf(LakaraArtha.LOKA_VIJNATA))))
        // लुनीहि लुनीहीत्येवायं लुनाति: the ending of the second person for a third person.
        assertEquals(listOf("3.4.2" to "लुनीहि"), form("लू", LakaraAsk(KriyaKala.VARTAMANA, setOf(LakaraArtha.DHATU_SAMBANDHA, LakaraArtha.SAMABHIHARA))))
        assertEquals(Anuprayoga.SAME_ROOT, LakaraSenseEngine().choose(LakaraAsk(KriyaKala.VARTAMANA, setOf(LakaraArtha.SAMABHIHARA))).single().anuprayoga)
    }

    @Test
    fun `the section of 3-2-134 asks for the habit of the doer`() {
        val wrong = Ashtadhyayi.registry.sutras.filterIsInstance<KrtAffixSutra>().filter { AkvesTacchilaSutra.governs(it) && DerivationalMeaning.TACCHILYA !in it.senses }
        assertEquals(emptyList(), wrong.map { it.sutra })
    }
}
