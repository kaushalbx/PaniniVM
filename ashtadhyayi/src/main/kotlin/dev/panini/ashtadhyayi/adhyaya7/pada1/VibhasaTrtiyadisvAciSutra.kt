package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.97: from the third case on, before a vowel, क्रोष्टु may be क्रोष्टृ: क्रोष्ट्रा or क्रोष्टुना. The नुट् of आम् comes first (vārttika): क्रोष्टूनाम्.
 */
object VibhasaTrtiyadisvAciSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.97",
    text = "विभाषा तृतीयादिष्वचि",
    hindiExplanation = "तृतीया आदि अजादि विभक्ति परे क्रोष्टु विकल्प से तृच्-अन्त के समान होता है: क्रोष्ट्रा, क्रोष्टुना।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 1,
    optional = true,
    kramaValue = 710097,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.3.111", "7.3.118", "7.3.119", "7.3.120"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.upadesha == "क्रोष्टु" && isWeakVowelSup(sup) && sup.sourceSupAffix !in setOf(SupAffix.SAS, SupAffix.AM_6) && !HasMorphosyntax(linga = Linga.NAPUMSAKA).matches(context)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, _) = requireNotNull(context.stemBeforeSup())
        return DerivationChange(context.krostuAsTrc(stem, sutra), "7.1.97 makes क्रोष्टु like a stem in तृच् before a vowel.")
    }
}
