package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.2.16 अनो नुट्: in the Veda, मतुप् after an अन्-final stem takes नुट्: अक्षन् → अक्षण्वत्, शीर्षन् → शीर्षण्वत्.
 */
internal object AnoNutSutra : VatvaSutra("8.2.16", "अनो नुट्",
    "वेद में अन् पर समाप्त होने वाले शब्द से परे मतुप् को नुट् आगम होता है, जैसे अक्षण्वन्तः, शीर्षण्वान्।", 820016,
    senses = setOf(DerivationalEnvironment.CHANDAS),
    nut = true) {
    override fun fits(stem: DerivationTerm) = stem.endsWith("अन्")
}
