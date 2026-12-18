package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 8.4.28 उपसर्गाद्बहुलम् — in the Veda, नस् after an upasarga's र्/ष् variously becomes णस्: प्र णो मुञ्चतम्. */
object UpasargadBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.28",
    text = "उपसर्गाद्बहुलम्",
    hindiExplanation = "वेद में उपसर्ग से परे नस् के न् को बहुल करके ण् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 4,
    optional = true,
    kramaValue = 840028,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): String? {
        if (!state.isChandas) return null
        return (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
            val left = state.terms[i]
            val right = state.terms[i + 1]
            val isUpasarga = state.samjnas.any { it.targetId == left.id && it.samjna == Samjna.UPASARGA }
            right.id.takeIf { isUpasarga && right.isNas() &&
                tailAfterTrigger(left)?.all(UpasargadAsamasePiSutra::intervenes) == true }
        }
    }
    override val appliesByDefault = false
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(
        DerivationChange(state.replaceTermVarna(requireNotNull(target(state)), 0, listOf(Vyanjana.NNA), sutra),
            "8.4.28: in the Veda, नस् after an upasarga becomes णस्."),
        DerivationChange(state, "8.4.28 declined.", applied = false))
}
