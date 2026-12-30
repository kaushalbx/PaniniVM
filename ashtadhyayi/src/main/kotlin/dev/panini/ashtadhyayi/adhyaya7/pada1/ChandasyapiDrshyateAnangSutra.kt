package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.76 छन्दस्यपि दृश्यते: इन्द्रो दधीचो अस्थभिः, भद्रं पश्येमाक्षभिः; अस्थान्युत्कृत्य जुहोति. */
object ChandasyapiDrshyateAnangSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.76", text = "छन्दस्यपि दृश्यते",
    hindiExplanation = "वेद में अस्थि आदि को अनङ् अन्यत्र भी देखा जाता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 1, optional = true, kramaValue = 710076,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("7.1.73", "7.1.72"),
), DerivationSutra {
    override val appliesByDefault = false


    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && context.says(DerivationalEnvironment.CHANDAS) && AsthidadhisakthyaksnamAnangUdattahSutra.named(context) != null && context.stemBeforeSup()?.second?.let { !it.itProcessingPending && (it.sourceSupAffix in setOf(SupAffix.BHIS, SupAffix.BHYAS_4, SupAffix.BHYAS_5) || it.upadesha == "शि" && it.varnas == listOf(Svara.I)) } == true && "7.1.75" !in context.appliedSutras

    override fun apply(context: DerivationState) = DerivationChange(requireNotNull(AsthidadhisakthyaksnamAnangUdattahSutra.named(context)).let { context.replaceTermVarna(it.id, it.varnas.lastIndex, listOf(Svara.A, Vyanjana.NA), sutra) }, "7.1.76 puts अनङ् here too, as the Veda shows it.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "7.1.76 declined.", applied = false))
}
