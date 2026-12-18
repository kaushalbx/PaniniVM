package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.substituteFinalVarnaWithRutva
import dev.panini.derivation.term
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object PumahKhayyamPareSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.6",
    text = "पुमः खय्यम्परे",
    hindiExplanation = "अम्-पर खय् परे होने पर पुम् को रु होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830006,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = pumRutvaTarget(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(pumRutvaTarget(context))
        return DerivationChange(context.substituteFinalVarnaWithRutva(term.id, sutra),
            "8.3.6 substitutes रुँ for the म् of पुम् before khay followed by am.")
    }
}
