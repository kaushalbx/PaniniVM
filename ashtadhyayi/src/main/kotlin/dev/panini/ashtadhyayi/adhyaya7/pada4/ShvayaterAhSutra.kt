package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.18 श्वयतेरः: अश्वत्, अश्वताम्, अश्वन् (Kāśikā).
 */
object ShvayaterAhSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.18",
    text = "श्वयतेरः",
    hindiExplanation = "श्वि के अन्त्य को अङ् परे अकार आदेश होता है: अश्वत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740018,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val named = "श्वि".toVarnas()

    private fun root(context: DerivationState) = context.beforeAng()?.takeIf { it.varnas == named }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 2, 1, listOf(Svara.A), emptyMap(), sutra), "7.4.18 puts अ for the इ of श्वि before अङ्.")
    }
}
