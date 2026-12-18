package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object SoPadadauSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.38",
    text = "सोऽपदादौ",
    hindiExplanation = "पद के आदि में न होने वाले कवर्ग-पवर्ग (पाश, कल्प, क, काम्य) परे विसर्ग को सकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830038,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.34", "8.3.37"),
), DerivationSutra {
    private fun target(state: DerivationState) = state.visargaBeforeApadadiKupu()?.takeIf { !state.afterIn(it) }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.replaceVisarga(left, Vyanjana.SA, sutra),
            "8.3.38 replaces the visarga of ${left.surface} with स् before a non-initial ku/pu.")
    }
}
