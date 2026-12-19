package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.2.11 संज्ञायाम्: in a name, मतुप् becomes वत् after any stem: शरावती, वीरणवती.
 */
internal object SamjnayamSutra : VatvaSutra("8.2.11", "संज्ञायाम्",
    "किसी नाम के रूप में बने शब्द में मतुप् के म को व होता है।", 820011,
    senses = setOf(DerivationalEnvironment.SAMJNA)) {
    override fun fits(stem: DerivationTerm) = !stem.isYavadi("8.2.11")
}
