package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.135 पुष्करादिभ्यो देशे: पुष्करिन्, पद्मिन्, बाहुबलिन्, ऊरुबलिन्, सर्वधनिन्, सर्वबीजिन्. */
object PushkaradibhyoDesheSutra : TaddhitaAffixSutra(
    "5.2.135", "पुष्करादिभ्यो देशे",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115", "5.2.127"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(187) && state.says(DerivationalEnvironment.DESHA) || stem.isIn("बाहुबल", "ऊरुबल", "सर्वधन", "सर्वबीज", "सर्वकेश") || state.says(DerivationalEnvironment.ASANNIHITA) && (stem.isIn("अर्थ") || stem.endsWith("र्थ"))
}
