package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.83 दृक्स्ववस्स्वतवसां छन्दसि: ईदृङ्, तादृङ्, यादृङ्, सदृङ्; स्ववान्; स्वतवाँः पायुरग्ने. */
object DrkSvavasSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.83", text = "दृक्स्ववस्स्वतवसां छन्दसि",
    hindiExplanation = "वेद में सु परे दृक्, स्ववस्, स्वतवस् को नुम् होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, optional = false, kramaValue = 710083,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.68", "8.2.36", "8.2.66"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) -> !sup.itProcessingPending && sup.sourceSupAffix == SupAffix.SU && (stem.sourceDhatuId == "01.1143" && "क्विन्" in stem.sourceSuffixUpadeshas || stem.upadesha in setOf("स्ववस्", "स्वतवस्")) }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(site(context)).first.let { stem -> context.insertTermVarnas(stem.id, stem.varnas.indexOfLast { it is Svara } + 1, listOf(Vyanjana.NA), sutra) }, "7.1.83 adds नुम् before सु.")
}
