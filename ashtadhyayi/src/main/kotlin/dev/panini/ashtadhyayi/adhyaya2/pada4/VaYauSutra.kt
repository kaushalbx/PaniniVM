package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.57 वा यौ: before ल्युट् अज् gives वी by choice: प्रवयणम्, प्राजनम्. */
object VaYauSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.57", text = "वा यौ",
    hindiExplanation = "यु (ल्युट्) परे अज् को विकल्प से वी होता है।",
    type = SutraType.VIBHASHA, chapter = 2, pada = 4, optional = true, kramaValue = 240057,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    // The root is changed before उपसर्ग and root are joined: प्रवयण, not प्राजन alone.
    blocks = setOf("2.4.56", "6.1.77", "6.1.87", "6.1.101"),
), DerivationSutra {
    private fun root(context: DerivationState) = context.rootForAdesha("01.0262")?.takeIf {
        sutra !in context.appliedSutras && "ल्युट्" in context.effectiveContext.requestedKrt }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceRootWith(requireNotNull(root(context)), "02.0043", sutra), "2.4.57 replaces अज् with वी.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state.retaining(sutra), "2.4.57 declined: अज् stays."))
}
