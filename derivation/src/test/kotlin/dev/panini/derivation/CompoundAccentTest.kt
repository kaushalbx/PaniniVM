package dev.panini.derivation

import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toVarnas
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * The accents of compounds (6.2) and of taddhita words, against the accented examples of the Kāśikā. Each row gives the forms, the default first, as their
 * accented vowel counted from 0 (with ~ for an independent svarita), the sūtra that decides, and the members.
 */
class CompoundAccentTest {
    private val accent = WordAccent()

    /** सूत्र | word | its udātta(s) | first member:udātta | second member | type | what the first member is | senses */
    private val compounds = """
        6.2.3|कृष्णसारङ्ग|1|कृष्ण:1|सारङ्ग|KARMADHARAYA||VARNA
        6.1.223|कृष्णैत|2|कृष्ण:1|एत|KARMADHARAYA||VARNA
        6.2.4|शम्बगाध|0|शम्ब:0|गाध|TATPURUSA||PRAMANA
        6.2.5|विद्यादायाद|1|विद्या:1|दायाद|TATPURUSA||DAYADYA
        6.2.6|गमनचिर|0|गमन:0|चिर|KARMADHARAYA||PRATIBANDHI
        6.1.223|मूत्रकृच्छ्र|3|मूत्र:0|कृच्छ्र|TATPURUSA||
        6.2.7|मूत्रपद|0|मूत्र:0|पद|TATPURUSA||APADESHA
        6.1.223|विष्णुपद|3|विष्णु:0|पद|TATPURUSA||
        6.2.11|पितृसदृश|1|पितृ:1|सदृश|TATPURUSA||SADRSHYA
        6.2.13|मद्रवाणिज|1|मद्र:1|वाणिज|TATPURUSA||GANTAVYA_PANYA
        6.2.15|वचनप्रिय|0|वचन:0|प्रिय|TATPURUSA||HITA
        6.2.16|ब्राह्मणसुख|2|ब्राह्मण:2|सुख|TATPURUSA||PRITI
        6.2.17|गोस्वामी|0|गो:0|स्वामिन्|TATPURUSA||SVA
        6.2.18|गृहपति|1|गृह:1|पति|TATPURUSA||AISHVARYA
        6.1.223|वृषलीपति|4|वृषली:2|पति|TATPURUSA||
        6.2.19|भूपति|2|भू:0|पति|TATPURUSA||AISHVARYA
        6.2.20|भुवनपति|0 4|भुवन:0|पति|TATPURUSA||AISHVARYA
        6.2.22|आढ्यपूर्व|1|आढ्य:1|पूर्व|KARMADHARAYA||BHUTAPURVA
        6.2.23|मद्रसविध|1|मद्र:1|सविध|TATPURUSA||SAMIPYA
        6.2.26|कुमारश्रमणा|2|कुमार:2|श्रमणा|KARMADHARAYA||
        6.2.29|पञ्चकपाल|0|पञ्चन्:0|कपाल|DVIGU||
        6.2.29|दशमास्य|0|दशन्:0|मास्य|DVIGU||KALA
        6.2.30|बहुकपाल|1 4|बहु:1|कपाल|DVIGU||
        6.2.35|एकादश|0|एक:0|दशन्|DVANDVA||
        6.2.38|महाव्रीहि|1|महत्:1|व्रीहि|KARMADHARAYA||
        6.1.223|महद्व्रीहि|3|महत्:1|व्रीहि|TATPURUSA||
        6.2.40|उष्ट्रसादि|0|उष्ट्र:0|सादि|TATPURUSA||
        6.2.41|गोसारथि|0|गो:0|सारथि|TATPURUSA||
        6.2.43|यूपदारु|0|यूप:0|दारु|TATPURUSA|CATURTHI|PRAKRTI_VIKARA
        6.1.223|कुबेरबलि|4|कुबेर:2|बलि|TATPURUSA|CATURTHI|
        6.2.44|देवतार्थ|1|देवता:1|अर्थ|TATPURUSA|CATURTHI|
        6.2.45|अश्वरक्षित|0|अश्व:0|रक्षित|TATPURUSA|CATURTHI|KTANTA
        6.2.46|पूगकृत|1|पूग:1|कृत|KARMADHARAYA||KTANTA
        6.1.223|कृताकृत|3|कृत:1|अकृत|KARMADHARAYA||KTANTA,NISHTHANTA_PURVA
        6.2.47|कष्टश्रित|1|कष्ट:1|श्रित|TATPURUSA|DVITIYA|KTANTA
        6.2.48|वज्रहत|1|वज्र:1|हत|TATPURUSA|TRTIYA|KTANTA,KARMANI
        6.2.57|कतरकठ|2 4|कतर:2|कठ|KARMADHARAYA||
        6.2.58|आर्यब्राह्मण|1~ 4|आर्य:1~|ब्राह्मण|KARMADHARAYA||
        6.2.59|राजब्राह्मण|0 4|राजन्:0|ब्राह्मण|KARMADHARAYA||
        6.2.62|ग्रामनापित|0 4|ग्राम:0|नापित|TATPURUSA||SHILPI
        6.1.223|ग्रामरथ्या|3|ग्राम:0|रथ्या|TATPURUSA||
        6.2.63|राजनापित|0 4|राजन्:0|नापित|TATPURUSA||SHILPI,PRASHAMSA
        6.2.66|गोबल्लव|0|गो:0|बल्लव|TATPURUSA||YUKTA
        6.2.67|अश्वाध्यक्ष|0 3|अश्व:0|अध्यक्ष|TATPURUSA||
        6.2.68|पापनापित|0 4|पाप:1|नापित|KARMADHARAYA||SHILPI
        6.2.70|गुडमैरेय|0|गुड:1|मैरेय|TATPURUSA||ANGA
        6.2.71|भिक्षाकंस|0|भिक्षा:1|कंस|TATPURUSA||BHAKTA_TADARTHA
        6.2.72|तृणसिंह|0|तृण:0|सिंह|TATPURUSA||UPAMANA
        6.2.78|यवपाल|0|यव:1|पाल|TATPURUSA||
        6.1.223|वत्सपाल|3|वत्स:1|पाल|TATPURUSA||
        6.2.79|पुष्पहारिन्|0|पुष्प:1|हारिन्|UPAPADA_TATPURUSA||NINI
        6.2.82|शमीज|0|शमी:1|ज|UPAPADA_TATPURUSA||
        6.2.83|आमलकीज|2|आमलकी:3|ज|UPAPADA_TATPURUSA||
        6.2.84|मल्लग्राम|0|मल्ल:1|ग्राम|TATPURUSA||
        6.1.223|दाक्षिग्राम|3|दाक्षि:0|ग्राम|TATPURUSA||NIVASANTAH
        6.2.89|सुह्मनगर|0|सुह्म:1|नगर|TATPURUSA||
        6.1.223|महानगर|4|महत्:1|नगर|KARMADHARAYA||
        6.2.93|सर्वश्वेत|1|सर्व:0|श्वेत|KARMADHARAYA||GUNA_KARTSNYA
        6.2.95|वृद्धकुमारी|1|वृद्ध:1|कुमारी|KARMADHARAYA||VAYAS
        6.1.223|परमकुमारी|5|परम:2|कुमारी|KARMADHARAYA||
        6.2.96|गुडोदक|1|गुड:1|उदक|TATPURUSA||MISHRA
        6.1.223|शीतोदक|3|शीत:1|उदक|KARMADHARAYA||
        6.2.98|गोपालसभ|2|गोपाल:0|सभा|TATPURUSA||NAPUMSAKA
        6.1.223|राजसभा|3|राजन्:0|सभा|TATPURUSA||
        6.2.99|ललाटपुर|2|ललाट:0|पुर|TATPURUSA||PRACAM_DESHA
        6.2.100|गौडपुर|1|गौड:0|पुर|TATPURUSA||
        6.2.101|फलकपुर|4|फलक:0|पुर|TATPURUSA||PRACAM_DESHA
        6.2.102|कुसूलबिल|2|कुसूल:0|बिल|TATPURUSA||
        6.1.223|सर्पबिल|3|सर्प:1|बिल|TATPURUSA||
        6.2.106|विश्वदेव|1|विश्व:0|देव|BAHUVRIHI||SAMJNA
        6.2.1|विश्वदेव|0|विश्व:0|देव|BAHUVRIHI||
        6.2.107|वृकोदर|1|वृक:0|उदर|BAHUVRIHI||SAMJNA
        6.2.108|घटोदर|1|घट:0|उदर|BAHUVRIHI||KSHEPA
        6.2.112|शुक्लकर्ण|2|शुक्ल:1|कर्ण|BAHUVRIHI||VARNA
        6.2.1|स्थूलकर्ण|1|स्थूल:1|कर्ण|BAHUVRIHI||
        6.2.113|गोकर्ण|1|गो:0|कर्ण|BAHUVRIHI||AUPAMYA
        6.2.114|नीलकण्ठ|2|नील:0|कण्ठ|BAHUVRIHI||SAMJNA
        6.2.115|ऋष्यशृङ्ग|2|ऋष्य:0|शृङ्ग|BAHUVRIHI||SAMJNA
        6.2.116|अमृत|1|अ:0|मृत|BAHUVRIHI||
        6.2.172|अशत्रु|2|अ:0|शत्रु|BAHUVRIHI||
        6.2.117|सुकर्मन्|1|सु:0|कर्मन्|BAHUVRIHI||
        6.2.172|सुलोमन्|2|सु:0|लोमन्|BAHUVRIHI||
        6.2.118|सुक्रतु|1|सु:0|क्रतु|BAHUVRIHI||
        6.2.121|उपकूल|2|उप:0|कूल|AVYAYIBHAVA||
        6.1.223|उपकुम्भ|3|उप:0|कुम्भ|AVYAYIBHAVA||
        6.2.122|द्विकंस|1|द्वि:0|कंस|DVIGU||
        6.2.123|ब्राह्मणशाल|3|ब्राह्मण:2|शाला|TATPURUSA||NAPUMSAKA
        6.1.223|ब्राह्मणशाला|4|ब्राह्मण:2|शाला|TATPURUSA||
        6.2.126|पुत्रचेल|2|पुत्र:1|चेल|TATPURUSA||GARHA
        6.2.127|वस्त्रचीर|2|वस्त्र:0|चीर|TATPURUSA||UPAMANA
        6.2.128|गुडपलल|2|गुड:1|पलल|TATPURUSA||MISHRA
        6.2.129|देवसूद|2|देव:1|सूद|TATPURUSA||SAMJNA
        6.2.130|ब्राह्मणराज्य|3|ब्राह्मण:2|राज्य|TATPURUSA||
        6.1.223|परमराज्य|4|परम:2|राज्य|KARMADHARAYA||
        6.2.132|दामकपुत्र|3|दामक:0|पुत्र|TATPURUSA||PUM_PURVA
        6.2.133|आचार्यपुत्र|4|आचार्य:2|पुत्र|TATPURUSA||PUM_PURVA,ACARYADI
        6.1.223|गार्गीपुत्र|3|गार्गी:0|पुत्र|TATPURUSA||
        6.2.136|दर्भकुण्ड|2|दर्भ:1|कुण्ड|TATPURUSA||VANA
        6.2.145|शशप्लुत|3|शश:0|प्लुत|TATPURUSA|UPAMANA|KTANTA
        6.2.152|वेदपुण्य|3|वेद:0|पुण्य|TATPURUSA|SAPTAMI|
        6.2.2|वेदपुण्य|1|वेद:1|पुण्य|TATPURUSA|TRTIYA|
        6.2.153|माषोन|2|माष:0|ऊन|TATPURUSA|TRTIYA|
        6.2.154|गुडमिश्र|3|गुड:1|मिश्र|TATPURUSA|TRTIYA|
        6.2.2|ब्राह्मणमिश्र|2|ब्राह्मण:2|मिश्र|TATPURUSA|TRTIYA|SANDHI_SAMAYA
        6.2.163|द्विस्तना|2|द्वि:0|स्तना|BAHUVRIHI||
        6.2.165|देवमित्र|3|देव:1|मित्र|BAHUVRIHI||SAMJNA
        6.2.106|विश्वामित्र|1|विश्व:0|मित्र|BAHUVRIHI||SAMJNA,RSHI
        6.2.167|गौरमुख|3|गौर:1|मुख|BAHUVRIHI||SVANGA
        6.2.1|दीर्घमुख|1|दीर्घ:1|मुख|BAHUVRIHI||
        6.2.168|गोमुख|0|गो:0|मुख|BAHUVRIHI||SVANGA
        6.2.175|बहुयव|3|बहु:1|यव|BAHUVRIHI||
        6.2.176|बहुगुण|1|बहु:1|गुण|BAHUVRIHI||AVAYAVA
        6.2.178|प्रवण|2|प्र:0|वन|TATPURUSA|AVYAYA|
        6.2.185|अभिमुख|3|अभि:1|मुख|BAHUVRIHI||
        6.2.186|अपमुख|3|अप:0|मुख|BAHUVRIHI||
        6.2.194|उपदेव|3|उप:0|देव|TATPURUSA|AVYAYA|
        6.2.2|उपगौर|0|उप:0|गौर|TATPURUSA|AVYAYA|
        6.2.197|द्विमूर्धन्|2 0|द्वि:0|मूर्धन्|BAHUVRIHI||
    """

    /** सूत्र | word | udātta(s) | stem:udātta | affix */
    private val taddhitas = """
        6.1.197|गार्ग्य|0|गर्ग:0|यञ्
        6.1.197|वासुदेवक|0|वासुदेव:0|वुन्
        6.1.164|कौञ्जायन|3|कुञ्ज:0|च्फञ्
        6.1.165|नाडायन|3|नड:0|फक्
        6.1.165|आक्षिक|2|अक्ष:1|ठक्
        3.1.3|औपगव|3|उपगु:0|अण्
        3.1.3|दाक्षीय|1|दाक्षि:0|छ
        6.1.193|देवता|1|देव:1|तल्
        3.1.3|देवत्व|2|देव:1|त्व
        6.1.213|दन्त्य|0|दन्त:0|यत्
        6.1.185|धैनुष्य|2~|धेनु:1|यत्
        3.1.4|गुरुतर|1|गुरु:1|तरप्
        6.1.176|अग्निमत्|2|अग्नि:1|मतुप्
        6.1.176|कर्तृमत्|2|कर्तृ:1|मतुप्
        3.1.4|वसुमत्|0|वसु:0|मतुप्
        6.1.176|रेवत्|1|रै:0|मतुप्
    """

    private fun rows(text: String) = text.trimIndent().lines().filter { it.isNotBlank() }.map { it.split("|") }
    private fun word(text: String): AccentedWord = text.split(":").let { (surface, at) ->
        val index = at.removeSuffix("~").toInt()
        AccentedWord(surface, List(surface.toVarnas().count { it is Svara }) { if (it != index) AccentType.ANUDATTA else if (at.endsWith("~")) AccentType.SVARITA else AccentType.UDATTA }) }
    private fun places(forms: List<AccentedForm>) = forms.joinToString(" ") { form ->
        form.word.accents.withIndex().filter { it.value != AccentType.ANUDATTA }.joinToString("+") { "${it.index}" + if (it.value == AccentType.SVARITA) "~" else "" } }

    @Test fun `compounds follow the Kashika`() {
        val wrong = rows(compounds).mapNotNull { c ->
            val forms = runCatching { accent.compound(c[1], word(c[3]), c[4], SamasaType.valueOf(c[5]), c[6].takeIf(String::isNotEmpty)?.let(PurvapadaKind::valueOf),
                c[7].split(",").filter(String::isNotEmpty).map(SamasaSense::valueOf).toSet()) }.getOrElse { return@mapNotNull "${c.joinToString("|")} => $it" }
            "${c.joinToString("|")} => ${places(forms)} by ${forms.first().applications.map { it.sutra }}".takeIf { places(forms) != c[2] || c[0] !in forms.first().applications.map { it.sutra } }
        }
        assertEquals(emptyList(), wrong)
    }

    @Test fun `taddhita words follow the Kashika`() {
        val wrong = rows(taddhitas).mapNotNull { c ->
            val forms = runCatching { accent.taddhita(c[1], word(c[3]), c[4]) }.getOrElse { return@mapNotNull "${c.joinToString("|")} => $it" }
            "${c.joinToString("|")} => ${places(forms)} by ${forms.first().applications.map { it.sutra }}".takeIf { places(forms) != c[2] || c[0] !in forms.first().applications.map { it.sutra } }
        }
        assertEquals(emptyList(), wrong)
    }

    /** सूत्र | stem:udātta | case | number | its sourceSuffix | word | udātta */
    @Test fun `weak cases of the stems 6_1_166 to 6_1_173 name`() {
        val wrong = rows("""
            6.1.166|तिसृ:1|PRATHAMA|BAHUVACANA||तिस्रः|1
            6.1.171|अप्:0|DVITIYA|BAHUVACANA||अपः|1
            6.1.171|दिव्:0|TRTIYA|EKAVACANA||दिवा|1
            6.1.171|पुम्स्:0|SASTHI|EKAVACANA||पुंसः|1
            6.1.171|रै:0|TRTIYA|DVIVACANA||राभ्याम्|1
            6.1.173|तुदत्:1|TRTIYA|EKAVACANA|शतृँ|तुदता|2
            6.1.173|लुनत्:1|CHATURTHI|EKAVACANA|शतृँ|लुनते|2
            6.1.173|महत्:1|TRTIYA|EKAVACANA||महता|2
            3.1.4|तुदत्:1|TRTIYA|BAHUVACANA|शतृँ|तुदद्भिः|1
            3.1.4|ददत्:0|TRTIYA|EKAVACANA|शतृँ|ददता|0
        """).mapNotNull { c ->
            val form = runCatching { accent.inflect(word(c[1]), dev.panini.core.Vibhakti.valueOf(c[2]), dev.panini.core.Vacana.valueOf(c[3]), sourceSuffixUpadeshas = setOf(c[4]).filter(String::isNotEmpty).toSet()).first() }
                .getOrElse { return@mapNotNull "${c.joinToString("|")} => $it" }
            "${c.joinToString("|")} => ${form.surface} ${places(listOf(form))} by ${form.applications.map { it.sutra }}".takeIf { form.surface != c[5] || places(listOf(form)) != c[6] || c[0] !in form.applications.map { it.sutra } }
        }
        assertEquals(emptyList(), wrong)
    }
}
