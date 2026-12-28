package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.74 निपानमाहावः: आहाव, with अप् and vṛddhi. */
object NipanamAhavahSutra : KrtAffixSutra(
    "3.3.74", "निपानमाहावः",
    "जलाधार अर्थ में आहाव निपातन है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अप्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "आङ्" && it.root("ह्वे") && it.says(NIPANA)

    override fun rootForm(ask: KrtAsk): String? = "हाव्"
}
