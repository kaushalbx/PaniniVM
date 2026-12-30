package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.3 आतोऽनुपसर्गे कः: गोद, कम्बलद, पार्ष्णित्र. */
object AtoAnupasargeKahSutra : KrtAffixSutra(
    "3.2.3", "आतोऽनुपसर्गे कः",
    "उपसर्ग-रहित आकारान्त धातु से कर्म उपपद रहते क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.pres.isEmpty() && it.endsInA

    override fun matches(context: DerivationState) = super.matches(context) || context.context.krtWords == null && context.context.requestedKrt.isEmpty() && taught(context)

    /** A state that names the affix itself, without the words of the speaker. */
    private fun taught(context: DerivationState): Boolean =
        context.terms.any { it.kind == TermKind.DHATU } && context.allEffectiveTerms.none { it.id == "krt" || it.upadesha == "क" }
}
