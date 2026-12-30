package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.3.88 विभाषोदरे: before उदर it is a choice: सोदर्य or समानोदर्य. */
object VibhashodareSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.88", text = "विभाषोदरे",
    hindiExplanation = "यत् परे उदर शब्द के पूर्व समान को विकल्प से स होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 3, optional = true, kramaValue = 630088,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.148"),
), DerivationSutra {
    private fun stem(context: DerivationState) = context.newTaddhita()?.takeIf { (stem, affix) -> sutra !in context.appliedSutras && stem.surface == "समानोदर" && affix.upadesha == "यत्" }?.first

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(stem(context))
        return DerivationChange(context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, "सोदर".toVarnas(), emptyMap(), sutra), "6.3.88 puts स for समान.")
    }

    override fun applyAll(state: DerivationState) = listOf(DerivationChange(state, "6.3.88 declined: समान stays.", applied = false), apply(state))
}
