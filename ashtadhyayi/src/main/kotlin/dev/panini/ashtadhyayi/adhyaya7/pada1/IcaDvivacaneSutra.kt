package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.77 ई च द्विवचने: अक्षी ते इन्द्र पिङ्गले; अक्षीभ्यां ते नासिकाभ्याम्. */
object IcaDvivacaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.77", text = "ई च द्विवचने",
    hindiExplanation = "वेद में द्विवचन परे अस्थि आदि को ई होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710077,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.73", "7.1.75"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.vacana == Vacana.DVIVACANA && context.terms.last().let { it.sourceSupAffix != null && (it.varnas.firstOrNull() in setOf(Svara.II, Svara.AU, Vyanjana.BHA)) } && AsthidadhisakthyaksnamAnangUdattahSutra.named(context)?.varnas?.last() == Svara.I

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(AsthidadhisakthyaksnamAnangUdattahSutra.named(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.II), sutra) }, "7.1.77 puts ई for the last vowel before the dual.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.77 declined.", applied = false))
}
