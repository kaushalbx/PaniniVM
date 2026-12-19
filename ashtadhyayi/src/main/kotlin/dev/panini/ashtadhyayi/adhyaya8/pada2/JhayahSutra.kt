package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.2.10 झयः: after a stem ending in a झय् sound, मतुप् becomes वत्: विद्युत्वान्, मरुत्वान्.
 */
internal object JhayahSutra : VatvaSutra("8.2.10", "झयः",
    "झय् (वर्ग के पहले से चौथे अक्षर) पर समाप्त होने वाले शब्द से परे मतुप् के म को व होता है।", 820010) {
    override fun fits(stem: DerivationTerm) = !stem.isYavadi("8.2.10") && stem.varnas.lastOrNull() in jhay
    private val jhay = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.CA, Vyanjana.CHA, Vyanjana.JA,
        Vyanjana.JHA, Vyanjana.TTA, Vyanjana.TTHA, Vyanjana.DDA, Vyanjana.DDHA, Vyanjana.TA, Vyanjana.THA, Vyanjana.DA,
        Vyanjana.DHA, Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA)
}
