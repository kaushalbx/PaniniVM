package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.44 तस्य तात्: गात्रं गात्रमस्यानूनं कृणुतात्, खनतात्, संसृजतात्, सूर्यं चक्षुर्गमयतात्. */
object TasyaTatSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.44", text = "तस्य तात्",
    hindiExplanation = "वेद में लोट् मध्यमपुरुष बहुवचन के त को तात् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710044,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LOT && context.terms.last().let { it.upadesha == "थ" && it.varnas == listOf(Vyanjana.TA, Svara.A) && "7.1.44" !in context.appliedSutras && "7.1.45" !in context.appliedSutras }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceWholeAffix(context.terms.last().id, "तात्".toVarnas(), sutra, WholeAffixDesignationPolicy.Consume), "7.1.44 puts तात् for त.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.44 declined.", applied = false))
}
