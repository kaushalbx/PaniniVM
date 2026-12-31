package dev.panini.ashtadhyayi.vartika.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 7.1.72: बहूर्जि ब्राह्मणकुलानि, without नुम्; some put the नुम् before the last sound: बहूर्ञ्जि. */
object BahurjiPratishedhahVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:7.1.72:bahurji", text = "बहूर्जि प्रतिषेधो वक्तव्यः",
    hindiExplanation = "बहूर्ज् को नुम् नहीं होता; कुछ आचार्य अन्त्य से पहले नुम् चाहते हैं।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, kramaValue = 710072, optional = false,
    role = SutraRole.Vidhi, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val hasAlternatives = true

    override val source = SutraSource.Vartika("7.1.72", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/7/7.1.72.htm")

    private fun stem(state: DerivationState) = state.terms.getOrNull(state.terms.lastIndex - 1)?.takeIf { it.upadesha == "बहूर्ज्" && sutra !in state.appliedSutras &&
        state.terms.last().upadesha == "शि" }

    override fun matches(context: DerivationState) = stem(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.retaining(sutra), "$text: no नुम् in ${stem(context)?.surface}.")

    override fun applyAll(state: DerivationState): List<DerivationChange> = requireNotNull(stem(state)).let { stem ->
        listOf(apply(state), DerivationChange(state.insertTermVarnas(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.NA), sutra).retaining(sutra)
            .copy(stage = DerivationStage.ANGAKARYA), "Some put नुम् before the last sound of ${stem.surface}.")) }
}
