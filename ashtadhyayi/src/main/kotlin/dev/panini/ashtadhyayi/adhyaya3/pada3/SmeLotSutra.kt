package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.165 स्मे लोट्: ऊर्ध्वं मुहूर्ताद् भवान् कटं करोतु स्म. */
object SmeLotSutra : LakaraSutra(
    "3.3.165", "स्मे लोट्",
    "स्म के योग में प्रेरणा आदि में मुहूर्त के बाद की क्रिया से लोट् होता है।",
    setOf(Lakara.LOT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.PRAISHA) && ask.means(LakaraArtha.URDHVA_MAUHURTIKA) && ask.beside("स्म")
}
