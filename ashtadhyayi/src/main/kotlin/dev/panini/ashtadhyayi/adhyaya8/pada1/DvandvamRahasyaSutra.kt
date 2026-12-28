package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.15 द्वन्द्वं रहस्यमर्यादावचनव्युत्क्रमणयज्ञपात्रप्रयोगाभिव्यक्तिषु: a secret, a bound, parting, the setting out of sacrificial vessels, or being known together: द्वन्द्वं मन्त्रयन्ते (Kāśikā). */
object DvandvamRahasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.15",
    text = "द्वन्द्वं रहस्यमर्यादावचनव्युत्क्रमणयज्ञपात्रप्रयोगाभिव्यक्तिषु",
    hindiExplanation = "रहस्य आदि अर्थों में द्वन्द्वम् निपातन है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810015,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.stem == "द्वि" && it.sense in setOf(DvirvacanaSense.RAHASYA, DvirvacanaSense.MARYADA, DvirvacanaSense.VYUTKRAMANA, DvirvacanaSense.YAJNAPATRA, DvirvacanaSense.ABHIVYAKTI) } == true

    override fun apply(context: DerivationState) = DerivationChange(context.withWord(context.terms.single().id, "द्वन्द्वम्", sutra), "8.1.15 gives द्वन्द्वम् ready-made.")
}
