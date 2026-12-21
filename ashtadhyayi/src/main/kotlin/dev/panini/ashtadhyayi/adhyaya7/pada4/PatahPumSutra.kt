package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.19 पतः पुम्: अपप्तत्, अपप्तताम्, अपप्तन् (Kāśikā).
 */
object PatahPumSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.19",
    text = "पतः पुम्",
    hindiExplanation = "पत् को अङ् परे पुम् आगम होता है: अपप्तत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740019,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val named = "पत्".toVarnas()

    private fun root(context: DerivationState) = context.beforeAng()?.takeIf { it.varnas == named }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 1, listOf(Svara.A, Vyanjana.PA), emptyMap(), sutra), "7.4.19 adds पुम् after the अ of पत् before अङ्.")
    }
}
