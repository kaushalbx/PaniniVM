package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.term
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * Vārttika संपुंकानां सो वक्तव्यः (on 8.3.5): the visarga that the रु of सम्, पुम् and कान् became is
 * replaced by स्, not by the ᳵ/ᳶ of 8.3.37: पुंस्कोकिलः, कांस्कान्. It acts on the visarga of 8.3.15, so it
 * is ordered with 8.3.34 (the स् of visarga), not at 8.3.5, in the Tripādī sequence.
 */
object SampumkanamSoVaktavyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.5-v1",
    text = "संपुंकानां सो वक्तव्यः",
    hindiExplanation = "सम्, पुम्, कान् के रु से बने विसर्ग को सकार होता है (वार्त्तिक)।",
    type = SutraType.APAVADA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830034,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.34", "8.3.35", "8.3.36", "8.3.37", "8.3.48"),
), DerivationSutra {
    private val sources = setOf("8.3.5", "8.3.6", "8.3.12")
    private fun target(state: DerivationState) = state.terms.dropLast(1).firstOrNull { term ->
        term.varnas.lastOrNull() == Ayogavaha.VISARGA &&
            state.substitutions.any { it.targetId == term.id && it.sutra in sources }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Vyanjana.SA), sutra),
            "संपुंकानां सो वक्तव्यः replaces the visarga of ${term.surface} with स्.")
    }
}
