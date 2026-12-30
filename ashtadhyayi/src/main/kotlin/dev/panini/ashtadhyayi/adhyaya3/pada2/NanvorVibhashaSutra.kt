package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.121 नन्वोर्विभाषा: न करोमि भोः, नाकार्षम्; अहं नु करोमि, अहं न्वकार्षम्. */
object NanvorVibhashaSutra : LakaraSutra(
    "3.2.121", "नन्वोर्विभाषा",
    "उत्तर देने में न, नु के योग में भूत में लट् विकल्प से होता है।",
    setOf(Lakara.LAT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.past && ask.beside("न", "नु") && ask.means(LakaraArtha.PRSHTA_PRATIVACANA)
}
