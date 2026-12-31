package dev.panini.execution

import dev.panini.core.SupAffix
import dev.panini.derivation.SenseNames
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.Quotation
import dev.panini.vyakaranam.ast.StriVikara
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TaddhitaVikara

/**
 * भवे अर्थे ग्राम्यः: the sense of an affix is said before the word with a noun of sense and अर्थ, both in the locative, as the sūtras are
 * explained (अपत्येऽर्थे). The two words say how the next one is made and do nothing themselves, so they are put into its affix.
 */
internal object StatedSense {
    const val ARTHA = "अर्थ"

    fun marked(node: Invocation): Invocation {
        val sentence = node.vakya as? AkhyataVakya ?: return node
        val words = sentence.padas
        val at = words.indices.filter { states(words, it) }
        if (at.isEmpty()) return node
        val padas = words.mapIndexedNotNull { index, pada -> when {
            index in at || index - 1 in at -> null
            index - 2 in at -> withSense(pada as SubantaPada, requireNotNull(plain(words[index - 2])))
            else -> pada
        } }
        return node.copy(vakya = sentence.copy(sourceText = padas.joinToString(" ") { it.sourceText }, padas = padas))
    }

    /**
     * अक्षैः दीव्यति इति अर्थे आक्षिकः: a sense whose only name is a verb is quoted with इति, as it stands in the sūtra (तेन दीव्यति, 4.4.2; तदधीते, 4.2.59).
     * The verb, and a तद् right before it, belong to the sense; what stands before them belongs to the sentence. Null where [node] quotes something else.
     */
    fun quoted(node: Quotation): Invocation? {
        val reporting = node.reporting as? Invocation ?: return null
        val sentence = reporting.vakya as? AkhyataVakya ?: return null
        val said = node.quoted.vakya as? AkhyataVakya ?: return null
        val words = sentence.padas
        if (words.size < 3 || !locative(words[0]) || plain(words[0]) != ARTHA || (words[1] as? SubantaPada)?.let(::affixed) == null || said.padas.lastOrNull() !== said.tinganta) return null
        val sense = runCatching { sadhaka.sadhayaTinganta(said.tinganta) }.getOrNull()?.takeIf { SenseNames.named(it).isNotEmpty() } ?: return null
        val before = said.padas.dropLast(1).let { if (plain(it.lastOrNull() ?: return@let it) == "तद्") it.dropLast(1) else it }
        val padas = before + withSense(words[1] as SubantaPada, sense) + words.drop(2)
        return reporting.copy(vakya = sentence.copy(sourceText = padas.joinToString(" ") { it.sourceText }, padas = padas))
    }

    private val sadhaka by lazy { PvmUktiSadhaka() }

    private fun states(words: List<Pada>, at: Int): Boolean = locative(words[at]) && plain(words[at])?.let { SenseNames.named(it).isNotEmpty() } == true &&
        words.getOrNull(at + 1)?.let { locative(it) && plain(it) == ARTHA } == true && (words.getOrNull(at + 2) as? SubantaPada)?.let(::affixed) != null

    private fun locative(pada: Pada) = (pada as? SubantaPada)?.sup?.affixCandidates == listOf(SupAffix.NGI)
    private fun plain(pada: Pada) = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.takeIf { it.vikaras.isEmpty() }?.text

    /** Where the last taddhita of the word stands: the sense is of the whole word, and so of the affix put last. */
    private fun affixed(pada: SubantaPada): Int? = (pada.pratipadika as? MulaPratipadika)?.vikaras?.dropLastWhile { it is StriVikara }?.let { it.lastIndex.takeIf { last -> last >= 0 && it[last] is TaddhitaVikara } }

    private fun withSense(pada: SubantaPada, sense: String): SubantaPada {
        val at = requireNotNull(affixed(pada))
        val stem = pada.pratipadika as MulaPratipadika
        return pada.copy(pratipadika = stem.copy(vikaras = stem.vikaras.mapIndexed { index, vikara -> if (index == at) (vikara as TaddhitaVikara).copy(artha = sense) else vikara })).inheritLocation(pada)
    }
}
