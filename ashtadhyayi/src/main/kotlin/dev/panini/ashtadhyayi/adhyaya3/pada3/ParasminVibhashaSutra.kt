package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.138 परस्मिन् विभाषा: तस्य यत् परमाग्रहायण्यास्तत्र युक्ता अध्येष्यामहे, अध्येतास्महे. */
object ParasminVibhashaSutra : LakaraNishedhaSutra(
    "3.3.138", "परस्मिन् विभाषा",
    "काल की सीमा के उधर के भाग में लुट् का निषेध विकल्प से होता है।",
    setOf(Lakara.LUT), vibhasha = true,
) {
    override fun applies(ask: LakaraAsk) = ask.future && ask.means(LakaraArtha.MARYADA_PARA) && ask.means(LakaraArtha.KALA_VIBHAGA) && !ask.means(LakaraArtha.AHORATRA)
}
