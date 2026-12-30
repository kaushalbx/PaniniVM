package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.102 श्रुशृणुपॄकृवृभ्यश्छन्दसि: श्रुधी हवम्, गिरः शृणुधी, पूर्धि, उरु णस्कृधि, अपा वृधि. */
object ShrushrnuprkrvrSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.102", text = "श्रुशृणुपॄकृवृभ्यश्छन्दसि",
    hindiExplanation = "वेद में श्रु, शृणु, पॄ, कृ, वृ से पर हि को धि होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 4, optional = false, kramaValue = 640102,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.105", "6.4.106"),
), DerivationSutra {
    private val roots = setOf("श्रु", "पॄ", "कृ", "वृ").map { it.toVarnas() }

    private fun names(context: DerivationState): Boolean {
        val anga = context.terms.dropLast(1).filter { it.varnas.isNotEmpty() }.flatMap { it.varnas }
        return anga in roots || anga == "पुर्".toVarnas() || anga == "पूर्".toVarnas() || anga == "शृनु".toVarnas() || anga in setOf("शृणु".toVarnas(), "शृणो".toVarnas(), "शृनो".toVarnas())
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && "6.4.103" !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.effectiveContext.rupa.lakara == Lakara.LOT && context.hiAngaSettled() && context.terms.last().varnas == listOf(Vyanjana.HA, Svara.I) && names(context)

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, 0, listOf(Vyanjana.DHA), sutra), "6.4.102 puts धि for हि in the Veda.")
}
