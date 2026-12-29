package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya7.pada1.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.127: अर्वन् has तृ for its last sound except before सु or after नञ्; the ऋ of तृ is a marker, so नुम् comes (7.1.70): अर्वन्तौ, अर्वता; अर्वा, अनर्वाणौ.
 */
object ArvanasTrasavananahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.127",
    text = "अर्वणस्त्रसावनञः",
    hindiExplanation = "सु से भिन्न प्रत्यय परे, और नञ् के बाद न होने पर, अर्वन् को तृ आदेश होता है: अर्वन्तौ, अर्वता।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640127,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.4.8", "6.4.134", "8.2.7"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.upadesha == "अर्वन्" && stem.varnas.lastOrNull() == Vyanjana.NA && sup.sourceSupAffix != SupAffix.SU
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        val changed = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Vyanjana.TA), sutra)
        val current = changed.terms.single { it.id == stem.id }
        return DerivationChange(changed.replaceTerm(stem.id, current.copy(sourceSuffixUpadeshas = current.sourceSuffixUpadeshas + "तृँ")).copy(stage = DerivationStage.ANGAKARYA),
            "6.4.127 puts तृ for the last sound of अर्वन्; only its त् stays.")
    }
}
