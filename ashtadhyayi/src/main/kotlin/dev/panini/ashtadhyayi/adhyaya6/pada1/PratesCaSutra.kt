package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya7.pada4.nearestUpasarga
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.25 प्रतेश्च: श्यै after प्रति has samprasāraṇa before the niṣṭhā: प्रतिशीनः. */
object PratesCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.25", text = "प्रतेश्च",
    hindiExplanation = "प्रति से परे श्यैङ् को निष्ठा में सम्प्रसारण होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610025,
    stage = SutraStage.ANGAKARYA,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.45"),
), DerivationSutra {
    /** श्यै, its य् still there, before the niṣṭhā. */
    private fun site(state: DerivationState) = state.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId == "01.1118" && it.varnas.getOrNull(1) == Vyanjana.YA }?.takeIf { root ->
        sutra !in state.appliedSutras && nearestUpasarga(state) == "प्रति" && state.terms.drop(state.terms.indexOf(root) + 1).firstOrNull()?.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) == true }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(site(context)).id, 1, listOf(Svara.I), sutra), "6.1.25 gives श्यै samprasāraṇa after प्रति.")
}
