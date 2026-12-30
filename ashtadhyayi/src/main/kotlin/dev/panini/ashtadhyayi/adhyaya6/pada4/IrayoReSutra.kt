package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.76 इरयो रे: गर्भं प्रथमं दध्र आपः, याश्च परिददृश्रे. */
object IrayoReSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.76", text = "इरयो रे",
    hindiExplanation = "वेद में इरे को बहुल करके रे होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640076,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.77", "6.1.78", "6.4.77", "6.4.82"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LIT && context.terms.last().varnas == "इरे".toVarnas() && context.terms.any { it.id == "abhyasa" } && context.terms.last { it.kind == TermKind.DHATU }.sourceDhatuId in setOf("03.0011", "01.1143") // दध्रे, परिददृश्रे

    override fun apply(context: DerivationState) = DerivationChange(context.deleteTermVarnas(context.terms.last().id, 0, 1, sutra), "6.4.76 puts रे for इरे.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.76 declined.", applied = false))
}
