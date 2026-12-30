package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.53 अञ्चेः पूजायाम्: अञ्चित्वा जानु जुहोति, अञ्चिता अस्य गुरवः; elsewhere उदक्तमुदकं कूपात्. */
object AncehPujayamSutra : NisthaItSutra(
    "7.2.53", "अञ्चेः पूजायाम्", "पूजा अर्थ में अञ्च् से पर क्त्वा और निष्ठा को इट् होता है।",
    listOf(
        ItCase(setOf("01.0215"), PUJA, affixes = setOf(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA), it = true),
    ),
)
