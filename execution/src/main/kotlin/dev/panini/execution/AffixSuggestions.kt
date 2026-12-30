package dev.panini.execution

import dev.panini.derivation.NominalStemFormation
import dev.panini.derivation.StatedAffixes
import dev.panini.derivation.StatedWord
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.dhatupatha.DhatuPatha

/** The taddhitas that some sūtra gives to the stem before the caret, each with the word it makes, for the editors to offer. */
object AffixSuggestions {
    data class Suggestion(val affix: String, val word: String, val sutra: String, val sense: String)

    /** The single stem that [before], the text up to the caret, ends in with a plus after it: गर्ग in `गर्ग + `. Null where an affix already stands before the plus. */
    fun stemBefore(before: String): String? =
        Regex("(?:^|[\\s।॥|(])([\\p{L}\\p{M}]+)\\s*\\+\\s*$").find(before)?.takeUnless { match -> before.take(match.range.first + 1).trimEnd().endsWith("+") }?.groupValues?.get(1)

    /** Suggestions for the text up to the caret; none after a root, which takes other affixes. [onEach] is called now and then, so that a caller may stop. */
    fun after(before: String, onEach: () -> Unit = {}): List<Suggestion> {
        val stem = stemBefore(before) ?: return emptyList()
        if (DhatuPatha.all.any { it.upadesha == stem }) return emptyList()
        val making = if (PaninianPratipadikaLexicon.findPratipadika(stem)?.stemFormation == NominalStemFormation.AP) setOf("टाप्") else emptySet()
        return StatedAffixes.taddhitasOf(stem, making, onEach).map(::suggestion)
    }

    private fun suggestion(word: StatedWord) = Suggestion(word.affix, word.stem, word.sutra, word.sense.name.lowercase().replace('_', ' '))
}
