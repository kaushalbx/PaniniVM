package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.119 मतौ बह्वचोऽनजिरादीनाम्: in a name, a stem of more than two vowels ends long before मतुप्: उदुम्बरावती, अमरावती, पुष्करावती; not व्रीहिमती (two vowels), nor अजिरवती,
 * खदिरवती and the rest of अजिरादि.
 */
object MatauBahvacoSutra : AngaDirghaSutra("6.3.119", "मतौ बह्वचोऽनजिरादीनाम्",
    "संज्ञा में मतुप् परे बहुत स्वरों वाले अङ्ग का अन्तिम स्वर दीर्घ होता है, अजिरादि को छोड़कर।", 630119, setOf("मतुँप्"), setOf(DerivationalEnvironment.SAMJNA)) {
    private val ajiradi = setOf("अजिर", "खदिर", "पुलिन", "हंसक", "हंस", "कारण्ड", "कारण्डव", "हंसकारण्डव", "चक्रवाक")

    override fun fits(state: DerivationState, stem: DerivationTerm) = stem.varnas.count { it is Svara } > 2 && stem.surface !in ajiradi
}
