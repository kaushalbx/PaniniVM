package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.isShitKrt
import dev.panini.core.*
import dev.panini.derivation.*

private val ayadiOptionalLakaras = setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG)

/**
 * 3.1.31 आयादय आर्धधातुके वा: the verb form asked for is ārdhadhātuka, so आय, ईयङ् and णिङ् are optional. In the passive that
 * holds in every lakāra, यक् (3.1.67) being ārdhadhātuka: कम्यते, काम्यते.
 */
internal fun DerivationState.ayadiOptional(): Boolean = isBhavaKarman() || (effectiveContext.requestedKrt.isNotEmpty() && !terms.last().isShitKrt()) || "सन्" in effectiveContext.requestedSanadi || effectiveContext.rupa.lakara in ayadiOptionalLakaras || effectiveContext.isAshirling

/** The root [ids] before its tiṅ, where आय or णिङ् is to come between them. */
internal fun DerivationState.rootForAyadi(vararg ids: String, atLakara: Boolean = effectiveContext.requestedSanadi.isNotEmpty() || effectiveContext.rupa.lakara in setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG)): DerivationTerm? {
    // Before a kṛt affix, which is ārdhadhātuka: गोपायिता, गोपायक.
    val krt = terms.last().takeIf { effectiveContext.rupa.lakara == null && it.kind == TermKind.PRATYAYA && it.upadesha in effectiveContext.requestedKrt }
    // पण् takes आय in the sense of praise only (Kāśikā on 3.1.28), and in no word for a trade: पण, पाण, आपण.
    if (krt != null && "01.0507" in ids && krt.upadesha in setOf("घञ्", "अप्", "घ")) return null
    if (krt != null && effectiveContext.requestedSanadi.isEmpty() && samjnas.none { it.samjna == dev.panini.shiksha.Samjna.NIC }) return terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in ids }
        ?.takeIf { allEffectiveTerms.none { term -> term.kind == TermKind.PRATYAYA && term.id != krt.id || term.id == "it-agama" } }
    // Before णिच् the stem is made while the root still stands alone.
    if (effectiveContext.requestedSanadi == setOf("णिच्") && effectiveContext.rupa.lakara != null && ids.all { it in ayaRoots || it == "01.1166" }) return terms.singleOrNull()
        ?.takeIf { it.kind == TermKind.DHATU && it.sourceDhatuId in ids && AYADI_DECLINED !in it.establishedBySutras }
    if (effectiveContext.rupa.lakara == null || (effectiveContext.requestedSanadi - "सन्").isNotEmpty()) return null
    // Before the lakāra or its tiṅ, whichever stands there: in लुट् and लृट् the इट् already looks at the lakāra.
    val ending = terms.last().takeIf { it.sourceTingAffix != null || it.isShitKrt() || atLakara && it.upadesha == effectiveContext.rupa.lakara?.upadesha } ?: return null
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in ids } ?: return null
    if (AYADI_DECLINED in root.establishedBySutras) return null
    return root.takeIf { allEffectiveTerms.none { term -> term.kind == TermKind.PRATYAYA && term.id != ending.id } && allEffectiveTerms.none { term -> term.id == "abhyasa" } }
}

/** The mark on a root that goes without आय or णिङ् before सन्, so that सन् knows the choice is made. */
private const val AYADI_DECLINED = "3.1.31:na"

/** 3.1.28's roots, whose आय may also stand before णिच्: गोपाययति, गोपयति. */
internal val ayaRoots = setOf("01.0461", "01.0462", "01.0507", "01.0508", "06.0159")

/** The stem that 3.1.28 or 3.1.29 has made for णिच्: गोपाय्, ऋतीय्. Its lost अ keeps 7.4.1 and 7.4.93 away. */
internal fun DerivationState.hasAyaStem(): Boolean = "3.1.29" in appliedSutras && terms.any { it.sourceDhatuId == "01.1166" && it.id != "abhyasa" && it.varnas.takeLast(2) == listOf(dev.panini.shiksha.Svara.II, dev.panini.shiksha.Vyanjana.YA) } ||
    "3.1.28" in appliedSutras && terms.any { it.sourceDhatuId in ayaRoots && it.id != "abhyasa" && it.varnas.takeLast(2) == listOf(dev.panini.shiksha.Svara.AA, dev.panini.shiksha.Vyanjana.YA) }

/** Before सन् or णिच्, which is ārdhadhātuka, आय and णिङ् are chosen or left (3.1.31) while the root still stands alone. */
internal fun DerivationState.ayadiBeforeSanPending(): Boolean = effectiveContext.requestedSanadi == setOf("णिच्") && (GupDhoopVichchhiPaniPanibhyOyaSutra.matches(this) || RterIyangSutra.matches(this)) || "सन्" in effectiveContext.requestedSanadi &&
    (GupDhoopVichchhiPaniPanibhyOyaSutra.matches(this) || KamerNingSutra.matches(this))

/** Leaving the affix out before सन् is a step of its own, recorded on the root [ids]. */
internal fun DerivationState.withoutAyadi(vararg ids: String): DerivationState = copy(terms = terms.map {
    if (it.kind == TermKind.DHATU && it.sourceDhatuId in ids) it.copy(establishedBySutras = it.establishedBySutras + AYADI_DECLINED) else it })
