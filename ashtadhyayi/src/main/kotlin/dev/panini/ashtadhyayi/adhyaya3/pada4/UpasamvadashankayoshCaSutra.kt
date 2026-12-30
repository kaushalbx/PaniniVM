package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.8 उपसंवादाशङ्कयोश्च: अहमेव पशूनामीशै; नेज्जिह्मायन्त्यो नरकं पताम. */
object UpasamvadashankayoshCaSutra : LakaraSutra(
    "3.4.8", "उपसंवादाशङ्कयोश्च",
    "वेद में सौदे और आशङ्का में लेट् होता है।",
    setOf(Lakara.LET),
) {
    override fun applies(ask: LakaraAsk) = ask.veda && ask.means(LakaraArtha.UPASAMVADA)
}
