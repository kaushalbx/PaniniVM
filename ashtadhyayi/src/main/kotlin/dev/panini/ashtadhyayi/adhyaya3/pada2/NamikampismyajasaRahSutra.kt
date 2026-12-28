package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.167 नमिकम्पिस्म्यजसकमहिंसदीपो रः: नम्र, कम्प्र, स्मेर. */
object NamikampismyajasaRahSutra : KrtAffixSutra(
    "3.2.167", "नमिकम्पिस्म्यजसकमहिंसदीपो रः",
    "नम्, कम्प्, स्मि, जस्, कम्, हिंस्, दीप् से शील अर्थ में र होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("र"), bars = setOf("3.2.78"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("नम्", "कम्प्", "स्मि", "कम्", "हिंस्", "दीप्") || it.up("अ") && it.root("जस्")
}
