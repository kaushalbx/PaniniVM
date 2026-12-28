package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.73 नामन्त्रिते समानाधिकरणे सामान्यवचनम्: अग्ने॑ गृहपते (Kāśikā). */
object NamantriteSamanadhikaraneSutra : VakyaSvaraSutra("8.1.73", "नामन्त्रिते समानाधिकरणे सामान्यवचनम्",
    "समानाधिकरण आमन्त्रित परे हो तो सामान्यवचन पूर्व आमन्त्रित अविद्यमानवत् नहीं होता।", VakyaKarya.GANANA) {
    override fun applies(it: VakyaAsk): Boolean = it.sameOne && it.words[it.judged!!].vacana != Vacana.BAHUVACANA
}
