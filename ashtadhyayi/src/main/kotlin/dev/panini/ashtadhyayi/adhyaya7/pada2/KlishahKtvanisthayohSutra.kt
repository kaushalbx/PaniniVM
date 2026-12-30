package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.50 क्लिशः क्त्वानिष्ठयोः: क्लिष्ट्वा, क्लिशित्वा; क्लिष्टः, क्लिशितः; क्लिष्टवान्, क्लिशितवान्. */
object KlishahKtvanisthayohSutra : NisthaItSutra(
    "7.2.50", "क्लिशः क्त्वानिष्ठयोः", "क्लिश् से पर क्त्वा और निष्ठा को विकल्प से इट् होता है।",
    listOf(
        ItCase(setOf("04.0057", "09.0058"), affixes = setOf(KrtAffix.KTA, KrtAffix.KTAVATU, KrtAffix.KTVA)),
    ), both = true,
)
