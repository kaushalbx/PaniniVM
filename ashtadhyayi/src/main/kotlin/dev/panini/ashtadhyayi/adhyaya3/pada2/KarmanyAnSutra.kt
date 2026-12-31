package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.core.Prayoga
import dev.panini.core.ItMarker

/**
 * 3.2.1 कर्मण्यण्: कुम्भकार, नगरकार, काण्डलाव.
 *
 * Vārttikas: `IkshiKshamibhyamCaVartika`, `ShiliKamiBhakshyacaribhyoNahVartika`.
 */
object KarmanyAnSutra : KrtAffixSutra(
    "3.2.1", "कर्मण्यण्",
    "कर्म उपपद होने पर धातु से अण् प्रत्यय होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अण्"), general = true,
) {
    override fun applies(it: KrtAsk) = it.karman

    override fun matches(context: DerivationState) = super.matches(context) || context.context.krtWords == null && context.context.requestedKrt.isEmpty() && taught(context)

    /** A state that names the affix itself, without the words of the speaker. */
    private fun taught(context: DerivationState): Boolean {
        if ("3.1.91" !in context.activeAdhikaras) return false

        // Match an agentive derivation with a root but no kṛt suffix yet.
        return HasMorphosyntax(prayoga = Prayoga.KARTARI).matches(context) &&
               context.terms.any { it.kind == TermKind.DHATU } &&
               context.allEffectiveTerms.none { it.kind == TermKind.PRATYAYA }
    }
}
