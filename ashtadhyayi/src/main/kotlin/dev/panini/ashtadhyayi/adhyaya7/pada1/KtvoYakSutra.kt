package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya6.pada4.verbalRoot
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.47 क्त्वो यक्: दत्त्वाय सविता धियः. */
object KtvoYakSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.47", text = "क्त्वो यक्",
    hindiExplanation = "वेद में क्त्वा को यक् आगम होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710047,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && context.terms.last().let { it.matchesAffix(KrtAffix.KTVA) && !it.itProcessingPending && it.varnas.takeLast(2) == listOf(Vyanjana.VA, Svara.AA) } && context.terms.none { term -> context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } } && context.verbalRoot()?.sourceDhatuId in setOf("03.0010", "01.1137", "08.0010") // दत्त्वाय; गत्वाय and कृत्वाय are read too

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(context.terms.last().id, context.terms.last().varnas.lastIndex, listOf(Svara.AA, Vyanjana.YA, Svara.A), sutra), "7.1.47 adds य at the end of क्त्वा.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.47 declined.", applied = false))
}
