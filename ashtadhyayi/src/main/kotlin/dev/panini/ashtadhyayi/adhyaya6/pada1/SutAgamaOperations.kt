package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.core.Lakara
import dev.panini.derivation.ABHYASA_ORIGIN
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** The sūtras that add सुट् before कृ (6.1.136–6.1.139) and कॄ (6.1.140–6.1.142); 8.3.5, 8.3.70 and 8.3.71 read this list. */
val sutAgamaSutras = setOf("6.1.136", "6.1.137", "6.1.138", "6.1.139", "6.1.140", "6.1.141", "6.1.142")

private val karoti = setOf("डुकृञ्")

/** कॄ विक्षेपे (किरति), the root of 6.1.140–6.1.142. */
private val kirati = setOf("कॄ")

/** What a sūtra of 6.1.137–6.1.142 names: the upasargas, the sense and the root. */
private class SutVidhi(val upasargas: Set<String>, val sense: DerivationalEnvironment, val roots: Set<String>)

private val vidhis = mapOf(
    "6.1.137" to SutVidhi(setOf("सम्", "परि", "उप"), DerivationalEnvironment.BHUSHANA, karoti),
    "6.1.138" to SutVidhi(setOf("सम्", "परि", "उप"), DerivationalEnvironment.SAMAVAYA, karoti),
    "6.1.139" to SutVidhi(setOf("उप"), DerivationalEnvironment.PRATIYATNA_VAIKRTA_VAKYADHYAHARA, karoti),
    "6.1.140" to SutVidhi(setOf("उप"), DerivationalEnvironment.LAVANA, kirati),
    "6.1.141" to SutVidhi(setOf("उप", "प्रति"), DerivationalEnvironment.HIMSA, kirati),
    "6.1.142" to SutVidhi(setOf("अप"), DerivationalEnvironment.CATUSHPAD_SHAKUNI_ALEKHANA, kirati),
)

/** Where सुट् goes: before the क् at [index] of [verb] (6.1.135 सुट् कात्पूर्वः). */
internal class SutSite(val verb: DerivationTerm, val index: Int)

/** The form of कृ or कॄ directly after an upasarga where [sutra] (6.1.137–6.1.142) adds सुट्; none once it is added. */
internal fun sutSite(state: DerivationState, sutra: String): SutSite? = site(state, vidhis.getValue(sutra)) { 0 }

/** 6.1.136: the same places with अट् or the abhyāsa between the upasarga and the क्. */
internal fun sutSiteAcross(state: DerivationState): SutSite? = vidhis.values.firstNotNullOfOrNull { site(state, it, ::lengthBeforeRoot) }

private fun site(state: DerivationState, vidhi: SutVidhi, lengthBefore: (DerivationTerm) -> Int?): SutSite? {
    if (vidhi.sense !in state.context.environments || state.appliedSutras.any { it in sutAgamaSutras }) return null
    for (index in 0 until state.terms.lastIndex) {
        val prefix = state.terms[index]
        val verb = state.terms[index + 1]
        if (state.samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA } || prefix.upadesha !in vidhi.upasargas) continue
        if (verb.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } !in vidhi.roots) continue
        val before = lengthBefore(verb) ?: continue
        if (verb.varnas.getOrNull(before) == Vyanjana.KA) return SutSite(verb, before)
    }
    return null
}

private val atLakaras = setOf(Lakara.LANG, Lakara.LUNG, Lakara.LRNG)

/**
 * How many sounds the अट् or the abhyāsa takes at the start of a finished form, by the form's own lakāra or the marks of
 * its derivation; null when it has neither. A लिट् of कृ derived without सुट् (चक्रतुः, चकर्थ) is not the form said with it
 * (संचस्करतुः, संचस्करिथ), so it takes none here.
 */
private fun lengthBeforeRoot(verb: DerivationTerm): Int? {
    val abhyasa = if (verb.completedPadaOrigins.size != verb.varnas.size) 0 else verb.completedPadaOrigins.takeWhile { ABHYASA_ORIGIN in it }.size
    val lakara = verb.formedPadaRupa?.lakara
    if (abhyasa == 0) return 1.takeIf { lakara in atLakaras && verb.varnas.first() == Svara.A }
    val root = verb.varnas.drop(abhyasa)
    val withoutSut = lakara == Lakara.LIT && (root.getOrNull(1) !in setOf(Svara.A, Svara.AA) ||
        root.getOrNull(2) == Vyanjana.RA && root.getOrNull(3) is Vyanjana)
    return abhyasa.takeUnless { withoutSut }
}

internal fun addSut(state: DerivationState, site: SutSite, sutra: String) =
    DerivationChange(state.insertTermVarnas(site.verb.id, site.index, listOf(Vyanjana.SA), sutra),
        "$sutra adds the augment सुट् before the क् of ${site.verb.surface} (6.1.135 सुट् कात्पूर्वः).")
