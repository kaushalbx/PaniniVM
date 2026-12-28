package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.145 प्रे लपसृद्रुमथवदवसः: प्रलापिन्, प्रसारिन्, प्रद्राविन्. */
object PreLapasrdrumathavadavasahSutra : KrtAffixSutra(
    "3.2.145", "प्रे लपसृद्रुमथवदवसः",
    "प्र-पूर्वक लप्, सृ, द्रु, मथ्, वद्, वस् से शील अर्थ में घिनुण् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("घिनुँण्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "प्र" && it.root("लप्") || it.pre == "प्र" && it.root("सृ") || it.pre == "प्र" && it.root("द्रु") || it.pre == "प्र" && it.root("मथ्") || it.pre == "प्र" && it.root("वद्") || it.pre == "प्र" && it.root("वस्")
}
