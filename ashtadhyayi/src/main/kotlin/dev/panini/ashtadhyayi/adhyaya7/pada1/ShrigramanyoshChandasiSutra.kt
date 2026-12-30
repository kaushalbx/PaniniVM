package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.56 श्रीग्रामण्योश्छन्दसि: श्रीणामुदारो धरुणो रयीणाम्; अपि तत्र सूतग्रामणीनाम्. */
object ShrigramanyoshChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.56", text = "श्रीग्रामण्योश्छन्दसि",
    hindiExplanation = "वेद में श्री, ग्रामणी से पर आम् को नुट् होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, optional = false, kramaValue = 710056,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.77", "6.4.82"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) -> !sup.itProcessingPending && (stem.upadesha == "श्री" || stem.upadesha.endsWith("ग्रामणी")) && sup.sourceSupAffix == SupAffix.AM_6 && sup.varnas == listOf(Svara.AA, Vyanjana.MA) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, 0, listOf(Vyanjana.NA, Svara.AA), sutra), "7.1.56 adds नुट् to आम्.")
}
