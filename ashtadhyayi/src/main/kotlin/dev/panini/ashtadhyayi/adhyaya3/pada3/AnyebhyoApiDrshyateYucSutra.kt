package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.130 अन्येभ्योऽपि दृश्यते: सुदोहन, सुवेदन in the Veda; by the vārttika everywhere दुःशासन, दुर्योधन, दुर्दर्शन, दुर्धर्षण, दुर्मर्षण. */
object AnyebhyoApiDrshyateYucSutra : KrtAffixSutra(
    "3.3.130", "अन्येभ्योऽपि दृश्यते",
    "अन्य धातुओं से भी युच् देखा जाता है।",
    senses = setOf(DerivationalMeaning.KRCCHRAKRCCHRA),
    affixes = listOf("युच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.firstOrNull() in setOf("दुस्", "सु") && (it.root("शास्", "युध्", "दृश्", "धृष्", "मृष्") || it.says(CHANDAS) && it.root("दुह्", "विद्"))
}
