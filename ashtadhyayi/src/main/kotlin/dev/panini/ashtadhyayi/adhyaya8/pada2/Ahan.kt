package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isSvadiAffix
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana

/**
 * अहन् itself, n-final as a pada (8.1.16 पदस्य). The Kāśikā excludes a लाक्षणिक अहन् (a + हन्), so the word is
 * known by its upadeśa, never by its letters. These two sūtras are apavādas of 8.2.7 नलोपः प्रातिपदिकान्तस्य: the
 * sūtra's own न-final form shows that the n is not deleted.
 */
internal object Ahan {
    fun isAhan(term: DerivationTerm) = term.kind == TermKind.PRATIPADIKA && term.upadesha == "अहन्" &&
        term.varnas.lastOrNull() == Vyanjana.NA

    /** The term after अहन् is a sup (अहन् + भ्याम्): 8.2.68. */
    fun beforeSup(context: DerivationState): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (stem, next) ->
        isAhan(stem) && next.isSvadiAffix() && next.varnas.firstOrNull() is Vyanjana
    }?.first

    /** अहन् stands as a pada with no sup after it (अहन् + ददाति, or a compound's first member): 8.2.69 रोऽसुपि. */
    fun notBeforeSup(context: DerivationState): DerivationTerm? = context.terms.withIndex().firstOrNull { (index, stem) ->
        val next = context.terms.getOrNull(index + 1)
        isAhan(stem) && context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.PADA } &&
            (next == null || !next.isSvadiAffix())
    }?.value
}
