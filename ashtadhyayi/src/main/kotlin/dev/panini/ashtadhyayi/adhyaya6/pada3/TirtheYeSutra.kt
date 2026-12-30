package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.3.87 तीर्थे ये: समान is स before तीर्थ when यत् follows: सतीर्थ्य. */
object TirtheYeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.87", text = "तीर्थे ये",
    hindiExplanation = "यत् परे तीर्थ शब्द के पूर्व समान को स होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630087,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148"),
), DerivationSutra {
    private fun stem(context: DerivationState) = context.newTaddhita()?.takeIf { (stem, affix) -> sutra !in context.appliedSutras && stem.surface == "समानतीर्थ" && affix.upadesha == "यत्" }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "सतीर्थ".toVarnas(), emptyMap(), sutra), "6.3.87 puts स for समान.")
    }
}
