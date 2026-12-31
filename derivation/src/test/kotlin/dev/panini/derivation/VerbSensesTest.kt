package dev.panini.derivation

import dev.panini.core.*
import kotlin.test.Test
import kotlin.test.assertEquals

/** Verbs as the Kāśikā gives them, with what the speaker states. `=` a noun made a verb in that sense, `^` an upasarga joined outside the form. */
class VerbSensesTest {
    /** sūtra|root, id or noun|gaṇa|ending|lakāra|sanādi|stated|all the forms */
    private val table = """
        3.1.10|पुत्र||TIP|LAT||=ACARA UPAMANA_KARMAN|पुत्रीयति
        3.1.10|प्रासाद||TIP|LAT||=ACARA UPAMANA_ADHIKARANA|प्रासादीयति
        3.1.11|श्येन||TA|LAT||=ACARA|श्येनायते
        3.1.14|कष्ट||TA|LAT||=KRAMANA|कष्टायते
        3.1.15|रोमन्थ||TA|LAT||=VARTI_CARANA|रोमन्थायते
        3.1.15|तपस्||TIP|LAT||=VARTI_CARANA|तपस्यति
        3.1.16|बाष्प||TA|LAT||=UDVAMANA|बाष्पायते
        3.1.16|ऊष्मन्||TA|LAT||=UDVAMANA|ऊष्मायते
        3.1.17|शब्द||TA|LAT||=NAMA_KARANA|शब्दायते
        3.1.17|कलह||TA|LANG||=NAMA_KARANA|अकलहायत
        3.1.19|नमस्||TIP|LAT||=NAMA_KARANA|नमस्यति
        3.1.19|वरिवस्||TIP|LAT||=NAMA_KARANA|वरिवस्यति
        3.1.19|चित्र||TA|LAT||=NAMA_KARANA|चित्रीयते
        3.1.20|पुच्छ||TA|LAT||=NAMA_KARANA|पुच्छयते
        3.1.20|चीवर||TA|LAT||=NAMA_KARANA|चीवरयते
        3.1.21|मुण्ड||TIP|LAT||=NAMA_KARANA|मुण्डयति
        3.1.21|मिश्र||TIP|LAT||=NAMA_KARANA|मिश्रयति
        3.1.21|कल||TIP|LAT||=NAMA_KARANA|कलयति
        3.1.21|व्रत||TIP|LAT||=NAMA_KARANA|व्रतयति
        3.1.23|क्रम्||TA|LAT|यङ्|KAUTILYA|चङ्क्रम्यते चंक्रम्यते
        3.1.23|द्रम्||TA|LAT|यङ्|KAUTILYA|दन्द्रम्यते दंद्रम्यते
        3.1.24|06.0167||TA|LAT|यङ्|BHAVA_GARHA|लोलुप्यते
        3.1.24|01.0640||TA|LAT|यङ्|BHAVA_GARHA|चञ्चूर्यते
        3.1.24|जप्||TA|LAT|यङ्|BHAVA_GARHA|जञ्जप्यते
        3.1.28|01.0461||TIP|LUT|||गोपिता गोप्ता गोपायिता
        3.1.42|01.0953||SIP|LUNG|णिच्|CHANDAS|रमयामकः अरीरमः रीरमः
        3.1.42|02.0059||JHI|LUNG||CHANDAS|विदामक्रन् अवेदिषुः वेदिषुः
        3.1.42|09.0014||TIP|LING|णिच्|CHANDAS ASHIS|पावयाङ्क्रियात् पाव्यात्
        3.1.46|04.0083||TIP|LUNG||ALINGANA|अश्लिक्षत्
        3.1.55|04.0083||TIP|LUNG|||अश्लिषत्
        3.1.57|दृश्||TIP|LUNG|||अदर्शत् अद्राक्षीत्
        3.1.44|10.0430||TIP|LUNG||CHANDAS|औनयीत् ऊनयीत्
        3.1.44|10.0365||TIP|LUNG||CHANDAS|आर्दयीत् आर्दीत् अर्दयीत् अर्दीत्
        3.1.59|08.0010||TIP|LUNG||CHANDAS|अकरत् अकार्षीत् करत् कार्षीत्
        3.1.59|01.0995||TIP|LUNG||CHANDAS|अरुहत् अरुक्षत् रुहत् रुक्षत्
        3.1.62|08.0010||TA|LUNG||KARMAKARTR|अकारि अकृत अकारिष्ट
        3.1.62|09.0016||TA|LUNG||KARMAKARTR|अलावि अलविष्ट अलाविष्ट
        3.1.66|07.0002||TA|LUNG||KARMAKARTR|अभेदि
        3.1.63|02.0004||TA|LUNG||KARMAKARTR|अदोहि अदुग्ध अधुक्षत
        3.1.64|07.0001||TA|LUNG||KARMAKARTR|अरुद्ध
        3.1.65|01.1140||TA|LUNG||TAPAH_KARMAN|अतप्त
        3.1.65|01.1140||TA|LUNG||KARMANI ANUTAPA|अतप्त
        3.1.66|01.1140||TA|LUNG||KARMANI|अतापि
        3.1.72|04.0107||TIP|LAT||^सम्|यस्यति यसति
        3.1.69|04.0107||TIP|LAT||^प्र|यस्यति
        3.1.84|09.0071||SIP|LOT||CHANDAS|गृभाय गृहाण गृभाण
        3.1.84|बन्ध्|KRYADI|SIP|LOT||CHANDAS|बधाय बधान
        3.1.86|05.0017||MIP|LING||CHANDAS ASHIS|शकेयम् शक्यासम्
        3.1.86|01.1137||MAS|LING||CHANDAS ASHIS|गमेम गम्यास्म
        3.1.86|02.0058||MAS|LING||CHANDAS ASHIS|वोचेम उच्यास्म
        3.1.87|07.0002||TA|LAT||KARMAKARTR|भिद्यते
        3.1.88|01.1140||TA|LAT||TAPAH_KARMAN|तप्यते
        3.1.89|02.0004||TA|LAT||KARMAKARTR|दुग्धे
        3.1.89|02.0033||TA|LAT||KARMAKARTR|स्नुते
        3.1.89|01.1136||TA|LAT||KARMAKARTR|नमते
        3.1.89|01.1136||TA|LUNG||KARMAKARTR|अनंस्त
        3.1.89|08.0010||TA|LAT|णिच्|KARMAKARTR|कारयते
        3.1.90|09.0054||TIP|LAT||KARMAKARTR|कुष्यति
        3.1.90|01.1154||TIP|LAT||KARMAKARTR|रज्यति
        3.1.87|01.1154||TA|LAT||KARMAKARTR|रज्यते
        3.1.87|01.1154||TA|LRT||KARMAKARTR|रङ्क्ष्यते
    """.trimIndent().lines()

    internal fun results(row: String): List<DerivationResult> {
        val cells = row.split("|")
        val said = cells[6].split(" ").filter { it.isNotEmpty() }
        val ending = TingAffix.valueOf(cells[3])
        val flags = setOf("CHANDAS", "ASHIS", "KARMANI", "YANGLUK")
        return TingantaEngine().deriveAll(TingantaDerivationRequest(cells[1], ending.vacana, ending.purusha, Lakara.valueOf(cells[4]), pada = ending.pada.takeIf { "KARMANI" !in said },
            gana = cells[2].takeIf { it.isNotEmpty() }?.let(DhatuGana::valueOf), sanadiPratyayas = cells[5].split("+").filter { it.isNotEmpty() }, chandas = "CHANDAS" in said, ashis = "ASHIS" in said, yangLuk = "YANGLUK" in said,
            prayoga = if ("KARMANI" in said) Prayoga.KARMANI else Prayoga.KARTARI, upasargas = said.filter { it.startsWith("^") }.map { it.drop(1) },
            nama = said.firstOrNull { it.startsWith("=") }?.let { DerivationalMeaning.valueOf(it.drop(1)) },
            environments = said.filter { it !in flags && it.first() !in "=^" }.map(DerivationalEnvironment::valueOf).toSet()))
    }

    @Test
    fun `each verb comes out in all its forms and by its sutra`() {
        val wrong = table.mapNotNull { row ->
            val wanted = row.substringAfterLast("|").split(" ").toSet()
            val got = runCatching { results(row) }.getOrElse { return@mapNotNull "$row ! ${it.message}" }
            val forms = got.map { it.final.surface }.distinct()
            // The last sound before a pause has two spellings (8.4.56).
            val same = forms.map { if (it.endsWith("द्")) it.dropLast(2) + "त्" else it }.toSet() == wanted
            if (same && (row.startsWith("3.1.42") || got.any { result -> result.applications.any { it.sutra == row.substringBefore("|") } })) null
            else "$row -> $forms ${if (same) got.first().applications.map { it.sutra }.distinct() else ""}"
        }
        assertEquals("", wrong.joinToString("\n"))
    }
}
