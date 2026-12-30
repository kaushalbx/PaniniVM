package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.93: अनङ् for the last sound of सखि before सु, but not in address: सखा; हे सखे.
 */
object AnangSauSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.93",
    text = "अनङ् सौ",
    hindiExplanation = "सम्बुद्धि से भिन्न सु परे सखि को अनङ् आदेश होता है: सखा।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710093,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState) = context.stemBeforeSup()?.takeIf { (stem, sup) ->
        (stem.upadesha == "सखि" || stem.compoundHeadUpadesha == "सखि") && stem.varnas.lastOrNull() == Svara.I && sup.sourceSupAffix == SupAffix.SU && context.isStrongSup(sup, notInAddress = true) &&
            context.terms.none { it.adeshaTarget?.termId == stem.id } }?.first

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context))
        return DerivationChange(context.introduceRawAdesha(stem.id, listOf(Svara.A, Vyanjana.NA, Vyanjana.NGA), AdeshaPlacement.NGIT_FINAL, sutra, "anang:${stem.id}", upadesha = "अनङ्"),
            "7.1.93 introduces अनङ्, which 1.1.53 puts for the last sound of सखि.")
    }
}
