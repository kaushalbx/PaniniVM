package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.78 अणिञोरनार्षयोर्गुरूपोत्तमयोः ष्यङ् गोत्रे: ष्यङ् stands for the अण् or इञ् of a गोत्र that is not a seer's, where the vowel before the last is heavy: कारीषगन्ध्या, वाराह्या (चाप् by 4.1.74). */
object AninorAnarshayohSutra : StriAffixSutra(
    "4.1.78", "अणिञोरनार्षयोर्गुरूपोत्तमयोः ष्यङ् गोत्रे",
    "गोत्र के अनार्ष अण् और इञ् को स्त्रीत्व में ष्यङ् आदेश होता है, यदि उपोत्तम गुरु हो।",
    "ष्यङ्", blocks = setOf("4.1.4", "4.1.15", "4.1.63", "4.1.65"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.madeWith("अण्", "इञ्") && state.says(DerivationalEnvironment.GOTRA) && !state.says(DerivationalEnvironment.RSHI) && !DaivayajniSutra.teaches(stem, state) && heavyBeforeLast(stem)

    /** The word has three vowels or more, and the last but one is long or has two consonants after it. */
    private fun heavyBeforeLast(stem: DerivationTerm): Boolean {
        val vowels = stem.varnas.indices.filter { stem.varnas[it] is Svara }
        if (vowels.size < 3) return false
        val at = vowels[vowels.size - 2]
        return (stem.varnas[at] as Svara) !in setOf(Svara.A, Svara.I, Svara.U, Svara.R) || vowels.last() - at > 2
    }

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.stemBecomes(stem, stem.varnas.dropLast(1))
}
