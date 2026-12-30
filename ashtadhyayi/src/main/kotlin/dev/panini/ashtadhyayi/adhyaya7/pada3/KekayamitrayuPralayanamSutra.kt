package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.taddhitaJunction
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.2 केकयमित्रयुप्रलयानां यादेरियः: कैकेयः, मैत्रेयिकया श्लाघते, प्रालेयमुदकम्. The अ before the इय runs into it by 6.1.87. */
object KekayamitrayuPralayanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.2", text = "केकयमित्रयुप्रलयानां यादेरियः",
    hindiExplanation = "केकय, मित्रयु, प्रलय के यकार से आरम्भ होने वाले भाग को इय होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730002,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(context: DerivationState) = context.taddhitaJunction()?.takeIf { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && sutra !in context.appliedSutras }?.stem?.takeIf { it.surface in setOf("केकय", "मित्रयु", "प्रलय") }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(target(context)).let { stem -> context.replaceTermVarnaRange(stem.id, stem.varnas.indexOf(Vyanjana.YA) - 1, stem.varnas.size - stem.varnas.indexOf(Vyanjana.YA) + 1, listOf(Svara.E, Vyanjana.YA, Svara.A), emptyMap(), sutra) }, "7.3.2 puts इय for the part from य on.")
}
