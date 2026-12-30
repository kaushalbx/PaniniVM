package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.48 इष्ट्वीनमिति च: इष्ट्वीनं देवान्; and by the च पीत्वीनम् too. */
object IshtvinamitiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.48", text = "इष्ट्वीनमिति च",
    hindiExplanation = "वेद में इष्ट्वीनम् निपातन है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710048,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.terms.last().let { it.matchesAffix(KrtAffix.KTVA) && !it.itProcessingPending && it.varnas.takeLast(2) == listOf(Vyanjana.VA, Svara.AA) } && context.terms.none { term -> context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } } && context.verbalRoot()?.sourceDhatuId in setOf("01.1157", "01.1074")

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, context.terms.last().varnas.lastIndex, "ईनम्".toVarnas(), sutra), "7.1.48 puts ईनम् for the last sound of क्त्वा.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.48 declined.", applied = false))
}
