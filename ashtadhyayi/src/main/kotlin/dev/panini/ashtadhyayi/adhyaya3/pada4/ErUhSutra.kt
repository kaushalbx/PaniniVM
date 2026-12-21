package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.Lakara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.Varna
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 3.4.86: er uḥ. Replaces loṭ तिप् with तु. */
object ErUhSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.86",
    text = "एरुः",
    hindiExplanation = "लोट् के तिप् के स्थान पर तु आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 4,
    optional = false,
    kramaValue = 340086,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private const val sourceEnding = "तिप्"
    private val replacement: List<Varna> = listOf(Vyanjana.TA, Svara.U)

    // एरुः: उ replaces the इ of the ending (1.1.52 अलोऽन्त्यस्य), so an augment already in it stays: ब्रवीतु.
    override fun matches(context: DerivationState): Boolean {
        val affix = context.terms.lastOrNull() ?: return false
        // 7.1.35 has put तातङ् in place of the तु: जीवतात्.
        if ("7.1.35" in context.appliedSutras) return false
        return (context.stage == DerivationStage.PADA_FORMED && affix.varnas.lastOrNull() != Svara.U ||
            context.stage == DerivationStage.IT_PROCESSED && affix.varnas == replacement) &&
            context.effectiveContext.rupa.lakara == Lakara.LOT &&
            affix.upadesha == sourceEnding
    }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        return DerivationChange(
            (if (affix.varnas.lastOrNull() == Svara.I && affix.varnas.size > 2)
                context.replaceTermVarna(affix.id, affix.varnas.lastIndex, listOf(Svara.U), sutra)
            else context.replaceWholeAffix(affix.id, replacement, sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume)
                ).copy(stage = DerivationStage.PADA_FORMED),
            "3.4.86 replaces the इ of तिप् with उ in loṭ.",
        )
    }
}
