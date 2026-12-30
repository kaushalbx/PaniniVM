package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.113 न यदि: अभिजानासि देवदत्त यत् कश्मीरेष्ववसाम. */
object NaYadiSutra : LakaraNishedhaSutra(
    "3.2.113", "न यदि",
    "यद् शब्द भी हो तो स्मरण में लृट् नहीं होता।",
    setOf(Lakara.LRT),
) {
    override fun applies(ask: LakaraAsk) = ask.kala in setOf(KriyaKala.BHUTA_ANADYATANA, KriyaKala.BHUTA_PAROKSHA) && ask.beside(LakaraUpapada.ABHIJNA) && ask.beside("यद्") && !ask.means(LakaraArtha.SAKANKSHA)
}
