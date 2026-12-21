package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.35 शा हौ: अनुशाधि, प्रशाधि (Kāśikā). The शा is asiddha for 6.4.101 (6.4.22), so हि is धि.
 */
object ShaHauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.35",
    text = "शा हौ",
    hindiExplanation = "शास् को हि परे शा आदेश होता है: अनुशाधि।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640035,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LOT || "3.4.87" !in context.appliedSutras || "2.4.72" !in context.appliedSutras) return null
        return context.terms.firstOrNull { it.sourceDhatuId == "02.0070" }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        val replaced = context.replaceTermVarnaRange(root.id, 0, root.varnas.size, "शा".toVarnas(), emptyMap(), sutra)
        val ending = replaced.terms.last()
        return DerivationChange(if (ending.varnas.first() == Vyanjana.HA) replaced.replaceTermVarna(ending.id, 0, listOf(Vyanjana.DHA), "6.4.101") else replaced,
            "6.4.35 puts शा for शास् before हि.")
    }
}
