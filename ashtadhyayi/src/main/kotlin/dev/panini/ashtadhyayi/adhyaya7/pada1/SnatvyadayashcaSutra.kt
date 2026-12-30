package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.49 स्नात्व्यादयश्च: स्नात्वी मलादिव, पीत्वी सोमस्य वावृधे. */
object SnatvyadayashcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.49", text = "स्नात्व्यादयश्च",
    hindiExplanation = "वेद में स्नात्वी आदि निपातन हैं।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710049,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.terms.last().let { it.matchesAffix(KrtAffix.KTVA) && !it.itProcessingPending && it.varnas.takeLast(2) == listOf(Vyanjana.VA, Svara.AA) } && context.terms.none { term -> context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } } && context.verbalRoot()?.sourceDhatuId in setOf("02.0047", "01.1074")

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, context.terms.last().varnas.lastIndex, listOf(Svara.II), sutra), "7.1.49 puts ई for the last sound of क्त्वा.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.49 declined.", applied = false))
}
