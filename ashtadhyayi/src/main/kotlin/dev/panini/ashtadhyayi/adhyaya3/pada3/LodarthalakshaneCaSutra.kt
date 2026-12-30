package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.8 लोडर्थलक्षणे च: उपाध्यायश्चेदागच्छति, आगमिष्यति, आगन्ता, अथ त्वं छन्दोऽधीष्व. */
object LodarthalakshaneCaSutra : LakaraSutra(
    "3.3.8", "लोडर्थलक्षणे च",
    "जो क्रिया प्रैष आदि का अवसर हो, उससे भविष्यत् में लट् विकल्प से होता है।",
    setOf(Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.LODARTHA_LAKSHANA)
}
