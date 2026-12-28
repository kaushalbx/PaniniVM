package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.3.44 अभिविधौ भाव इनुण्: सांराविण, सांकूटिन, with अण् by 5.4.15. */
object AbhividhauInunSutra : KrtAffixSutra(
    "3.3.44", "अभिविधौ भाव इनुण्",
    "पूरी व्याप्ति में भाव में इनुण् होता है।",
    senses = setOf(DerivationalMeaning.ABHIVIDHI_BHAVA),
    affixes = listOf("इनुँण्"),
) {
    override fun applies(it: KrtAsk) = true
}
