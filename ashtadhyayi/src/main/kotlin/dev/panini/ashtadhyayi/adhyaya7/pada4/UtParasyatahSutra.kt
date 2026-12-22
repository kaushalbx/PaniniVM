package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.88 उत्परस्यातः: in यङ् and यङ्लुक् the अ of चर् and फल् after their abhyāsa is उ: चञ्चूर्यते, पम्फुल्यते (Kāśikā).
 */
object UtParasyatahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.88",
    text = "उत्परस्यातः",
    hindiExplanation = "यङ् परे रहते चर् और फल् के अभ्यास से परे वाले अ को उ होता है: चञ्चूर्यते, पम्फुल्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740088,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        ?.takeIf { "7.4.87" in context.appliedSutras && it.sourceDhatuId in caraPhalIds && Svara.A in it.varnas }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.indexOf(Svara.A), listOf(Svara.U), sutra), "7.4.88 puts उ for the अ of ${root.surface} after the abhyāsa.")
    }
}
