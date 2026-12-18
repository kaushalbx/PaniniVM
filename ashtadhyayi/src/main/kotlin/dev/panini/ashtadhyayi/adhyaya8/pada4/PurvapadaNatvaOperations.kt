package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/** A compound boundary whose right member begins with वन (वनम्, वने…), and the left member before it. */
internal fun vanaBoundary(state: DerivationState, accept: (DerivationTerm) -> Boolean): DerivationTerm? {
    if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (right.varnas.take(3) == listOf(Vyanjana.VA, Svara.A, Vyanjana.NA) && accept(left)) return right
    }
    return null
}

internal fun vanaNatva(state: DerivationState, right: DerivationTerm, sutra: String, why: String) =
    DerivationChange(state.replaceTermVarna(right.id, 2, listOf(Vyanjana.NNA), sutra), "$sutra: ण् for the न् of वन $why.")

/**
 * Across a compound boundary, the न् of the right member that a र्, ष् or ऋ-vowel of the left member reaches with
 * only the interveners of 8.4.2 (अट्, कु, पु, आङ्, नुम्) between. A pada-final न् is excluded (8.4.37).
 */
internal fun crossMemberNa(state: DerivationState, left: DerivationTerm, right: DerivationTerm): Int? =
    // 8.4.35 षात्पदान्तात्: a ष् that ends the left member does not reach the next member's न् (निष्पानम्).
    if (left.varnas.lastOrNull() == Vyanjana.SSA) null else reachedMemberNa(left, right)

/** [crossMemberNa] before 8.4.35 is consulted. */
internal fun reachedMemberNa(left: DerivationTerm, right: DerivationTerm): Int? {
    val triggers = setOf(Vyanjana.RA, Vyanjana.SSA, Svara.R, Svara.RR)
    val trigger = left.varnas.indexOfLast { it in triggers }.takeIf { it >= 0 } ?: return null
    fun passable(v: Varna) = passesNatva(v)
    if (!left.varnas.drop(trigger + 1).all(::passable)) return null
    val target = right.varnas.indexOfFirst { !passable(it) }
    if (target < 0 || right.varnas[target] != Vyanjana.NA || target == right.varnas.lastIndex) return null
    return target
}

/** The first compound boundary passing [accept], with the न् of its right member that the left member reaches. */
internal fun memberNatvaSite(state: DerivationState, needs: DerivationalEnvironment?, accept: (DerivationTerm, DerivationTerm) -> Boolean): Pair<DerivationTerm, Int>? {
    if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
    if (needs != null && needs !in state.context.environments) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (!accept(left, right)) continue
        val na = crossMemberNa(state, left, right) ?: continue
        return right to na
    }
    return null
}

internal fun memberNatva(state: DerivationState, site: Pair<DerivationTerm, Int>, sutra: String, why: String) =
    DerivationChange(state.replaceTermVarna(site.first.id, site.second, listOf(Vyanjana.NNA), sutra),
        "$sutra: ण् for the न् of ${site.first.surface} $why.")

/** The sounds 8.4.2 lets stand between र्/ष् and न्: vowels, ह् य् व् र्, कु, पु, and the anusvāra. */
internal fun passesNatva(v: Varna) = v is Svara || v in setOf(Vyanjana.HA, Vyanjana.YA, Vyanjana.VA, Vyanjana.RA) ||
    v in kavarga || v in setOf(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA) || v == Ayogavaha.ANUSVARA

internal val panVarnas = "पान्".toVarnas()

internal fun List<Varna>.startsWithSounds(prefix: List<Varna>) = size > prefix.size && subList(0, prefix.size) == prefix

internal val kavarga = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA)

/** Vārttika on 8.4.11 (युवादीनां प्रतिषेधः): आर्ययूना, क्षत्रिययूना, प्रपक्वानि, दीर्घाह्नी keep न्. */
internal val yuvadi = listOf("यू", "युव", "पक्व", "अह्न", "अहन्").map { it.toVarnas() }

/**
 * The site of 8.4.11–8.4.13: across a compound boundary, a न् of the right member that the left member's र्, ष् or
 * ऋ reaches, standing at the end of the stem (prātipadikānta or नुम्) or in the sup ending. Needs the right
 * member's [DerivationTerm.completedStem]; returns the member, the न् and the stem.
 */
internal fun stemEndingNa(state: DerivationState): Triple<DerivationTerm, Int, List<Varna>>? {
    if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        val stem = right.completedStem ?: continue
        // A stem-final vowel may have merged with the ending (वाप + इन → वापेन).
        if (stem.isEmpty() || right.varnas.size < stem.size || right.varnas.take(stem.size - 1) != stem.dropLast(1)) continue
        if (yuvadi.any { right.varnas.take(it.size) == it }) continue
        val na = crossMemberNa(state, left, right) ?: continue
        if (na == stem.size - 1 || na >= stem.size) return Triple(right, na, stem)
    }
    return null
}

internal fun stemEndingNatva(state: DerivationState, site: Triple<DerivationTerm, Int, List<Varna>>, sutra: String, why: String) =
    DerivationChange(state.replaceTermVarna(site.first.id, site.second, listOf(Vyanjana.NNA), sutra),
        "$sutra: ण् for the न् of ${site.first.surface} $why.")

internal fun ekac(stem: List<Varna>) = stem.count { it is Svara } == 1
