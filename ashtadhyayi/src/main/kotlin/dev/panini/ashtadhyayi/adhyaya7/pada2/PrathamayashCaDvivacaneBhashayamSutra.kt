package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.88: before the dual of the first case, in ordinary speech (the Veda has युवम्): युवाम्, आवाम्.
 */
object PrathamayashCaDvivacaneBhashayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.88",
    text = "प्रथमायाश्च द्विवचने भाषायाम्",
    hindiExplanation = "भाषा में प्रथमा द्विवचन परे युष्मद् और अस्मद् के अन्त्य को आ आदेश होता है: युवाम्, आवाम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720088,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, suffix) = context.personalPronounBeforeSup() ?: return false
        return stem.varnas.lastOrNull() == Vyanjana.DA && stem.pendingBaseComposition == null && suffix.sourceSupAffix == SupAffix.AU &&
            !context.context.has(DerivationalEnvironment.CHANDAS)
    }

    override fun apply(context: DerivationState) = DerivationChange(context.pronounFinalAa(sutra), "7.2.88 puts आ for the last sound of the pronoun.")
}
