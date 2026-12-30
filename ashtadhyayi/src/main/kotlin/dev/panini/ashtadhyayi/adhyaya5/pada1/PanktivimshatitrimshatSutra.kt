package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.1.59 पङ्क्तिविंशतित्रिंशच्चत्वारिंशत्पञ्चाशत्षष्टिसप्तत्यशीतिनवतिशतम्: the tens, given ready-made in the sense "so many tens are its measure": विंशति is two of them.
 * The stems and affixes are the Kāśikā's. The affixes keep every sound, and the stem is no pada (अपदत्वं च): षष्टि.
 */
object PanktivimshatitrimshatSutra : TaddhitaAffixSutra(
    "5.1.59", "पङ्क्तिविंशतित्रिंशच्चत्वारिंशत्पञ्चाशत्षष्टिसप्तत्यशीतिनवतिशतम्",
    "पङ्क्ति, विंशति आदि शब्द निपातन से सिद्ध होते हैं।",
    setOf(DerivationalMeaning.ASYA_PARIMANA), listOf("ति"), blocks = setOf("5.1.22", "5.1.58", "5.1.60", "5.1.57"),
), StandingNishedha {
    private val tens = mapOf("द्वि" to ("विन्" to "शति"), "त्रि" to ("त्रिन्" to "शत्"), "चतुर्" to ("चत्वारिन्" to "शत्"), "पञ्चन्" to ("पञ्चा" to "शत्"), "षष्" to ("षष्" to "ति"),
        "सप्तन्" to ("सप्त" to "ति"), "अष्टन्" to ("अशी" to "ति"), "नवन्" to ("नव" to "ति"), "दशन्" to ("श" to "त"))

    private fun made(stem: DerivationTerm, state: DerivationState) = if (state.says(DerivationalEnvironment.DASHAT)) tens[stem.surface]
        else if (stem.isIn("पञ्चन्") && state.says(DerivationalEnvironment.CHANDONAMA)) "पञ्च्" to "ति" else null

    override fun applies(stem: DerivationTerm, state: DerivationState) = made(stem, state) != null

    private fun given(state: DerivationState) = state.newTaddhita()?.second?.createdBySutra == number

    /** It holds as long as the affix stands, to keep the stem from being a pada. */
    override fun matches(context: DerivationState) = super.matches(context) || given(context)

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        if (given(state)) return listOf(DerivationChange(state, "5.1.59: the stem is no pada."))
        val stem = state.terms.single()
        val (base, affix) = requireNotNull(made(stem, state))
        val term = DerivationTerm("taddhita", affix, TermKind.PRATYAYA, upadesha = affix, createdBySutra = number)
        return listOf(DerivationChange(state.addTerm(term).let { if (stem.varnas == base.toVarnas()) it else it.stemBecomes(stem, base) }.blockSutra("1.4.17", number).withSamjnas(setOf(SamjnaAssignment(term.id, Samjna.TADDHITA))).copy(stage = DerivationStage.PRATYAYA_SELECTED),
            "5.1.59 gives $base + $affix for ${stem.surface}."))
    }
}
