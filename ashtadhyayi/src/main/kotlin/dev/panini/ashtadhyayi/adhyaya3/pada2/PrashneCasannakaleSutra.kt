package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.117 प्रश्ने चासन्नकाले: अगच्छद् देवदत्तः, जगाम देवदत्तः. */
object PrashneCasannakaleSutra : LakaraSutra(
    "3.2.117", "प्रश्ने चासन्नकाले",
    "निकट परोक्ष भूत के प्रश्न में लङ् और लिट् होते हैं।",
    setOf(Lakara.LANG, Lakara.LIT),
) {
    override fun applies(ask: LakaraAsk) = ask.kala == KriyaKala.BHUTA_PAROKSHA && ask.means(LakaraArtha.PRASHNA_ASANNA)
}
