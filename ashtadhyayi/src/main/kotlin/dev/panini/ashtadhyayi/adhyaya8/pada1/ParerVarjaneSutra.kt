package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.5 परेर्वर्जने: परिपरि त्रिगर्तेभ्यो वृष्टो देवः. By a vārttika it is optional outside a compound (Kāśikā). */
object ParerVarjaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.5",
    text = "परेर्वर्जने",
    hindiExplanation = "वर्जन अर्थ में परि को द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = true,
    kramaValue = 810005,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.stem == "परि" && it.sense == DvirvacanaSense.VARJANA } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra), "8.1.5: ${context.terms.single().surface} is said twice.")
}
