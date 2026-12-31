package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.166: of flowers and roots the affix often goes by लुप्: मल्लिका, नवमल्लिका, बिदारी, अंशुमती, बृहती, कदम्ब, अशोक, करवीर; but पाटल, शाल्व (बहुलम्). */
object PushpamuleshuBahulamVartika : TaddhitaLukSutra(
    "vartika:4.3.166:pushpamuleshu", "पुष्पमूलेषु बहुलम्",
    "पुष्प और मूल के अर्थ में विकार प्रत्यय का बहुधा लुप् होता है।",
    setOf(DerivationalMeaning.VIKARA, DerivationalMeaning.AVAYAVA_ARTHA),
) {
    private val named = setOf("मल्लिका", "नवमल्लिका", "जाति", "बिदारी", "अंशुमती", "बृहती", "कदम्ब", "अशोक", "करवीर")
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.PUSHPA_MULA) && stem.surface in named
}
