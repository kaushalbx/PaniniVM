package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.152 उताप्योः समर्थयोर्लिङ्: उत कुर्यात्, अपि कुर्यात्: बाढमध्येष्यत इत्यर्थः. */
object UtapyohSamarthayorLingSutra : LakaraSutra(
    "3.3.152", "उताप्योः समर्थयोर्लिङ्",
    "समानार्थक (अवश्य) उत, अपि के योग में लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.beside("उत", "अपि") && !ask.means(LakaraArtha.GARHA) && !ask.means(LakaraArtha.PRASHNA_ASANNA)
}
