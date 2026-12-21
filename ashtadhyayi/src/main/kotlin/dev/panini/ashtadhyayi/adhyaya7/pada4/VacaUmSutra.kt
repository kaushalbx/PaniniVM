package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.20 वच उम्: अवोचत्, अवोचताम्, अवोचन् (Kāśikā). The उ after the अ of वच् gives ओ (6.1.87).
 */
object VacaUmSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.20",
    text = "वच उम्",
    hindiExplanation = "वच् को अङ् परे उम् आगम होता है: अवोचत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740020,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val named = "वच्".toVarnas()

    private fun root(context: DerivationState) = context.beforeAng()?.takeIf { it.varnas == named }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 1, listOf(Svara.O), emptyMap(), sutra), "7.4.20 adds उम् after the अ of वच् before अङ्, and 6.1.87 joins the two.")
    }
}
