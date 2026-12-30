package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.60 अध्यायानुवाकयोर्लुक्: गर्दभाण्ड, गर्दभाण्डीय, दीर्घजीवित, दीर्घजीवितीय, पलितस्तम्भ, पलितस्तम्भीय. */
object AdhyayanuvakayorlukSutra : TaddhitaLukSutra(
    "5.2.60", "अध्यायानुवाकयोर्लुक्",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् विकल्प से होता है।",
    setOf(DerivationalMeaning.ADHYAYA_ANUVAKA), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha == "छ"
}
