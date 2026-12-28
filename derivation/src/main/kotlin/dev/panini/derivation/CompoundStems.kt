package dev.panini.derivation

import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import java.text.Normalizer
import java.util.concurrent.ConcurrentHashMap

/**
 * Compound stems a word may be a case form of (शरणागत, महाराज, गर्गादि), and negations (अभाव, अनुपलब्धि; 2.2.6, 6.3.73, 6.3.74).
 *
 * The word only picks which members to try: each must be a known stem. The members are then joined forward by the compound sandhi, and [OnDemandParadigms]
 * derives the case forms of the whole, so a word is found only if one of them is that very word. A compound ends as its last member does, whatever
 * kind of compound it is, so its kind is not claimed here.
 */
class CompoundStems(entries: Collection<PratipadikaEntry>,
    /** A first member the taddhita sūtras make ([TaddhitaStems]: शाब्द in शाब्दबोध). */
    private val made: (String) -> Boolean = { false },
    /** More stems a last member may come from, worked out for it ([PrefixedKrdantas]: आगत in शरणागत). */
    private val more: (String) -> Collection<PratipadikaEntry> = { emptyList() }) {
    /** 5.4.91 राजाहःसखिभ्यष्टच् and 5.4.74 give a last member these stems. */
    private val samasanta = listOf("राज", "अह", "सख", "पथ").map { PratipadikaEntry(it, setOf(dev.panini.core.Linga.PUMS)) }
    private val byHead: Map<String, List<PratipadikaEntry>> = (entries + samasanta).filter { it.linga.isNotEmpty() && (letters(it.text) >= 2 || normalized(it.text) in PRADIS) }.distinctBy { it.text to it.linga }.groupBy { OnDemandParadigms.head(it.text) }
    // 6.3.46 आन्महतः gives महा; 8.2.7 drops a first member's न् (युवराज).
    private val firsts: Set<String> = entries.map { normalized(it.text) }.flatMap { if (it.endsWith("न्")) listOf(it, it.dropLast(2)) else listOf(it) }.filterTo(HashSet()) { letters(it) >= 2 } + "महा" +
        // 8.4.55, 8.4.56: तद् is written तत् before a voiceless sound: तत्पुरुष.
        dev.panini.ganapatha.SarvadiGana.members.map { normalized((it.upadesha ?: it.text).trim()) }.filter { it.endsWith("द्") }.map { it.dropLast(2) + "त्" } +
        // The pronouns and numerals, which are no nouns of the list: एकाच्, सर्वनामन्, त्रिशृङ्ग.
        dev.panini.ganapatha.SarvadiGana.members.map { normalized((it.upadesha ?: it.text).trim()) } + listOf("एक", "बहु", "द्वि", "त्रि", "चतुर्", "पञ्च", "षट्", "सप्त", "अष्ट", "नव", "दश", "सत्", "च", "प्र",
            // The indeclinable of 5.3.30 (अञ्चेर्लुक्): प्रागभाव.
            "प्राक्",
            // गति by 1.4.67 and 1.4.74, with the स् of 8.3.40: पुरस्कार, नमस्कार.
) + GATIS + PRADIS
    private val known = ConcurrentHashMap<String, Boolean>()
    private val sandhi = ThreadLocal.withInitial { SandhiEngine() }

    /** Where [text] can part: what stands before, as a stem, and what stands after, as a word of its own. */
    private fun partings(text: String): List<Pair<String, String>> = buildList {
        for (at in 1 until text.length) {
            val before = text.substring(0, at); val rest = text.substring(at + 1).trimStart('ऽ')
            when (val c = text[at]) {
                in SIGNS_OF -> {
                    // A consonant-final first member: उणादि, अजादि; its stop is voiced (8.2.39).
                    val letter = LETTERS.getValue(c)
                    for (last in listOf(before.last()) + VOICELESS[before.last()].orEmpty()) add(before.dropLast(1) + last + "्" to letter + rest)
                    vowels(before, c, rest)
                }
                in 'क'..'ह' -> {
                    add(before to text.substring(at))
                    // A म् or र् before अ: सम् + अग्र, निर् + अन्तर.
                    if (before.last() in "मर") add(before + "्" to "अ" + text.substring(at))
                    // A stop before अ is voiced, and the अ is not written: प्राक् + अभाव.
                    if (before.last() in 'क'..'ह') for (last in VOICELESS[before.last()].orEmpty()) add(before.dropLast(1) + last + "्" to "अ" + text.substring(at))
                    // इ, उ become य्, व् before another vowel: अग्न्यादि.
                    val vowel = LETTERS[text.getOrNull(at + 1)]
                    val signs = when (c) { 'य' -> "िी"; 'व' -> "ुू"; else -> "" }
                    if (before.endsWith("्")) for (sign in signs) add(before.dropLast(1) + sign to if (vowel == null) "अ" + rest else vowel + text.substring(at + 2).trimStart('ऽ'))
                }
                else -> Unit
            }
        }
    }

    private fun MutableList<Pair<String, String>>.vowels(before: String, sign: Char, rest: String) {
        when (sign) {
            'ा' -> for (first in listOf(before, before + 'ा')) { add(first to "अ$rest"); add(first to "आ$rest") }
            'े' -> for (first in listOf(before, before + 'ा')) { add(first to "इ$rest"); add(first to "ई$rest") }
            'ो' -> for (first in listOf(before, before + 'ा')) { add(first to "उ$rest"); add(first to "ऊ$rest") }
            'ै' -> for (first in listOf(before, before + 'ा')) { add(first to "ए$rest"); add(first to "ऐ$rest") }
            'ौ' -> for (first in listOf(before, before + 'ा')) { add(first to "ओ$rest"); add(first to "औ$rest") }
            'ी' -> for (sign in "िी") { add(before + sign to "इ$rest"); add(before + sign to "ई$rest") }
            'ू' -> for (sign in "ुू") { add(before + sign to "उ$rest"); add(before + sign to "ऊ$rest") }
            else -> Unit
        }
    }

    /** 1.3.2–1.3.8: what has a sound for its इत् is named by it: टित्, षित्, ट्वित्, ञीत्, ऋदित्. */
    private fun isIt(first: String, last: String): Boolean = (last.startsWith("इत") || last.startsWith("इद")) && (first in IT_NAMES || first.length == 2 && first[0] in 'क'..'ह' && first[1] == '्' || first in setOf("ऋत्", "उत्", "ऊत्", "ईत्", "ओत्", "ऌत्"))

    /** स्वी in स्वीकार: a stem with च्वि (5.4.50, 7.4.32) before a word made from कृ, भू or अस्. */
    private fun isCvi(first: String, last: String): Boolean = first.endsWith("ी") && CVI_LASTS.any(last::startsWith) && listOf(first.dropLast(1), first.dropLast(1) + "ि").any { stem ->
        stem in cviStems && cvi.getOrPut(stem) { runCatching { normalized(TaddhitaEngine().derive(stem, dev.panini.shiksha.Samjna.CVI).final.surface) }.getOrDefault("") } == first }
    private val cvi = ConcurrentHashMap<String, String>()
    private val cviStems: Set<String> = firsts + dev.panini.ganapatha.SarvadiGana.members.map { normalized((it.upadesha ?: it.text).trim()) }

    /** निवि in निव्यभि, विप्र in विप्रसम्: prefixes named one after another. */
    private fun isPradiList(text: String): Boolean = text.length <= LONGEST_PRADI_LIST && partings(text).any { (first, last) -> last in PRADIS && (first in PRADIS || isPradiList(first)) }

    private fun isFirst(text: String, depth: Int = 0): Boolean = text in firsts || depth == 0 && isPradiList(text) || depth < LONGEST_LIST && letters(text) >= 4 &&
        known.getOrPut(text) { partings(text).any { (first, last) -> last in firsts && isFirst(first, depth + 1) } }

    private fun byLast(last: String) = (1..last.length).filter { last.length - it <= OnDemandParadigms.LONGEST_TAIL }.flatMap { byHead[last.take(it)].orEmpty() }

    fun stemsFor(word: String): List<PratipadikaEntry> {
        val text = normalized(word)
        return (negated(text) + partings(text).filter { (first, last) -> isFirst(first) || isCvi(first, last) || isIt(first, last) || last.length >= 3 && byLast(last).isNotEmpty() && made(first) }).distinct().flatMap { (first, last) ->
            // The last member may be a negation itself: प्रागभाव.
            (byLast(last).let { it + more(last) } + if (first == "अ" || first == "अन्") emptyList() else negated(last).flatMap { (no, rest) -> byLast(rest).mapNotNull { joined(no, it) } }).map { first to it }
        }.distinct().mapNotNull { (first, entry) -> joined(first, entry) }.flatMap { listOfNotNull(it, bahuvrihi(it)) }.distinctBy { it.text to it.linga }
    }

    private fun negated(text: String): List<Pair<String, String>> = when {
        text.startsWith("अन") && LETTERS[text.getOrNull(2)] != null -> listOf(LETTERS.getValue(text[2]) + text.drop(3), "अ" + text.drop(2)).map { "अन्" to it }
        text.startsWith("अन") -> listOf("अन्" to "अ" + text.drop(2), "अ" to text.drop(1))
        text.startsWith("अ") && text.getOrNull(1) in 'क'..'ह' -> listOf("अ" to text.drop(1))
        else -> emptyList()
    }

    /**
     * 2.2.24 अनेकमन्यपदार्थे: a compound that describes another thing takes that thing's gender, so a neuter or feminine last member may be masculine: प्रियदर्शनः, महातेजाः.
     * 1.2.48 shortens the feminine आ: दशग्रीवः, उग्रसेनः.
     */
    private fun bahuvrihi(whole: PratipadikaEntry): PratipadikaEntry? {
        if (dev.panini.core.Linga.PUMS in whole.linga) return null
        val text = when { whole.text.last() in 'क'..'ह' || whole.text.endsWith("स्") -> whole.text; whole.text.endsWith("ा") -> whole.text.dropLast(1); else -> return null }
        return whole.copy(text = text, upadesha = text, linga = setOf(dev.panini.core.Linga.PUMS))
    }

    private fun joined(first: String, entry: PratipadikaEntry): PratipadikaEntry? {
        val stem = runCatching {
            // The mute sound is only named, so it is not voiced: टित्, not डित्.
            if (entry.text == "इत्" && first.length == 2 && first[1] == '्') first.take(1) + "ित्"
            else if (first == "अ") "अ" + entry.text else if (first == "अन्") "अन" + (SIGNS[entry.text.first()] ?: return null) + entry.text.drop(1)
            else sandhi.get().let { engine ->
                if (first !in GATIS) return@let engine.render(engine.joinSamasaMembers(first, entry.text))
                fun word(id: String, text: String, vararg samjnas: dev.panini.shiksha.Samjna) = SandhiEngine.Pada(DerivationTerm(id, text, TermKind.PRATIPADIKA, upadesha = text), samjnas = samjnas.toSet())
                engine.render(engine.join(word("first", first, dev.panini.shiksha.Samjna.GATI), word("last", entry.text)))
            }.let {
                // The compound is a stem, no pada yet, so its last sound stays as the member has it: एकाच्, not एकाज्.
                if (entry.text.endsWith("्") && it.endsWith("्")) it.dropLast(2) + entry.text.takeLast(2) else it }
        }.getOrNull() ?: return null
        return entry.copy(text = stem, upadesha = stem)
    }

    private companion object {
        /** The names a sūtra may string together. */
        const val LONGEST_LIST = 8
        const val LONGEST_PRADI_LIST = 12
        val GATIS = setOf("पुरस्", "नमस्")
        /** 2.2.18 कुगतिप्रादयः: विमल, निर्धन, स्वल्प, कुपुरुष. */
        val PRADIS = dev.panini.core.Upasarga.entries.map { normalized(it.upadesha) }.filter { it != "आङ्" }.toSet() + "कु" + "निर्" + "दुर्"
        val IT_NAMES = setOf("टु", "डु", "ञि")
        val CVI_LASTS = listOf("कार", "कृ", "कर", "भाव", "भूत", "भव")
        val SIGNS = mapOf('अ' to "", 'आ' to "ा", 'इ' to "ि", 'ई' to "ी", 'उ' to "ु", 'ऊ' to "ू", 'ऋ' to "ृ", 'ए' to "े", 'ऐ' to "ै", 'ओ' to "ो", 'औ' to "ौ")
        val LETTERS: Map<Char?, String> = SIGNS.entries.filter { it.value.isNotEmpty() }.associate { it.value.first() to it.key.toString() }
        val SIGNS_OF: Set<Char> = SIGNS.values.filter { it.isNotEmpty() }.map { it.first() }.toSet()
        val VOICELESS = mapOf('ग' to listOf('क', 'च', 'ज'), 'ज' to listOf('च'), 'ड' to listOf('ट', 'ष'), 'द' to listOf('त'), 'ब' to listOf('प'))
        fun normalized(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC)
        fun letters(text: String): Int = text.count { it in 'अ'..'ह' }
    }
}
