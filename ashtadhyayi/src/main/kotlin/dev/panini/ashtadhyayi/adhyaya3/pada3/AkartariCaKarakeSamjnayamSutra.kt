package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.19 अकर्तरि च कारके संज्ञायाम्: प्रास, प्रसेव, आहार. */
object AkartariCaKarakeSamjnayamSutra : KrtAffixSutra(
    "3.3.19", "अकर्तरि च कारके संज्ञायाम्",
    "कर्ता से भिन्न कारक में संज्ञा होने पर घञ् होता है।",
    senses = setOf(DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), general = true,
) {
    override fun applies(it: KrtAsk) = it.upapada == null

    override fun matches(context: DerivationState) = super.matches(context) ||
        context.context.krtWords == null && context.terms.any { it.kind == TermKind.DHATU } && context.context.requestedKrt.isEmpty() && context.allEffectiveTerms.none { it.id == "krt" || it.upadesha == "घञ्" }
}
