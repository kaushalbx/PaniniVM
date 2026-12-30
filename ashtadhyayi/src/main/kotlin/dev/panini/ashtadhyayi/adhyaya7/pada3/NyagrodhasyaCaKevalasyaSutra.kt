package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.taddhitaJunction
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.5 न्यग्रोधस्य च केवलस्य: नैयग्रोधश्चमसः; but न्याग्रोधमूलाः शालयः. */
object NyagrodhasyaCaKevalasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.5", text = "न्यग्रोधस्य च केवलस्य",
    hindiExplanation = "केवल न्यग्रोध के य् से पूर्व ऐ आगम होता है और वृद्धि नहीं होती।",
    type = SutraType.APAVADA, chapter = 7, pada = 3, optional = false, kramaValue = 730005,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.117", "7.2.118"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.taddhitaJunction()?.let { NaYvabhyamPadantabhyamSutra.vrddhiAffix(it.affix) && sutra !in context.appliedSutras && it.stem.surface == "न्यग्रोध" } == true

    override fun apply(context: DerivationState) = DerivationChange(context.replaceTermVarna(requireNotNull(context.taddhitaJunction()).stem.id, 1, listOf(Svara.AI, Vyanjana.YA), sutra).let { state -> setOf("7.2.117", "7.2.118").fold(state) { now, other -> now.blockSutra(other, number) } }, "7.3.5 puts ऐ before the य् of न्यग्रोध.")
}
