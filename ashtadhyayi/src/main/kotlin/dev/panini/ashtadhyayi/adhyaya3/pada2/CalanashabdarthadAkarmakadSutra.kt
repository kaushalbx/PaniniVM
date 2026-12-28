package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.148 चलनशब्दार्थादकर्मकाद्युच्: चलन, चोपन, रवण. */
object CalanashabdarthadAkarmakadSutra : KrtAffixSutra(
    "3.2.148", "चलनशब्दार्थादकर्मकाद्युच्",
    "चलने और शब्द करने के अर्थ वाले अकर्मक धातु से शील अर्थ में युच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("युच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("चल्", "चुप्", "रु", "शब्द्")
}
