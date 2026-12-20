package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.139 गतिकारकोपपदात् कृत्: after a gati, a kāraka or an upapada the kṛt word keeps its own accent: प्र॒कार॑कः, प्र॒हर॑णम्, दु॒ष्करः॑ (Kāśikā).
 */
object GatikarakopapadatKrtSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.139",
    text = "गतिकारकोपपदात् कृत्",
    hindiExplanation = "गति, कारक और उपपद से परे कृदन्त उत्तरपद अपना स्वर रखता है: प्रकारकः, प्रहरणम्।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620139,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState) = SvaraMark.GATI_KRT in context.context.svaraStep?.marks.orEmpty()

    // The accent already placed stays where it is.
    override fun apply(context: DerivationState) = DerivationChange(context, "6.2.139 leaves ${context.context.svaraStep?.name} anudātta.")
}
