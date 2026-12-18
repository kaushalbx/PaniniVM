package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 5.4.18: द्वित्रिचतुर्भ्यः सुच्. An apavāda of 5.4.17 in its frequency sense: द्वि, त्रि and चतुर् take सुच्,
 * never कृत्वसुच्. The forms द्विः, त्रिः, चतुः are derived, not written in.
 */
object DvitrichaturbhyahSucSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.18",
    text = "द्वित्रिचतुर्भ्यः सुच्",
    hindiExplanation = "क्रियाभ्यावृत्तिगणन अर्थ में द्वि, त्रि तथा चतुर् से कृत्वसुच् के स्थान पर सुच् होता है (द्विः, त्रिः, चतुः)।",
    type = SutraType.APAVADA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540018,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.PRATYAYA_SELECTION,
    blocks = setOf("5.4.17"),
), DerivationSutra {
    private val stems = setOf("द्वि", "त्रि", "चतुर्")

    override fun matches(context: DerivationState): Boolean =
        context.requestsFrequency() && !context.hasSuc() && context.terms.lastOrNull()?.upadesha in stems

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        state = context.withSuc(sutra),
        explanation = "$text: ${context.terms.last().upadesha} takes सुच् in place of कृत्वसुच्.",
    )
}
