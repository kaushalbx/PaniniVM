package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.120 ननौ पृष्टप्रतिवचने: अकार्षीः कटं देवदत्त? ननु करोमि भोः. */
object NanauPrshtaprativacaneSutra : LakaraSutra(
    "3.2.120", "ननौ पृष्टप्रतिवचने",
    "उत्तर देने में ननु के योग में भूत में लट् होता है।",
    setOf(Lakara.LAT),
) {
    override fun applies(ask: LakaraAsk) = ask.past && ask.beside("ननु") && ask.means(LakaraArtha.PRSHTA_PRATIVACANA)
}
