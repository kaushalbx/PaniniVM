package dev.panini.derivation

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.TaddhitaAffixSutra
import dev.panini.core.Linga
import dev.panini.vyakaranam.lexicon.PratipadikaEntry
import java.text.Normalizer
import java.util.concurrent.ConcurrentHashMap

/**
 * Taddhita stems a word may be a case form of (शाब्द, धनिक, राघव, क्षणिक), from the stems given.
 *
 * The word only picks which stems to try: those whose sounds it begins with, vṛddhi of the first vowel (7.2.117) apart. Each is derived forward in every sense a
 * taddhita sūtra states, so the sense comes from the sūtra that teaches the affix, and [OnDemandParadigms] compares whole words. Such a word qualifies a noun or
 * names a person or thing, so its masculine and neuter are given; the feminine is another stem.
 */
class TaddhitaStems(entries: Collection<PratipadikaEntry>) {
    private val byKey: Map<String, List<String>> = entries.map { normalized(it.text) }.distinct().filter { text -> text.count { it in 'अ'..'ह' } >= 2 }.groupBy { key(base(it)) }
    private val engine = ThreadLocal.withInitial { TaddhitaEngine() }
    private val derived = ConcurrentHashMap<String, List<String>>()

    private fun made(stem: String): List<String> = derived.getOrPut(stem) {
        SENSES.parallelStream().map { sense -> runCatching { engine.get().deriveAll(TaddhitaDerivationRequest(stem, sense)) }.getOrDefault(emptyList()) .map { normalized(it.final.surface) } }.toList().flatten().distinct().filter { it != stem && it.last() in 'क'..'ह' }
    }

    private fun stems(text: String): List<String> {
        val sought = key(text)
        return (2..sought.length).filter { sought.length - it <= LONGEST_ADDED }.flatMap { byKey[sought.take(it)].orEmpty() }.distinct().flatMap(::made).distinct()
    }

    /** Whether [text] is itself such a stem. */
    fun isStem(text: String): Boolean = normalized(text).let { it.last() in 'क'..'ह' && it in stems(it) }

    fun stemsFor(word: String): List<PratipadikaEntry> = normalized(word).let { text ->
        stems(text).filter { text.startsWith(it) }.map { PratipadikaEntry(it, setOf(Linga.PUMS, Linga.NAPUMSAKA)) }
    }

    private companion object {
        val SENSES: List<DerivationalMeaning> = (Ashtadhyayi.executableSutras.filterIsInstance<TaddhitaAffixSutra>().flatMap { it.senses } + DerivationalMeaning.APATYA).distinct()

        /** The affix (-ायनिक) and the case ending after it. */
        const val LONGEST_ADDED = 11

        fun normalized(text: String): String = Normalizer.normalize(text, Normalizer.Form.NFC)

        /** The stem without its last vowel, which 6.4.146 and 6.4.148 change before the affix. */
        fun base(stem: String): String = if (stem.last() in 'ा'..'ौ') stem.dropLast(1) else stem.removeSuffix("न्").removeSuffix("्")

        /** The sounds with the first vowel's grade left out: शब्द and शाब्द, रघु and राघव, पृथा and पार्थ are written alike. */
        fun key(text: String): String {
            val at = text.indices.firstOrNull { text[it] in 'अ'..'औ' || text[it] in 'क'..'ह' && text.getOrNull(it + 1) != '्' } ?: return text
            val own = text[at] in 'अ'..'औ'
            val sign = if (own) text[at] else text.getOrNull(at + 1)
            val grade = when (sign) { 'इ', 'ई', 'ए', 'ऐ', 'ि', 'ी', 'े', 'ै' -> "i"; 'उ', 'ऊ', 'ओ', 'औ', 'ु', 'ू', 'ो', 'ौ' -> "u"; 'ऋ', 'ृ' -> "aर्"; else -> "a" }
            return (if (own) text.take(at) else text.take(at + 1)) + grade + text.drop(at + if (own || sign != null && sign in 'ा'..'ौ') (if (own) 1 else 2) else 1)
        }
    }
}
