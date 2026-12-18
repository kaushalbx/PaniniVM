package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.4.35 षात्पदान्तात्: a ष् that ends a pada does not reach the न of the next member: निष्पानम्, सर्पिष्पानम्.
 */
object ShatPadantatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.35",
    text = "षात्पदान्तात्",
    hindiExplanation = "पद के अन्त में स्थित ष् से परे न् को ण् नहीं होता, जैसे निष्पानम्, सर्पिष्पानम्।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840035,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? {
        if (DerivationalEnvironment.SAMASA_PURVAPADA !in state.context.environments) return null
        val sounded = state.terms.filter { it.varnas.isNotEmpty() }
        return (0 until sounded.lastIndex).firstNotNullOfOrNull { i ->
            val left = sounded[i]
            val right = sounded[i + 1]
            if (left.varnas.last() != Vyanjana.SSA) return@firstNotNullOfOrNull null
            reachedMemberNa(left, right)?.takeIf { sutra !in right.establishedBySutras }?.let { right to it }
        }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (term, index) = requireNotNull(site(context))
        return DerivationChange(context.retainTermVarna(term.id, index, Vyanjana.NA, sutra), "8.4.35: the न stays.")
    }
}
