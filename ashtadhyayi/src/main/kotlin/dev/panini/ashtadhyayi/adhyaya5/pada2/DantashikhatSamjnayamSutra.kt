package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.113 दन्तशिखात् संज्ञायाम्: in a name, दन्तावल (an elephant), शिखावल. */
object DantashikhatSamjnayamSutra : TaddhitaAffixSutra(
    "5.2.113", "दन्तशिखात् संज्ञायाम्",
    "दन्त और शिखा से संज्ञा में मत्वर्थ वलच् होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("वलच्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("दन्त", "शिखा") && DerivationalEnvironment.SAMJNA in state.context.environments
}
