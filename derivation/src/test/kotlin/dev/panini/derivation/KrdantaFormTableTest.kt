package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals

/** Kṛdanta stems of single roots, each named in the Kāśikā or found in the published kṛdanta tables: root | kṛt | upasarga | णिच् | forms. */
class KrdantaFormTableTest {
    private val rows = """
        02.0039|TUMUN|||वक्तुम्
        01.1130|GHAN|प्र||प्रलम्भ
        01.1130|KHAL|सु||सुलभ
        01.1130|KHAL|दुर्||दुर्लभ
        08.0010|KHAL|दुस्||दुष्कर
        01.1137|KTA|निस्||निर्गत
        01.1130|GHAN|सु||सुलाभ
        01.1130|GHAN|||लाभ
        01.1130|NYAT|आङ्||आलम्भ्य
        01.1130|YAT|उप||उपलभ्य
        02.0007|TUMUN|||ख्यातुम्,क्शातुम्
        01.0262|TUMUN|||वेतुम्,अजितुम्
        04.0040|NVUL|||शायक
        04.0043|GHAN|||दाय
        03.0025|NVUL|||जनक
        04.0099|NVUL|||तमक
        04.0099|GHAN|||तम
        01.0545|NVUL|||क्रमक
        04.0090|NVUL|||रन्धक
        01.1129|NVUL|||रम्भक
        01.1129|LYUT|||रम्भण
        01.1130|LYUT|||लम्भन
        02.0067|GHAN|||जागर
        02.0067|NVUL|||जागरक
        06.0121|GHAN|||स्फार
        02.0071|LYUT|||दीध्यन
        09.0027|KTVA|||जरित्वा,जरीत्वा
        06.0112|KTVA|||कृडित्वा
        01.1161|KTVA|प्र||प्रवाय
        09.0034|KTVA|प्र||प्रज्याय
        01.1165|KTVA|प्र||प्रशूय
        01.1160|KTVA|प्र||प्रोष्य
        02.0001|KTVA|प्र||प्रजग्ध्य
        01.1086|KTVA|प्र||प्रार्त्य
        01.0536|KTVA|प्र||प्राम्य
        02.0068|ANIYAR|||दरिद्रणीय
        09.0071|KTIN|||गृहीति
        06.0145|KTIN|||कीर्णि
        09.0016|KTIN|||लूनि
        06.0028|KTA|||तृपित
        01.1017|KTA|||बुन्न
        05.0028|LYUT|||तर्पण
        10.0312|KTVA||णिच्|वर्तयित्वा
        10.0277|LYUT||णिच्|भावन
        10.0277|ANIYAR||णिच्|भावनीय
        10.0408|LYUT||णिच्|कृपण
        10.0118|KTVA|प्र|णिच्|प्रज्ञपय्य
        10.0325|KTVA|प्र|णिच्|प्रचाय्य
        10.0234|KTVA|प्र|णिच्|प्रमान्य
    """.trimIndent().lines()

    @Test
    fun `each root gives the forms of the tables`() {
        val engine = KrdantaEngine()
        val wrong = rows.mapNotNull { row ->
            val (root, krt, upasarga, nic, expected) = row.split('|')
            val got = engine.deriveAll(KrdantaDerivationRequest(root, Samjna.valueOf(krt), upasarga = upasarga.ifEmpty { null },
                sanadiPratyayas = listOf(nic).filter(String::isNotEmpty))).map { it.final.surface }.toSet()
            if (got == expected.split(',').toSet()) null else "$row: $got"
        }
        assertEquals(emptyList(), wrong)
    }
}
