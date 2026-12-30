package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.6 छन्दसि लुङ्लङ्लिटः: अहं तेभ्योऽकरं नमः; अग्निमद्य होतारमवृणीतायं यजमानः; अद्या ममार. */
object ChandasiLunglanglitahSutra : LakaraSutra(
    "3.4.6", "छन्दसि लुङ्लङ्लिटः",
    "वेद में दूसरी क्रिया से सम्बद्ध धातु से सब कालों में लुङ्, लङ्, लिट् विकल्प से होते हैं।",
    setOf(Lakara.LUNG, Lakara.LANG, Lakara.LIT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.veda && ask.means(LakaraArtha.DHATU_SAMBANDHA)
}
