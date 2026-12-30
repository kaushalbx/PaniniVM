package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.131 वर्तमानसामीप्ये वर्तमानवद्वा: कदा देवदत्तागतोऽसि? अयमागच्छामि, अयमागमम्; कदा गमिष्यसि? एष गच्छामि, एष गमिष्यामि. */
object VartamanasamipyeSutra : LakaraSutra(
    "3.3.131", "वर्तमानसामीप्ये वर्तमानवद्वा",
    "वर्तमान के समीप भूत और भविष्यत् में वर्तमान जैसे प्रत्यय विकल्प से होते हैं।",
    setOf(Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = (ask.past || ask.future) && ask.means(LakaraArtha.VARTAMANA_SAMIPYA)
}
