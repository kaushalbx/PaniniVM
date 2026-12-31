package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.core.Lakara

/** Vārttika on 3.2.111: अरुणद् यवनः साकेतम्, of what the speaker did not see but all know and one living then could have seen. */
object LokavijnateLangVartika : LakaraSutra(
    "vartika:3.2.111:lokavijnate", "परोक्षे च लोकविज्ञाते प्रयोक्तुर्दर्शनविषये लङ् वक्तव्यः",
    "लोक में प्रसिद्ध, वक्ता के देखने योग्य काल के परोक्ष भूत में लङ् होता है।",
    setOf(Lakara.LANG),
) {
    override fun applies(ask: LakaraAsk) = VartikaSetting.on && ask.kala == KriyaKala.BHUTA_PAROKSHA && ask.means(LakaraArtha.LOKA_VIJNATA)
}
