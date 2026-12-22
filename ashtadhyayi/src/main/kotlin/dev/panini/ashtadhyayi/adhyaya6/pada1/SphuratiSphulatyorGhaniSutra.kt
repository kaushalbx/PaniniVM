package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.47 स्फुरतिस्फुलत्योर्घञि: before घञ् the एच् of स्फुर् and स्फुल् becomes आ: विस्फारः, विस्फालः.
 */
object SphuratiSphulatyorGhaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.47",
    text = "स्फुरतिस्फुलत्योर्घञि",
    hindiExplanation = "स्फुर् और स्फुल् के एच् को घञ् परे आ होता है: विस्फारः, विस्फालः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610047,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) -> root.kind == TermKind.DHATU && affix.matchesAffix(KrtAffix.GHAN) &&
        root.varnas.getOrNull(root.varnas.lastIndex - 1) == Svara.O && root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } in setOf("स्फुरँ", "स्फुलँ") }?.first

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.AA), sutra), "6.1.47 replaces the ओ of ${root.surface} with आ before घञ्.")
    }
}
