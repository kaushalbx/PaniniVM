package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.9 दीर्घादटि समानपादे: within a quarter of a ṛk a pada-final न् after a long vowel becomes रुँ before अट्: महाँ इन्द्रः, देवाँ अच्छा, परिधीँरति.
 * उभयथा of 8.3.8 continues (आदित्यान् हवामहे), and 8.3.8 decides it. That the words share a quarter is stated by the speaker.
 */
object DirghadAtiSamanapadeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.9",
    text = "दीर्घादटि समानपादे",
    hindiExplanation = "ऋक् के एक ही पाद में दीर्घ से परे पदान्त न् को अट् परे रु होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830009,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState) = dirghadRutvaTarget(context) != null

    override fun apply(context: DerivationState) = DerivationChange(
        context.substituteFinalVarnaWithRutva(requireNotNull(dirghadRutvaTarget(context)).id, sutra),
        "8.3.9 substitutes रुँ for the न् after a long vowel before अट्.")
}
