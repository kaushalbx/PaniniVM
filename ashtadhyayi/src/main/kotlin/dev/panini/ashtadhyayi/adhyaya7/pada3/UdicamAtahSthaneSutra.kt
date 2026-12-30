package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.46 उदीचामातः स्थाने यकपूर्वायाः: इभ्यका, इभ्यिका; क्षत्रियका, क्षत्रियिका; चटकका, चटकिका; मूषिकका, मूषिकिका. */
object UdicamAtahSthaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.46", text = "उदीचामातः स्थाने यकपूर्वायाः",
    hindiExplanation = "उदीच्य आचार्यों के मत में य्, क् से पर आ के स्थान में हुए अ को इ नहीं होता।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 3, optional = true, kramaValue = 730046,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, stage = SutraStage.ANGAKARYA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.44"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && PratyayasthatKatPurvasyaSutra.stem(context)?.let { context.says(DerivationalEnvironment.AT_STHANIKA) && it.varnas[it.varnas.size - 4] in setOf(Vyanjana.YA, Vyanjana.KA) } == true

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra).blockSutra("7.3.44", number), "7.3.46 keeps away the इ of 7.3.44.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.3.46 declined.", applied = false))
}
