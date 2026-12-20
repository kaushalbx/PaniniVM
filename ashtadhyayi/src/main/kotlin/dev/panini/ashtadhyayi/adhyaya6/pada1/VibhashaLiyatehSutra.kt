package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.51 विभाषा लीयतेः: लीङ् (दिवादि) and ली (क्र्यादि) optionally take आ in the same place: विलाता, विलाय, beside विलेता, विलीय
 * (Kāśikā).
 */
object VibhashaLiyatehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.51",
    text = "विभाषा लीयतेः",
    hindiExplanation = "ली को ल्यप् तथा एच् के विषय में विकल्प से आकार होता है: विलाता, विलेता।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610051,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState) = context.rootForAdesha("04.0034", "09.0036")
        ?.takeIf { sutra !in context.appliedSutras && it.varnas.lastOrNull() != Svara.AA && MinatiMinotiDingamLyapiCaSutra.ecVishaya(context) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra), "6.1.51 gives ${root.surface} a final आ.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.51 declined: ली keeps its ई.", applied = false))
}
