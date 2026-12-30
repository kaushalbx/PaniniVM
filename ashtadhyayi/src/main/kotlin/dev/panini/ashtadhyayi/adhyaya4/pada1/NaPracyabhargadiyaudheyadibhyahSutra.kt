package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.178 न प्राच्यभर्गादियौधेयादिभ्यः: पाञ्चाल, भार्ग, यौधेय. */
object NaPracyabhargadiyaudheyadibhyahSutra : TaddhitaNishedhaSutra(
    "4.1.178", "न प्राच्यभर्गादियौधेयादिभ्यः",
    "सूत्र में कहे शब्दों से पूर्व सूत्र का प्रत्यय या लुक् नहीं होता।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), setOf("4.1.177"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_KSHATRIYA) && (state.says(DerivationalEnvironment.PRACYA_DESHA) || listOf("भर्गादिः").any { name -> dev.panini.ganapatha.GanaPatha.all.any { gana -> gana.name == name && gana.members.any { it.text == stem.surface } } } || listOf("यौधेयादिः").any { name -> dev.panini.ganapatha.GanaPatha.all.any { gana -> gana.name == name && gana.members.any { it.text == stem.surface } } })
}
