package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.116 हशश्वतोर्लङ् च: इति हाकरोत्, इति ह चकार; शश्वदकरोत्, शश्वच्चकार. */
object HashashvatorLangCaSutra : LakaraSutra(
    "3.2.116", "हशश्वतोर्लङ् च",
    "ह और शश्वत् के योग में परोक्ष भूत में लङ् और लिट् होते हैं।",
    setOf(Lakara.LANG, Lakara.LIT),
) {
    override fun applies(ask: LakaraAsk) = ask.kala == KriyaKala.BHUTA_PAROKSHA && ask.beside("ह", "शश्वत्")
}
