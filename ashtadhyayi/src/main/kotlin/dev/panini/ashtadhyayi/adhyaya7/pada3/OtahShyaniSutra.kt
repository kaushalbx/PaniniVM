package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.71 ओतः श्यनि: निश्यति, अवच्छ्यति, अवद्यति, अवस्यति (Kāśikā).
 */
object OtahShyaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.71",
    text = "ओतः श्यनि",
    hindiExplanation = "ओकारान्त अङ्ग के ओकार का श्यन् परे लोप होता है: श्यति, स्यति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730071,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index)?.takeIf { it.varnas.lastOrNull() == Svara.O } ?: return null
        return root.takeIf { context.terms.getOrNull(index + 1)?.let { it.upadesha == "श्यन्" && !it.itProcessingPending } == true }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra), "7.3.71 drops the ओ of the root before श्यन्.")
    }
}
