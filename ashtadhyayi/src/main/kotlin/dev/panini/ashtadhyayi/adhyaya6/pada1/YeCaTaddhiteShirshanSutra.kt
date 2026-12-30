package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.61 ये च तद्धिते: शिरस् is शीर्षन् before a taddhita in य्, and may be so when it is said of the hair: शीर्षण्यः, शीर्षण्याः केशाः, शिरस्याः केशाः. */
object YeCaTaddhiteShirshanSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.61", text = "ये च तद्धिते",
    hindiExplanation = "यकारादि तद्धित परे शिरस् को शीर्षन् होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = true, kramaValue = 610061,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun stem(context: DerivationState) = context.taddhitaJunction()?.takeIf { it.stem.varnas == "शिरस्".toVarnas() && it.affix.varnas.firstOrNull() == Vyanjana.YA }?.stem

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = if (state.says(DerivationalEnvironment.KESHA)) listOf(apply(state), DerivationChange(state, "वा केशेषु: शिरस् stays.", applied = false)) else listOf(apply(state))

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && stem(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(stem(context)).let { context.replaceTermVarnaRange(it.id, 0, it.varnas.size, "शीर्षन्".toVarnas(), emptyMap(), sutra) }, "6.1.61 puts शीर्षन् for शिरस् before a taddhita in य्.")
}
