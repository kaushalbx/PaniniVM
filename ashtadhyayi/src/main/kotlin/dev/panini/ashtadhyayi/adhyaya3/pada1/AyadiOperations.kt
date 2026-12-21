package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*

private val ayadiOptionalLakaras = setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG)

/** 3.1.31 आयादय आर्धधातुके वा: the verb form asked for is ārdhadhātuka, so आय, ईयङ् and णिङ् are optional. */
internal fun DerivationState.ayadiOptional(): Boolean = effectiveContext.rupa.lakara in ayadiOptionalLakaras || effectiveContext.isAshirling

/** The root [ids] before its tiṅ, where आय or णिङ् is to come between them. */
internal fun DerivationState.rootForAyadi(vararg ids: String, atLakara: Boolean = effectiveContext.rupa.lakara in setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG)): DerivationTerm? {
    if (effectiveContext.rupa.lakara == null || effectiveContext.requestedSanadi.isNotEmpty() || isBhavaKarman()) return null
    // Before the lakāra or its tiṅ, whichever stands there: in लुट् and लृट् the इट् already looks at the lakāra.
    val ending = terms.last().takeIf { it.sourceTingAffix != null || atLakara && it.upadesha == effectiveContext.rupa.lakara?.upadesha } ?: return null
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in ids } ?: return null
    return root.takeIf { allEffectiveTerms.none { term -> term.kind == TermKind.PRATYAYA && term.id != ending.id } && allEffectiveTerms.none { term -> term.id == "abhyasa" } }
}
