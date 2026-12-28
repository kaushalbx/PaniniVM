package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.134 इकः सुञि: in a mantra the इ or उ that ends a word is long before the particle सु (सुञ्): अभी षु णः, ऊर्ध्व ऊ षु णः (ष by 8.3.107).
 */
object IkahSunyiSutra : SamhitaDirghaSutra("6.3.134", "इकः सुञि",
    "मन्त्र में निपात सु परे पूर्व पद के अन्तिम इक् को दीर्घ होता है।", 630134, setOf(DerivationalEnvironment.MANTRA, DerivationalEnvironment.RK)) {
    override fun fits(state: DerivationState, word: DerivationTerm, next: DerivationTerm) = next.upadesha == "सुञ्" && word.varnas.last() in setOf(Svara.I, Svara.U)
}
