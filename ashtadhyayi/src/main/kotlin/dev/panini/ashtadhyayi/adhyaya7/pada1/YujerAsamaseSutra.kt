package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.71 युजेरसमासे: युङ्, युञ्जौ, युञ्जः; in a compound अश्वयुक्, अश्वयुजौ. */
object YujerAsamaseSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.71", text = "युजेरसमासे",
    hindiExplanation = "सर्वनामस्थान परे असमास में युज् को नुम् होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, optional = false, kramaValue = 710071,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.68", "8.2.30"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) -> !sup.itProcessingPending && stem.upadesha == "युज्" && stem.sourceDhatuId == "07.0007" && context.isStrongSup(sup, notInAddress = false) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).first.let { context.replaceTermVarna(it.id, 1, listOf(Svara.U, Vyanjana.NA), sutra) }, "7.1.71 adds नुम् to युज्.")
}
