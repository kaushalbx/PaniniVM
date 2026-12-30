package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.50 आज्जसेरसुक्: ब्राह्मणासः पितरः सोम्यासः; ये पूर्वासो य उपरासः. */
object AjjaserAsukSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.50", text = "आज्जसेरसुक्",
    hindiExplanation = "वेद में अवर्णान्त से पर जस् को असुक् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710050,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.17"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) -> !sup.itProcessingPending && stem.varnas.lastOrNull() in setOf(Svara.A, Svara.AA) && sup.sourceSupAffix == SupAffix.JAS && sup.varnas == listOf(Svara.A, Vyanjana.SA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.terms.last().let { context.replaceTermVarnaRange(it.id, 0, it.varnas.size, listOf(Svara.A, Vyanjana.SA, Svara.A, Vyanjana.SA), emptyMap(), sutra) }, "7.1.50 adds असुक् to जस्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.50 declined.", applied = false))
}
