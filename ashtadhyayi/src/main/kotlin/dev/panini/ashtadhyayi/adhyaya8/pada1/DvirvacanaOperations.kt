package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toVarnas

internal const val PURVA = "dvi_purva"
internal const val PARA = "dvi_para"

/** The word to be doubled, while it still stands once. */
internal fun DerivationState.undoubled(): DvirvacanaStep? = context.dvirvacana?.takeIf { terms.size == 1 }

/** Two in place of the whole word (8.1.1). */
internal fun DerivationState.doubled(sutra: String): DerivationState {
    val word = terms.single()
    return copy(terms = listOf(word.copy(id = PURVA), word.copy(id = PARA, createdBySutra = sutra)))
}

/** Another form in place of the whole word. */
internal fun DerivationState.withWord(id: String, form: String, sutra: String): DerivationState {
    val word = terms.single { it.id == id }
    val sounds = form.toVarnas()
    return if (sounds == word.varnas) this else replaceTermVarnaRange(id, 0, word.varnas.size, sounds, emptyMap(), sutra)
}

/** The first of the two loses its case ending and is as in the masculine: its bare stem stands. */
internal fun DerivationState.purvaAsStem(sutra: String): DerivationState = withWord(PURVA, requireNotNull(context.dvirvacana).stem, sutra)

/** 8.1.11 speaks of the doubling of 8.1.12 and 8.1.13, not of the vārttikas' on 8.1.12. */
internal fun DerivationState.isKarmadharayavat() = context.dvirvacana?.let { it.sense == DvirvacanaSense.PRAKARA || it.sense == DvirvacanaSense.AKRCCHRA } == true
