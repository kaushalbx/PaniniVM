package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.151 शेषे लृडयदौ: आश्चर्यमन्धो नाम पर्वतमारोक्ष्यति; but आश्चर्यं यदि सोऽधीयीत. */
object SheseLrdayadauSutra : LakaraSutra(
    "3.3.151", "शेषे लृडयदौ",
    "आश्चर्य में अन्यत्र, यदि शब्द न हो तो, लृट् होता है।",
    setOf(Lakara.LRT),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.CITRIKARANA) && !ask.beside("यच्च", "यत्र", "यदि")
}
