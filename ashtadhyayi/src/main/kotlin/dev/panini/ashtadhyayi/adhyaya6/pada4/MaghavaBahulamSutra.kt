package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeSup
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.128 मघवा बहुलम्: मघवान्, मघवन्तौ, मघवतः beside मघवा, मघवानौ, मघोनः. */
object MaghavaBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.128", text = "मघवा बहुलम्",
    hindiExplanation = "मघवन् को बहुल करके तृ आदेश होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640128,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.4.8", "6.4.133", "6.4.134", "8.2.7", "6.1.68"),
), DerivationSutra {
    override val appliesByDefault = false

    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, _) -> stem.upadesha == "मघवन्" && stem.varnas.lastOrNull() == Vyanjana.NA && stem.varnas.size == 7 }

    private fun tr(context: DerivationState): DerivationState {
        val (stem, _) = requireNotNull(site(context))
        val changed = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.TA), sutra)
        val current = changed.terms.single { it.id == stem.id }
        return changed.replaceTerm(stem.id, current.copy(sourceSuffixUpadeshas = current.sourceSuffixUpadeshas + "मतुँप्")).copy(stage = DerivationStage.ANGAKARYA)
    }

    override fun matches(context: DerivationState) = site(context) != null && sutra !in context.appliedSutras

    override fun apply(context: DerivationState) = DerivationChange(tr(context), "6.4.128 puts तृ for the last sound of मघवन्; only its त् stays.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "6.4.128 declined.", applied = false))
}
