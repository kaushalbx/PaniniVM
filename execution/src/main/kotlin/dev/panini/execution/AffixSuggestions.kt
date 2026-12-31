package dev.panini.execution

import dev.panini.derivation.NominalStemFormation
import dev.panini.derivation.SenseNames
import dev.panini.derivation.StatedAffixes
import dev.panini.derivation.StatedWord
import dev.panini.derivation.UnadiWords
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.unadipatha.PlainUnadiAffixes

/** The taddhitas that some sūtra gives to the stem before the caret, each with the word it makes, for the editors to offer. */
object AffixSuggestions {
    data class Suggestion(val affix: String, val word: String, val sutra: String, val sense: String)

    /** The single stem that [before], the text up to the caret, ends in with a plus after it: गर्ग in `गर्ग + `. Null where an affix already stands before the plus. */
    fun stemBefore(before: String): String? =
        Regex("(?:^|[\\s।॥|(])([\\p{L}\\p{M}]+)\\s*\\+\\s*$").find(before)?.takeUnless { match -> before.take(match.range.first + 1).trimEnd().endsWith("+") }?.groupValues?.get(1)

    private data class Root(val upasargas: List<String>, val upapada: String?, val dhatu: String)

    /** The root before the caret with the prefixes or the upapada written before it: डुकृञ्, उप + स्था, कुम्भ-डुकृञ्. */
    private fun rootBefore(before: String): Root? {
        val written = Regex("(?:^|[\\s।॥|(])((?:[\\p{L}\\p{M}]+\\s*\\+\\s*)*)(?:([\\p{L}\\p{M}]+)-)?([\\p{L}\\p{M}]+)\\s*\\+\\s*$").find(before) ?: return null
        val (first, upapada, dhatu) = written.destructured
        val prefixes = first.split('+').map(String::trim).filter(String::isNotEmpty)
        if (prefixes.any { dev.panini.core.Upasarga.fromUpadesha(it) == null } || !isRoot(dhatu)) return null
        return Root(prefixes, upapada.ifEmpty { null }, dhatu)
    }

    private fun isRoot(text: String) = DhatuPatha.all.any { it.upadesha == text }

    /** Suggestions for the text up to the caret: taddhitas after a stem with the affixes that make a verb of it (3.1.8–3.1.25), and after a root the kṛt affixes a sūtra gives it by name. [onEach] is called now and then, so that a caller may stop. */
    fun after(before: String, onEach: () -> Unit = {}): List<Suggestion> {
        rootBefore(before)?.let { root ->
            return StatedAffixes.krtsOf(root.dhatu, root.upasargas, root.upapada, onEach).map(::suggestion) +
                // With its marker only where the Aṣṭādhyāyī gives roots an affix of the same name.
                UnadiWords.of(root.dhatu, null, root.upasargas, root.upapada).distinctBy { it.affix }.map { word -> suggestion(word).let { if (PlainUnadiAffixes.needsMarker(root.dhatu, word.affix, root.upapada != null)) it.copy(affix = "उणादि(${word.affix})") else it } }
        }
        val stem = stemBefore(before) ?: return emptyList()
        val making = if (PaninianPratipadikaLexicon.findPratipadika(stem)?.stemFormation == NominalStemFormation.AP) setOf("टाप्") else emptySet()
        return StatedAffixes.taddhitasOf(stem, making, onEach).map(::suggestion) + NamadhatuVerbs.of(stem)
    }

    private fun suggestion(word: StatedWord) = Suggestion(word.affix, word.stem, word.sutra, word.senseName ?: SenseNames.of(word.sense) ?: word.sense.name.lowercase().replace('_', ' '))
}
