package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.13 अकृच्छ्रे प्रियसुखयोरन्यतरस्याम्: without trouble: प्रियप्रियेण ददाति or प्रियेण ददाति (Kāśikā). */
object AkrcchrePriyasukhayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.13",
    text = "अकृच्छ्रे प्रियसुखयोरन्यतरस्याम्",
    hindiExplanation = "अकृच्छ्र में प्रिय, सुख को विकल्प से द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = true,
    kramaValue = 810013,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.stem in setOf("प्रिय", "सुख") && it.sense == DvirvacanaSense.AKRCCHRA } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra), "8.1.13: ${context.terms.single().surface} is said twice.")
}
