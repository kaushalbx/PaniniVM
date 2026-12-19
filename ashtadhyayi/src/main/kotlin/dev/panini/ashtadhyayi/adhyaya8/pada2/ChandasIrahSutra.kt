package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.2.15 छन्दसीरः: in the Veda, after a stem ending in इ, ई or र्, मतुप् becomes वत्: हरिवत्, गीर्वत्.
 */
internal object ChandasIrahSutra : VatvaSutra("8.2.15", "छन्दसीरः",
    "वेद में इवर्ण और र् पर समाप्त होने वाले शब्द से परे मतुप् के म को व होता है।", 820015,
    senses = setOf(DerivationalEnvironment.CHANDAS)) {
    override fun fits(stem: DerivationTerm) = !stem.isYavadi("8.2.15") && stem.varnas.lastOrNull() in setOf(Svara.I, Svara.II, Vyanjana.RA)
}
