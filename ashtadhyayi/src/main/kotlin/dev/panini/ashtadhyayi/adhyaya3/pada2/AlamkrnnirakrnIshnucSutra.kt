package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.136 अलंकृञ्निराकृञ्प्रजनोत्पचोत्पतोन्मदरुच्यपत्रपवृतुवृधुसहचर इष्णुच्: अलङ्करिष्णु, निराकरिष्णु, प्रजनिष्णु. */
object AlamkrnnirakrnIshnucSutra : KrtAffixSutra(
    "3.2.136", "अलंकृञ्निराकृञ्प्रजनोत्पचोत्पतोन्मदरुच्यपत्रपवृतुवृधुसहचर इष्णुच्",
    "अलंकृ, निराकृ, प्रजन् आदि से शील अर्थ में इष्णुच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("इष्णुच्"),
) {
    override fun applies(it: KrtAsk) = it.up("अलम्") && it.root("कृ") || it.upapada == null && (it.pres == listOf("निर्", "आङ्") && it.root("कृ") || it.pre == "प्र" && it.root("जन्") || it.pre == "उद्" && it.root("पच्") || it.pre == "उद्" && it.root("पत्") || it.pre == "उद्" && it.root("मद्") || it.pres.isEmpty() && it.root("रुच्") || it.pre == "अप" && it.root("त्रप्") || it.pres.isEmpty() && it.root("वृत्") || it.pres.isEmpty() && it.root("वृध्") || it.pres.isEmpty() && it.root("सह्") || it.pres.isEmpty() && it.root("चर्"))
}
