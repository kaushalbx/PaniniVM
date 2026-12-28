package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.72 ह्वः सम्प्रसारणं च न्यभ्युपविषु: निहव, अभिहव, उपहव, विहव. */
object HvahSamprasaranamNyabhyupavishuSutra : KrtAffixSutra(
    "3.3.72", "ह्वः सम्प्रसारणं च न्यभ्युपविषु",
    "नि, अभि, उप, वि पूर्वक ह्वे से अप् और सम्प्रसारण होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre in setOf("नि", "अभि", "उप", "वि") && it.root("ह्वे")

    override fun rootForm(ask: KrtAsk): String? = "हु"
}
