package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.57 गोः पादान्ते: विद्मा हि त्वा गोपतिं शूर गोनाम्; within the quarter गवां गोत्रम्, and sometimes at its end too: विराजं गोपतिं गवाम्. */
object GohPadanteSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.57", text = "गोः पादान्ते",
    hindiExplanation = "ऋचा के पाद के अन्त में गो से पर आम् को नुट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710057,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.78"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) -> !sup.itProcessingPending && stem.upadesha == "गो" && sup.sourceSupAffix == SupAffix.AM_6 && sup.varnas == listOf(Svara.AA, Vyanjana.MA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.RK_PADANTA) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, 0, listOf(Vyanjana.NA, Svara.AA), sutra), "7.1.57 adds नुट् to आम् after गो.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.57 declined.", applied = false))
}
