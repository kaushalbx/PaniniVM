package dev.panini.derivation

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya2.pada2.DvandveGhiSutra
import dev.panini.core.*
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraRole
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** One compound of the Kāśikā for each of these sūtras: the word comes out, and the sūtra is the one that acts. The headings are asked for their range. */
class SamasaRuleRowsTest {
    // sūtra|members with what is said of each|type and relation|gender|the word ("=": the stem)
    private val rows = """
        2.1.8|यावत् अमत्र:NAPUMSAKA|AVYAYIBHAVA LIMITATION||यावदमत्रम्
        2.1.9|शाक प्रति|AVYAYIBHAVA SMALL_QUANTITY||शाकप्रति
        2.1.10|अक्ष:TRTIYA परि|AVYAYIBHAVA||अक्षपरि
        2.1.17|तिष्ठत् गो|AVYAYIBHAVA||तिष्ठद्गु
        2.1.20|सप्तन् गङ्गा:STRI|AVYAYIBHAVA RIVERS||सप्तगङ्गम्
        2.1.33|काक:TRTIYA पेया:STRI:YAT|TATPURUSA OVERSTATEMENT||काकपेया
        2.1.42|तीर्थ:SAPTAMI ध्वाङ्क्ष|TATPURUSA CENSURE||तीर्थध्वाङ्क्षः
        2.1.44|अरण्य:SAPTAMI:NAPUMSAKA तिलक|TATPURUSA PROPER_NAME||अरण्येतिलकः
        2.1.45|पूर्वाह्ण:SAPTAMI कृत:NAPUMSAKA:KTA|TATPURUSA||पूर्वाह्णकृतम्
        2.1.46|तत्र भुक्त:NAPUMSAKA:KTA|TATPURUSA||तत्रभुक्तम्
        2.1.48|पात्र:SAPTAMI:NAPUMSAKA समित|TATPURUSA CENSURE||पात्रेसमितः
        2.1.50|पूर्व इषुकामशमी:STRI|TATPURUSA PROPER_NAME||पूर्वेषुकामशमी
        2.1.58|पूर्व पुरुष|KARMADHARAYA||पूर्वपुरुषः
        2.1.62|गो वृन्दारक|KARMADHARAYA PRAISE||गोवृन्दारकः
        2.1.64|किम् राजन्|TATPURUSA CENSURE||किंराजा/किम्राजा
        2.1.65|इभ:JATI पोटा:STRI|KARMADHARAYA||इभपोटा
        2.1.68|भोज्य:NYAT उष्ण:NAPUMSAKA|KARMADHARAYA||भोज्योष्णम्
        2.1.69|कृष्ण सारङ्ग|KARMADHARAYA||कृष्णसारङ्गः
        2.2.3|द्वितीय भिक्षा:SASTHI:STRI|TATPURUSA||द्वितीयभिक्षा
        2.2.5|मास जात:SASTHI|TATPURUSA MEASURE_DIMENSION||मासजातः
        2.2.7|ईषत् कडार:QUALITY|TATPURUSA||ईषत्कडारः
        2.2.22|उच्चैस् कृत्य:LYAP|UPAPADA_TATPURUSA||=उच्चैःकृत्य/=उच्चैᳵकृत्य
        6.1.13|कारीषगन्ध्या:STRI:SASTHI:SHYANG पुत्र|TATPURUSA||कारीषगन्धीपुत्रः
        6.1.13|कौमुदगन्ध्या:STRI:SASTHI:SHYANG पति|TATPURUSA||कौमुदगन्धीपतिः
        6.1.14|कारीषगन्ध्या:STRI:SHYANG बन्धु|BAHUVRIHI||कारीषगन्धीबन्धुः
        6.1.13|कौमुदगन्ध्या:STRI:SASTHI:SHYANG पुत्र|TATPURUSA||कौमुदगन्धीपुत्रः
        2.2.26|दक्षिणा:STRI:दक्षिण पूर्वा:STRI|BAHUVRIHI BETWEEN_QUARTERS|STRI|दक्षिणपूर्वा
    """.trimIndent().lines()

    @Test
    fun `each compound is made by its sutra`() {
        val wrong = rows.mapNotNull { row ->
            val (number, members, type, linga, forms) = row.split("|")
            val padas = members.split(" ").map { member ->
                val words = member.split(":").drop(1)
                val gender = Linga.entries.firstOrNull { it.name in words }
                SamasaPada(member.substringBefore(":"), Vibhakti.entries.firstOrNull { it.name in words } ?: Vibhakti.PRATHAMA, linga = gender,
                    stemFormation = if (gender == Linga.STRI && member.substringBefore(":").endsWith("ा")) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED,
                    krtAffix = KrtAffix.entries.firstOrNull { it.name in words },
                    morphologicalFeatures = SamasaMorphologicalFeature.entries.filter { it.name in words }.toSet(), masculineCounterpart = words.firstOrNull { it.first() !in 'A'..'Z' })
            }
            val result = SamasaEngine().derive(padas, SamasaType.valueOf(type.substringBefore(" ")), Linga.entries.firstOrNull { it.name == linga },
                semanticRelations = type.split(" ").drop(1).map(SamasaSemanticRelation::valueOf).toSet())
            val said = setOf(result.final.surface, "=" + result.samasaResolution!!.compoundStem)
            val acted = result.applications.map { it.sutra }
            if (forms.split("/").any { it in said } && number in acted) null else "$row -> $said $acted"
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test
    fun `each heading reaches to the end of its section`() {
        val ends = mapOf("2.1.3" to 220038, "2.1.4" to 220022, "2.1.5" to 210021, "2.1.11" to 220029, "2.1.22" to 220022, "2.1.23" to 210023, "2.2.23" to 220028, "5.4.68" to 540160)
        for ((number, end) in ends) {
            val rule = Ashtadhyayi.cataloguedSutras.single { (it as Sutra<*, *>).number == number } as Sutra<*, *>
            assertEquals(SutraRole.Adhikara(endKrama = end), rule.role, number)
            assertTrue(rule.kramaValue <= end, number)
        }
    }

    /** 2.2.32 orders the members before the compound is made, so it is asked by itself. */
    @Test
    fun `2_2_32 puts the word in short u first`() {
        fun context(vararg words: String) = SamasaRuleContext(words.map { SamasaPada(it, Vibhakti.PRATHAMA) }, SamasaType.DVANDVA)
        assertEquals(listOf("पटु", "गुप्त"), DvandveGhiSutra.ordered(context("गुप्त", "पटु"))?.map { it.upadesha })
        for (words in listOf(listOf("गुप्त", "पटु"), listOf("पटु", "गुप्त")))
            assertEquals("पटुगुप्तौ", SamasaEngine().derive(words.map { SamasaPada(it, Vibhakti.PRATHAMA) }, SamasaType.DVANDVA).final.surface)
    }

    /** 7.4.14, 7.4.15 with 5.4.153, 5.4.154. */
    @Test
    fun `the vowel before kap`() {
        fun forms(last: SamasaPada, vararg relations: SamasaSemanticRelation) = SamasaEngine().derive(listOf(SamasaPada("बहु"), last), SamasaType.BAHUVRIHI, Linga.PUMS, semanticRelations = relations.toSet())
            .let { listOf(it.final.surface) + it.samasaResolution!!.alternatives.map { other -> other.surface } }.toSet()
        assertEquals(setOf("बहुकुमारीकः"), forms(SamasaPada("कुमारी", linga = Linga.STRI)))
        assertEquals(setOf("बहुखट्वाकः", "बहुखट्वकः", "बहुखट्वः"), forms(SamasaPada("खट्वा", linga = Linga.STRI, stemFormation = NominalStemFormation.AP), SamasaSemanticRelation.RESIDUAL_KAP_OPTION))
    }

    /** PuranagunaSutra: छात्राणां पञ्चमः is not compounded. */
    @Test
    fun `2_2_11 refuses a genitive with an ordinal`() {
        val refusal = kotlin.runCatching { SamasaEngine().derive(listOf(SamasaPada("छात्र", Vibhakti.SASTHI), SamasaPada("पञ्चम", Vibhakti.PRATHAMA, morphologicalFeatures = setOf(SamasaMorphologicalFeature.ORDINAL))), SamasaType.TATPURUSA) }.exceptionOrNull()
        assertTrue(refusal?.message.orEmpty().startsWith("2.2.11 "), refusal.toString())
    }
}
