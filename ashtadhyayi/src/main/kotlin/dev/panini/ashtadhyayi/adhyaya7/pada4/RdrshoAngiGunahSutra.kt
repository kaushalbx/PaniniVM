package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.16 ऋदृशोऽङि गुणः: अकरत्, असरत्, आरत्, अजरत्; अदर्शत् (Kāśikā).
 */
object RdrshoAngiGunahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.16",
    text = "ऋदृशोऽङि गुणः",
    hindiExplanation = "ऋकारान्त अङ्ग और दृश् को अङ् परे गुण होता है: असरत्, अदर्शत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740016,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun site(context: DerivationState): Pair<DerivationTerm, Int>? {
        val root = context.beforeAng() ?: return null
        if (root.varnas.last() in setOf(Svara.R, Svara.RR)) return root to root.varnas.lastIndex
        return (root to 1).takeIf { root.varnas == "दृश्".toVarnas() }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, at) = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarna(root.id, at, listOf(Svara.A, Vyanjana.RA), sutra), "7.4.16 gives guṇa before अङ्.")
    }
}
