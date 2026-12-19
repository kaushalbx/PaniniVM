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
 * 8.2.75 दश्च: before a सिप् that 6.1.68 has dropped, a root's final द् optionally becomes रुँ: अभिनः, अभिनत्.
 */
object DashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.75",
    text = "दश्च",
    hindiExplanation = "सिप् का लोप होने पर धातु के अन्तिम द् को भी विकल्प से रु होता है, जैसे अभिनः या अभिनत्।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820075,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.RUTVA,
), DerivationSutra {
    // An option the speaker may take; the default form keeps the sound (अभिनत्, गिरति), as for 8.4.46–8.4.47.
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.tipSipFinal()?.takeIf { !it.tip && it.root.varnas.last() == Vyanjana.DA &&
        sutra !in context.appliedSutras }?.root

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context))
        return DerivationChange(context.substituteFinalVarnaWithRutva(root.id, sutra), "8.2.75: the root's final द् becomes रुँ.")
    }
}
