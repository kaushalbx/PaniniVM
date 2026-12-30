package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.166 अधीष्टे च: अङ्ग स्म राजन् माणवकमध्यापय. */
object AdhishteCaSutra : LakaraSutra(
    "3.3.166", "अधीष्टे च",
    "सत्कारपूर्वक प्रेरणा में स्म के योग में लोट् होता है।",
    setOf(Lakara.LOT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.ADHISHTA) && ask.beside("स्म")
}
