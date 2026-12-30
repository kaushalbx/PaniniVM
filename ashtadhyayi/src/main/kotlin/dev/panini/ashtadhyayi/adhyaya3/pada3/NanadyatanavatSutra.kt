package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.135 नानद्यतनवत् क्रियाप्रबन्धसामीप्ययोः: यावज्जीवं भृशमन्नमदात्, दास्यति; येयं पौर्णमास्यतिक्रान्तैतस्यामुपाध्यायोऽग्नीनाधित. */
object NanadyatanavatSutra : LakaraNishedhaSutra(
    "3.3.135", "नानद्यतनवत् क्रियाप्रबन्धसामीप्ययोः",
    "क्रिया के सातत्य और सामीप्य में अनद्यतन के लङ्, लुट् नहीं होते।",
    setOf(Lakara.LANG, Lakara.LUT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.KRIYA_PRABANDHA) || ask.means(LakaraArtha.SAMIPYA)
}
