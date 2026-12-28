package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.151 क्रुधमण्डार्थेभ्यश्च: क्रोधन, रोषण, भूषण. */
object KrudhamandarthebhyashCaSutra : KrtAffixSutra(
    "3.2.151", "क्रुधमण्डार्थेभ्यश्च",
    "क्रोध और भूषण अर्थ वाले धातुओं से शील अर्थ में युच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("युच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("क्रुध्", "रुष्", "मण्ड्", "भूष्")
}
