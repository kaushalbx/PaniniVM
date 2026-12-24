package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.3.53 भूतपूर्वे चरट्: चरट् after a word for what a thing formerly was: आढ्यचरः, one formerly rich. Its ट् gives the feminine ङीप्
 * (आढ्यचरी). The speaker asks for it by name ([Samjna.CARAT]); it is not read from the stem.
 */
object BhutapurveCaratSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.3.53",
    text = "भूतपूर्वे चरट्",
    hindiExplanation = "भूतपूर्व अर्थ में प्रातिपदिक से स्वार्थ में चरट् प्रत्यय होता है, जैसे आढ्यचरः।",
    type = SutraType.UTSARGA,
    chapter = 5,
    pada = 3,
    optional = false,
    kramaValue = 530053,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.samjnas.any { it.samjna == Samjna.CARAT } && context.terms.any { it.kind == TermKind.PRATIPADIKA } &&
            context.terms.none { it.kind == TermKind.PRATYAYA }

    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.copy(terms = context.terms + DerivationTerm("taddhita_carat", "चर", TermKind.PRATYAYA, upadesha = "चरट्",
            createdBySutra = sutra), stage = DerivationStage.FINAL),
        "$sutra adds चरट्.")
}
