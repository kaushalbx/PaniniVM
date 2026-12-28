package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.141 शमित्यष्टाभ्यो घिनुण्: शमिन्, तमिन्, दमिन्. */
object ShamityAshtabhyoGhinunSutra : KrtAffixSutra(
    "3.2.141", "शमित्यष्टाभ्यो घिनुण्",
    "शम् आदि आठ धातुओं से शील अर्थ में घिनुण् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("घिनुँण्"),
) {
    override fun applies(it: KrtAsk) = it.root("शम्", "तम्", "दम्", "श्रम्", "भ्रम्", "क्षम्", "क्लम्") || it.root("मद्") && it.pre in setOf("प्र", "उद्")
}
