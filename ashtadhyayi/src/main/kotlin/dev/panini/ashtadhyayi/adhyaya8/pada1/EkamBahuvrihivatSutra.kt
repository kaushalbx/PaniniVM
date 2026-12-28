package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.9 एकं बहुव्रीहिवत्: एक said twice is treated as a bahuvrīhi, so the first loses its ending and is as in the masculine: एकै॑कम्, एकै॑कया (Kāśikā). */
object EkamBahuvrihivatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.9",
    text = "एकं बहुव्रीहिवत्",
    hindiExplanation = "द्विरुक्त एक को बहुव्रीहि के समान कार्य होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810009,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.context.dvirvacana?.stem == "एक" && context.terms.any { it.id == PARA } && sutra !in context.appliedSutras

    override fun apply(context: DerivationState) = DerivationChange(context.purvaAsStem(sutra), "8.1.9: the first एक stands as its stem, as in a bahuvrīhi.")
}
