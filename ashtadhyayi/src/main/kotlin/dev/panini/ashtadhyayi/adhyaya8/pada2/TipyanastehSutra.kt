package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.substituteFinalVarnaWithRutva
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.73 तिप्यनस्तेः: before a तिप् that 6.1.68 has dropped, a root's final स् becomes द्, unless the root is अस्:
 * अचकात्, अशात्. It is the apavāda of 8.2.66 (आसीत् has its ईट्, so अस् never reaches it).
 */
object TipyanastehSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.73",
    text = "तिप्यनस्तेः",
    hindiExplanation = "तिप् का लोप होने पर अस् को छोड़कर धातु के अन्तिम स् को द् होता है, जैसे अचकात्।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820073,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.tipyanasteh() != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(context.tipyanasteh())
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DA), sutra),
            "8.2.73: the root's final स् becomes द्.")
    }
}
