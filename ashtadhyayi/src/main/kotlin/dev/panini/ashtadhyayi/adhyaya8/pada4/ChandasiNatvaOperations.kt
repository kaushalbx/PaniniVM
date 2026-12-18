package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.term
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana

/*
 * 8.4.26–8.4.28: Vedic ṇatva across a boundary. They apply only where the derivation is marked छन्दस्
 * (`DerivationalEnvironment.CHANDAS`); classical input never reaches them.
 */

internal val DerivationState.isChandas get() = context.has(DerivationalEnvironment.CHANDAS)

/** The sounds after the last र्/ष् of [term], or null when it has none. */
internal fun tailAfterTrigger(term: DerivationTerm): List<Varna>? {
    val trigger = term.varnas.indexOfLast { it == Vyanjana.RA || it == Vyanjana.SSA }
    return if (trigger < 0) null else term.varnas.drop(trigger + 1)
}

/** नस् (8.1.21, the enclitic of अस्मद्), known by its upadeśa. */
internal fun DerivationTerm.isNas() = upadesha == "नस्" && varnas.firstOrNull() == Vyanjana.NA
