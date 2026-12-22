package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.22 अयङ् यि क्ङिति (with शीङः of 7.4.21): before a य-initial kit or ṅit affix the ई of शीङ् becomes अय्: शय्यते, शाशय्यते,
 * प्रशय्य; but शिश्ये, where ए follows, and शेयम्, where यत् is neither (Kāśikā). By its ङ् अयङ् replaces the last sound (1.1.53).
 */
object AyangYiKngitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.22",
    text = "अयङ् यि क्ङिति",
    hindiExplanation = "यकारादि कित्-ङित् प्रत्यय परे रहते शीङ् के ई को अय् आदेश होता है: शय्यते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740022,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.varnas != listOf(Vyanjana.SHA, Svara.II) || root.upadesha !in setOf("शीङ्", "शी")) return null
        val following = context.followingAffix(root) ?: return null
        return root.takeIf { !following.affix.itProcessingPending && following.firstVarna == Vyanjana.YA && context.isKngit(following.affix) }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.A, Vyanjana.YA), sutra), "7.4.22 replaces the ई of शी with अय्.")
    }
}
