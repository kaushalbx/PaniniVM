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
 * 8.2.74 सिपि धातो रुर्वा: before a सिप् that 6.1.68 has dropped, a root's final स् becomes रुँ or द्: अचकाः,
 * अचकात्.
 */
object SipiDhatoRurVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.74",
    text = "सिपि धातो रुर्वा",
    hindiExplanation = "सिप् का लोप होने पर धातु के अन्तिम स् को विकल्प से रु होता है, नहीं तो द्, जैसे अचकाः या अचकात्।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820074,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
), DerivationSutra {
    override val hasAlternatives = true

    override fun matches(context: DerivationState) = context.sipiDhatoh() != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val root = requireNotNull(state.sipiDhatoh())
        return listOf(
            DerivationChange(state.substituteFinalVarnaWithRutva(root.id, sutra), "8.2.74: the root's final स् becomes रुँ."),
            DerivationChange(state.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.DA), sutra),
                "8.2.74: the root's final स् becomes द् (the other option)."),
        )
    }
}
