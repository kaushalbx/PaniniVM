package dev.panini.derivation

import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.VakyaWordKind.*
import kotlin.test.Test
import kotlin.test.assertEquals

/**
 * The examples of the Kāśikā on 8.1.19–8.1.74.
 *
 * sūtra | senses | words | what becomes of the word marked with *: KEEPS its accent, FALLS (wholly anudātta), BOTH, or the form put for it.
 * A word is form:accented vowel:kind and what else the speaker says of it: s=stem, l=lakāra, p=puruṣa, n=number, c=case, d=root, v=viśeṣavacana, q=quarter of a verse.
 */
class SentenceAccentTest {
    private val kinds = mapOf("T" to TINANTA, "A" to AMANTRITA, "N" to NIPATA, "G" to GATI, "S" to SUBANTA, "D" to TADDHITA, "R" to AMREDITA)

    private fun word(text: String): SentenceWord {
        val parts = text.removePrefix("*").split(":")
        val said = parts.drop(3).associate { it.substringBefore('=') to it.substringAfter('=') }
        return SentenceWord(AccentedWord.of(parts[0], parts[1].toInt().takeIf { it >= 0 }), VakyaWord(parts[0], kinds.getValue(parts[2]), said["s"] ?: parts[0],
            said["l"]?.let(Lakara::valueOf), said["p"]?.let(Purusha::valueOf), said["n"]?.let(Vacana::valueOf), said["c"]?.let(Vibhakti::valueOf), said["d"],
            padadi = "q" in said, visheshavacana = "v" in said, parangavat = "g" in said))
    }

    @Test fun `the examples of the Kashika`() {
        val wrong = rows.trimIndent().lines().filter { it.isNotBlank() }.mapNotNull { row ->
            val (sutra, senses, text, expected) = row.split("|")
            val tokens = text.split(" ")
            val at = tokens.indexOfFirst { it.startsWith("*") }
            val words = tokens.map(::word)
            val forms = SentenceAccent().all(words, senses.split(" ").filter { it.isNotEmpty() }.map(VakyaSense::valueOf).toSet()).map { it[at] }.distinctBy { it.word }
            val found = forms.map { form -> if (form.surface != words[at].accented.surface) form.surface else if (form.word.accents.any { it == AccentType.UDATTA }) "KEEPS" else "FALLS" }.sorted()
            val used = forms.flatMap { form -> form.applications.map { it.sutra } }
            val wanted = if (expected == "BOTH") listOf("FALLS", "KEEPS") else expected.split("/").sorted()
            if (found == wanted && (sutra == "-" || sutra in used)) null else "$row -> $found $used"
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test fun `a sentence as it is written`() {
        val words = listOf("यः:0:S:s=यद्", "प्र:0:G", "पचति:0:T", "सः:0:S", "प्र:0:G", "खादति:0:T").map(::word)
        assertEquals("यः प्र॒ पच॑ति सः प्र खा॒द॒ति॒", SentenceAccent().first(words).joinToString(" ") { it.marked() })
    }

    @Test fun `2_1_2 a word is part of the vocative it goes with`() {
        fun said(vararg words: String) = SentenceAccent().first(words.map(::word)).joinToString(" ") { form -> form.word.accents.joinToString("") { if (it == AccentType.UDATTA) "U" else "a" } }
        assertEquals("Uaaa aa", said("परशुना:1:S:g=1", "वृश्चन्:0:A"))
        assertEquals("Uaa aa", said("मद्राणाम्:1:S:g=1", "राजन्:0:A"))
        assertEquals("aa aaaa aa", said("एहि:-1:S", "परशुना:1:S:g=1", "वृश्चन्:0:A"))
    }

    /** The accent that 6.1.120 and 6.1.121 ask for comes from 8.1.28 and 8.1.30. */
    @Test fun `the verb after a word in a Yajus`() {
        fun joined(yad: Boolean): String {
            val words = listOfNotNull("यत्:0:N".takeIf { yad }, "रुद्रेभ्यः:1:S", "अवपथाः:0:T").map(::word)
            val (left, right) = SentenceAccent().first(words).takeLast(2).map { it.word }
            return AccentedSandhi().join(left.copy(visargaSource = VisargaSource.S), right, setOf(DerivationalEnvironment.YAJUSH)).map { SandhiEngine().render(it) }.first()
        }
        assertEquals("रुद्रेभ्यो अवपथाः", joined(yad = false))
        assertEquals("रुद्रेभ्योऽवपथाः", joined(yad = true))
    }

    private val rows = """
        8.1.28||देवदत्तः:3:S *पचति:0:T|FALLS
        -||भवति:0:T *पचति:0:T|KEEPS
        -||*पचति:0:T देवदत्तः:3:S|KEEPS
        -||देवः:1:S *पचति:0:T:q=1|KEEPS
        8.1.19||पचसि:0:T *देवदत्त:0:A|FALLS
        -||*देवदत्त:0:A पचसि:0:T|KEEPS
        8.1.20||ग्रामः:0:S *युवयोः:2:S:s=युष्मद्:n=DVIVACANA:c=SASTHI स्वम्:0:S|वाम्
        8.1.20||जनपदः:0:S *आवाम्:1:S:s=अस्मद्:n=DVIVACANA:c=DVITIYA पश्यति:0:T|नौ
        8.1.21||ग्रामः:0:S *युष्माकम्:1:S:s=युष्मद्:n=BAHUVACANA:c=SASTHI स्वम्:0:S|वः
        8.1.21||जनपदः:0:S *अस्मभ्यम्:1:S:s=अस्मद्:n=BAHUVACANA:c=CHATURTHI दीयते:1:T|नः
        8.1.22||ग्रामः:0:S *तव:0:S:s=युष्मद्:n=EKAVACANA:c=SASTHI स्वम्:0:S|ते
        8.1.22||ग्रामः:0:S *मह्यम्:0:S:s=अस्मद्:n=EKAVACANA:c=CHATURTHI दीयते:1:T|मे
        8.1.23||ग्रामः:0:S *त्वाम्:0:S:s=युष्मद्:n=EKAVACANA:c=DVITIYA पश्यति:0:T|त्वा
        8.1.23||ग्रामः:0:S *माम्:0:S:s=अस्मद्:n=EKAVACANA:c=DVITIYA पश्यति:0:T|मा
        -||ग्रामे:0:S *युवाभ्याम्:1:S:s=युष्मद्:n=DVIVACANA:c=TRTIYA कृतम्:1:S|KEEPS
        8.1.24||ग्रामः:0:S *तव:0:S:s=युष्मद्:n=EKAVACANA:c=SASTHI च:0:N स्वम्:0:S|KEEPS
        8.1.24||ग्रामः:0:S *माम्:0:S:s=अस्मद्:n=EKAVACANA:c=DVITIYA एव:0:N पश्यति:0:T|KEEPS
        8.1.25|ANALOCANA|ग्रामः:0:S *त्वाम्:0:S:s=युष्मद्:n=EKAVACANA:c=DVITIYA समीक्ष्य:1:S आगतः:0:S|KEEPS
        8.1.26||ग्रामे:0:S कम्बलः:0:S:c=PRATHAMA *तव:0:S:s=युष्मद्:n=EKAVACANA:c=SASTHI स्वम्:0:S|KEEPS/ते
        8.1.22|ANVADESHA|ग्रामे:0:S कम्बलः:0:S:c=PRATHAMA *तव:0:S:s=युष्मद्:n=EKAVACANA:c=SASTHI स्वम्:0:S|ते
        8.1.22||कम्बलः:0:S:c=PRATHAMA *तव:0:S:s=युष्मद्:n=EKAVACANA:c=SASTHI स्वम्:0:S|ते
        8.1.72||देवदत्त:0:A *तव:0:S:s=युष्मद्:n=EKAVACANA:c=SASTHI ग्रामः:0:S स्वम्:0:S|KEEPS
        8.1.27|KUTSANA|पचति:0:T *गोत्रम्:0:S:s=गोत्र|FALLS
        8.1.27|ABHIKSHNYA|पचति:0:T पचति:-1:R *ब्रुवम्:0:S:s=ब्रुव|FALLS
        8.1.27|KUTSANA|पचति:0:T *नाम:0:N|BOTH
        -|KUTSANA|पचति:0:T *पापम्:0:S:s=पाप|KEEPS
        -||खनति:0:T *गोत्रम्:0:S:s=गोत्र|KEEPS
        8.1.29||श्वः:0:N *कर्ता:1:T:l=LUT|KEEPS
        8.1.30||यत्:0:N *करोति:1:T|KEEPS
        8.1.30||यदि:0:N *पचति:0:T|KEEPS
        8.1.30||सः:0:S चेत्:0:N *भुङ्क्ते:1:T|KEEPS
        8.1.30|CED_ARTHA|अयम्:1:S च:0:N *मरिष्यति:2:T|KEEPS
        8.1.28||अयम्:1:S च:0:N *मरिष्यति:2:T|FALLS
        8.1.30||यत्र:0:N *अधीते:2:T|KEEPS
        8.1.31|PRATYARAMBHA|नह:0:N *भोक्ष्यसे:1:T|KEEPS
        8.1.28||नह:0:N *भोक्ष्यसे:1:T|FALLS
        8.1.32|PRASHNA|सत्यम्:1:N *भोक्ष्यसे:1:T|KEEPS
        8.1.28||सत्यम्:1:N *वक्ष्यामि:1:T|FALLS
        8.1.33||अङ्ग:0:N *पच:0:T|KEEPS
        8.1.28|PRATILOMYA|अङ्ग:0:N *कूज:0:T|FALLS
        8.1.34||सः:0:S हि:0:N *पच:0:T|KEEPS
        8.1.28|PRATILOMYA|सः:0:S हि:0:N *कूज:0:T|FALLS
        8.1.34|CHANDAS|अनृतम्:0:S हि:0:N मत्तः:1:S *वदति:0:T पाप्मा:1:S एनम्:-1:S विपुनाति:2:T|KEEPS
        8.1.35|CHANDAS|अनृतम्:0:S हि:0:N मत्तः:1:S वदति:0:T पाप्मा:1:S एनम्:-1:S *विपुनाति:2:T|BOTH
        8.1.36||यावत्:0:N *भुङ्क्ते:1:T|KEEPS
        8.1.36||देवदत्तः:3:S *पचति:0:T यथा:0:N|KEEPS
        8.1.37|PUJA|यावत्:0:N *पचति:0:T शोभनम्:0:S|FALLS
        8.1.37|PUJA|यावत्:0:N देवदत्त:0:A *पचसि:0:T|FALLS
        8.1.36|PUJA|यावत्:0:N देवदत्तः:3:S *पचति:0:T शोभनम्:0:S|KEEPS
        8.1.38|PUJA|यावत्:0:N प्र:0:G *पचति:0:T शोभनम्:0:S|FALLS
        8.1.36|PUJA|यावत्:0:N देवदत्तः:3:S प्र:0:G *पचति:0:T शोभनम्:0:S|KEEPS
        8.1.39|PUJA|माणवकः:2:S तु:0:N *भुङ्क्ते:1:T शोभनम्:0:S|KEEPS
        8.1.39|PUJA|पश्य:0:N माणवकः:2:S *भुङ्क्ते:1:T शोभनम्:0:S|KEEPS
        8.1.28||पश्य:0:N मृगः:1:S *धावति:0:T|FALLS
        8.1.40|PUJA|अहो:0:N देवदत्तः:3:S *पचति:0:T शोभनम्:0:S|KEEPS
        8.1.41||कटम्:0:S अहो:0:N *करिष्यसि:2:T|BOTH
        8.1.42|PARIPSA|पुरा:1:N *विद्योतते:1:T विद्युत्:1:S|BOTH
        8.1.28||नडेन:0:S स्म:0:N पुरा:1:N *अधीयते:2:T|FALLS
        8.1.43|ANUJNAISHANA|ननु:0:N *करोमि:1:T भोः:0:A|KEEPS
        8.1.28||ननु:0:N *करोमि:1:T भोः:0:A|FALLS
        8.1.44|KRIYA_PRASHNA|किम्:0:N देवदत्तः:3:S *पचति:0:T आहोस्वित्:0:N भुङ्क्ते:1:T|KEEPS
        8.1.44|KRIYA_PRASHNA|किम्:0:N देवदत्तः:3:S पचति:0:T आहोस्वित्:0:N *भुङ्क्ते:1:T|KEEPS
        8.1.28||किम्:0:S देवदत्तः:3:S ओदनम्:2:S *पचति:0:T आहोस्वित्:0:N शाकम्:0:S|FALLS
        8.1.28|KRIYA_PRASHNA|किम्:0:N देवदत्तः:3:S प्र:0:G *पचति:0:T|FALLS
        8.1.28|KRIYA_PRASHNA|किम्:0:N देवदत्तः:3:S न:0:N *पठति:0:T|FALLS
        8.1.45|KRIYA_PRASHNA|देवदत्तः:3:S *पचति:0:T आहोस्वित्:0:N पठति:0:T|BOTH
        8.1.46|PRAHASA|एहि:1:T:l=LOT:d=02.0040 मन्ये:0:T ओदनम्:2:S *भोक्ष्यसे:1:T:l=LRT|KEEPS
        8.1.28||एहि:1:T:l=LOT:d=02.0040 मन्यसे:0:T ओदनम्:2:S *भोक्ष्ये:1:T:l=LRT|FALLS
        8.1.47||जातु:0:N *भोक्ष्यसे:1:T|KEEPS
        8.1.47||देवदत्त:0:A जातु:0:N *पचसि:0:T|KEEPS
        8.1.28||कटम्:0:S जातु:0:N *करिष्यति:2:T|FALLS
        8.1.48||कः:0:S:s=किम् चित्:0:N *भुङ्क्ते:1:T|KEEPS
        8.1.28||कः:0:S:s=किम् *भुङ्क्ते:1:T|FALLS
        8.1.28||देवदत्तः:3:S किम्:0:S चित्:0:N *पठति:0:T|FALLS
        8.1.49||उताहो:0:N *भुङ्क्ते:1:T|KEEPS
        8.1.49||आहो:0:N देवदत्त:0:A *पचसि:0:T|KEEPS
        8.1.28||देवदत्तः:3:S आहो:0:N *भुङ्क्ते:1:T|FALLS
        8.1.50||आहो:0:N देवदत्तः:3:S *पचति:0:T|BOTH
        8.1.51||आगच्छ:0:T:l=LOT:d=01.1137 देवदत्त:0:A ग्रामम्:0:S ओदनम्:2:S *भोक्ष्यसे:1:T:l=LRT|KEEPS
        8.1.28|KARAKA_SARVANYAT|आगच्छ:0:T:l=LOT:d=01.1137 देवदत्त:0:A ग्रामम्:0:S पिता:1:S ओदनम्:2:S *भोक्ष्यते:1:T:l=LRT|FALLS
        8.1.28||पच:0:T:l=LOT:d=01.1151 ओदनम्:2:S *भोक्ष्यसे:1:T:l=LRT|FALLS
        8.1.28||आगच्छ:0:T:l=LOT:d=01.1137 देवदत्त:0:A ग्रामम्:0:S *पश्यसि:0:T:l=LAT|FALLS
        8.1.52||आगच्छ:0:T:l=LOT:d=01.1137 देवदत्त:0:A ग्रामम्:0:S *पश्य:0:T:l=LOT:p=MADHYAMA|KEEPS
        8.1.53||आगच्छ:0:T:l=LOT:d=01.1137 देवदत्त:0:A ग्रामम्:0:S प्र:0:G *विश:1:T:l=LOT:p=MADHYAMA|BOTH
        8.1.52||आगच्छानि:0:T:l=LOT:d=01.1137 देवदत्त:0:A ग्रामम्:0:S प्र:0:G *विशानि:1:T:l=LOT:p=UTTAMA|KEEPS
        8.1.54||हन्त:0:N प्र:0:G *विश:1:T:l=LOT:p=MADHYAMA|BOTH
        8.1.30||हन्त:0:N *कुरु:1:T:l=LOT:p=MADHYAMA|KEEPS
        8.1.55|ANANTIKA|आम्:0:N पचसि:0:T *देवदत्त:0:A|KEEPS
        8.1.55|ANANTIKA|आम्:0:N भोः:0:A *देवदत्त:0:A:v=1|KEEPS
        8.1.19|ANANTIKA|शाकम्:0:S पचसि:0:T *देवदत्त:0:A|FALLS
        8.1.19||आम्:0:N पचसि:0:T *देवदत्त:0:A|FALLS
        8.1.56|CHANDAS|इन्दवः:0:S वाम्:-1:S *उशन्ति:1:T हि:0:N|KEEPS
        8.1.56|CHANDAS|आख्यास्यामि:2:S *आख्यास्यामि:2:T तु:0:N|KEEPS
        8.1.57||देवदत्तः:3:S *पचति:0:T चन:0:N|KEEPS
        8.1.57||देवदत्तः:3:S *पचति:0:T इव:0:N|KEEPS
        8.1.57|KUTSANA|देवदत्तः:3:S *पचति:0:T गोत्रम्:0:S:s=गोत्र|KEEPS
        8.1.57||देवदत्तः:3:S *पचति:0:T कल्पम्:-1:D|KEEPS
        8.1.57||देवदत्तः:3:S *पचति:0:T पचति:-1:R|KEEPS
        8.1.28||देवदत्तः:3:S प्र:0:G *पचति:0:T चन:0:N|FALLS
        8.1.58||देवदत्तः:3:S *पचति:0:T च:0:N खादति:0:T च:0:N|KEEPS
        8.1.58||देवदत्तः:3:S खादति:0:T वा:0:N *पचति:0:T वा:0:N|KEEPS
        8.1.59||गर्दभान्:2:S च:0:N *कालयति:1:T वीणाम्:0:S च:0:N वादयति:1:T|KEEPS
        8.1.28||गर्दभान्:2:S वा:0:N कालयति:1:T वीणाम्:0:S वा:0:N *वादयति:1:T|FALLS
        8.1.60|KSHIYA|स्वयम्:1:S ह:0:N रथेन:0:S *याति:0:T उपाध्यायम्:3:S पदातिम्:2:S गमयति:1:T|KEEPS
        8.1.28|KSHIYA|स्वयम्:1:S ह:0:N रथेन:0:S याति:0:T उपाध्यायम्:3:S पदातिम्:2:S *गमयति:1:T|FALLS
        8.1.61|VINIYOGA|त्वम्:0:S अह:0:N ग्रामम्:0:S *गच्छ:0:T त्वम्:0:S अह:0:N अरण्यम्:0:S गच्छ:0:T|KEEPS
        8.1.62|CADI_LOPA AVADHARANA|देवदत्तः:3:S एव:0:N ग्रामम्:0:S *गच्छतु:0:T सः:0:S देवदत्तः:3:S एव:0:N अरण्यम्:0:S गच्छतु:0:T|KEEPS
        8.1.63|CADI_LOPA|व्रीहिभिः:1:S *यजेत:0:T यवैः:0:S यजेत:0:T|BOTH
        8.1.28|CADI_LOPA|व्रीहिभिः:1:S यजेत:0:T यवैः:0:S *यजेत:0:T|FALLS
        8.1.64|CHANDAS|अयम्:1:S वाव:0:N हस्तः:0:S *आसीत्:0:T|BOTH
        8.1.65|CHANDAS|तयोः:1:S अन्यः:1:S:s=अन्य पिप्पलम्:0:S स्वादु:1:S *अत्ति:0:T|BOTH
        8.1.65|CHANDAS VYAVASTHA|प्रजाम्:1:S एका:0:S:s=एक *जिन्वति:0:T|BOTH
        8.1.28|CHANDAS|एकः:0:S:s=एक देवान्:1:S उपातिष्ठत्:1:N *उपातिष्ठत्:1:T|FALLS
        8.1.66||यः:0:S:s=यद् *भुङ्क्ते:1:T|KEEPS
        8.1.66||यस्मै:0:S:s=यद् *ददाति:0:T|KEEPS
        8.1.30||यत्र:0:N क्व:0:N चन:0:N *यजन्ते:0:T|KEEPS
        8.1.66|YATHAKAMYA|यः:0:S:s=यद् *यजते:0:T|BOTH
        8.1.68|PUJA|यत्:0:N काष्ठम्:0:S:s=काष्ठ *पचति:0:T|FALLS
        8.1.68|PUJA|यत्:0:N दारुणम्:0:S:s=दारुण प्र:0:G *पचति:0:T|FALLS
        8.1.68|PUJA|यत्:0:N काष्ठम्:0:S:s=काष्ठ *प्र:0:G पचति:0:T|FALLS
        8.1.69|KRIYA_KUTSANA|*पचति:0:T पूति:1:S|FALLS
        8.1.69|KRIYA_KUTSANA|*प्र:0:G पचति:0:T मिथ्या:0:S|FALLS
        8.1.69|KRIYA_KUTSANA|*पचन्ति:0:T:n=BAHUVACANA पूतिः:1:S|BOTH
        -||*पचति:0:T शोभनम्:0:S|KEEPS
        -|KRIYA_KUTSANA|*पचति:0:T गोत्रम्:0:S:s=गोत्र|KEEPS
        8.1.70||*अभि:1:G उद्:0:G हरति:0:T|FALLS
        -||अभि:1:G *उद्:0:G हरति:0:T|KEEPS
        8.1.71||यत्:0:N *प्र:0:G पचति:0:T|FALLS
        -||देवदत्तः:3:S *प्र:0:G पचति:0:T|KEEPS
        8.1.72||देवदत्त:0:A *यज्ञदत्त:0:A|KEEPS
        8.1.72||देवदत्त:0:A *पचसि:0:T|KEEPS
        8.1.19||मे:-1:S गङ्गे:0:A *यमुने:0:A|FALLS
        8.1.73||अग्ने:0:A *गृहपते:0:A:v=1|FALLS
        8.1.74||देवाः:0:A:n=BAHUVACANA *शरण्याः:0:A:v=1|BOTH
    """
}
