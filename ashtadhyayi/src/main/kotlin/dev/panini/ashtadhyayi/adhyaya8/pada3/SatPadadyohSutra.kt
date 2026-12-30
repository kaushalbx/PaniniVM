package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.111 सात्पदाद्योः: no ṣatva for the स् of the affix साति (अग्निसात्) nor for the स् that begins a pada (दधि सिञ्चति); the sūtras that name a pada-initial स् (8.3.103 ff.) are its exceptions.
 */
internal object SatPadadyohSutra : ShatvaPratishedhaSutra("8.3.111", "सात्पदाद्योः",
    "साति प्रत्यय के सकार को और पद के आदि सकार को षकार नहीं होता, जैसे अग्निसात्, दधि सिञ्चति।", 830111) {
    override fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean =
        index == 0 && term.upadesha?.replace("ँ", "") == "साति" && state.previousTerm(term)?.let(::inKuNimitta) == true
}
