package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.67 स्तम्भेः: after an इण्-final upasarga (8.3.65 उपसर्गात्) the स् of स्तम्भ् (स्तन्भुँ) becomes ष्, also
 * across the अट् augment (8.3.63). Kāśikā: अभिष्टभ्नाति, परिष्टभ्नाति, प्रतिष्टभ्नाति; अभ्यष्टभ्नात्.
 */
object StambhehSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.67",
    text = "स्तम्भेः",
    hindiExplanation = "इण्-अन्त उपसर्ग के बाद स्तम्भ् धातु के सकार को षकार होता है, जैसे अभिष्टभ्नाति।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830067,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    internal val roots = setOf("स्तन्भुँ")
    override fun matches(context: DerivationState) = context.rootInitialSaIndex(roots, throughAt = true) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(context.rootInitialSaIndex(roots, throughAt = true))
        return DerivationChange(context.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "8.3.67: the स् of स्तम्भ् becomes ष् after an इण्-final upasarga.")
    }
}
