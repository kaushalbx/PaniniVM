package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.120 शरादीनां च: in a name, शर, वंश, धूम, अहि, कपि, मणि, मुनि, शुचि and हनु end long before मतुप्: शरावती, वंशावती.
 */
object SharadinamCaSutra : AngaDirghaSutra("6.3.120", "शरादीनां च",
    "संज्ञा में मतुप् परे शर आदि का अन्तिम स्वर दीर्घ होता है।", 630120, setOf("मतुँप्"), setOf(DerivationalEnvironment.SAMJNA)) {
    private val sharadi = setOf("शर", "वंश", "धूम", "अहि", "कपि", "मणि", "मुनि", "शुचि", "हनु")

    override fun fits(state: DerivationState, stem: DerivationTerm) = stem.surface in sharadi
}
