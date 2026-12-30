package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.40 अमो मश्: वधीं वृत्रम्, क्रमीं वृक्षस्य शाखाम्: the म् is अपृक्त, so 7.3.96 gives ईट्. */
object AmoMashSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.40", text = "अमो मश्",
    hindiExplanation = "वेद में मिप् के अम् को मश् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710040,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.3.84", "8.3.59"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LUNG && context.terms.last().let { it.upadesha == "मिप्" && it.varnas == listOf(Svara.A, Vyanjana.MA) } && context.terms.any { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(context.terms.last().id, 0, 1, sutra), "7.1.40 puts म् for the अम् of मिप्.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.40 declined.", applied = false))
}
