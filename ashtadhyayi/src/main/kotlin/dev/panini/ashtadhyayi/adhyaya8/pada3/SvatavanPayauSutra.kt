package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.11 स्वतवान् पायौ: स्वतवाँः पायुरग्ने.
 */
object SvatavanPayauSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.11",
    text = "स्वतवान् पायौ",
    hindiExplanation = "पायु परे होने पर स्वतवान् के न् को रु होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830011,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = svatavanRutvaTarget(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.substituteFinalVarnaWithRutva(requireNotNull(svatavanRutvaTarget(context)).id, sutra),
        "8.3.11 substitutes रुँ for the न् of स्वतवान् before पायु.")
}
