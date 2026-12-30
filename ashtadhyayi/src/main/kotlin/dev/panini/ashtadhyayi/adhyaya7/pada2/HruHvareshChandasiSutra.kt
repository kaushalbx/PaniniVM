package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.31 ह्रु ह्वरेश्छन्दसि: ह्रुतस्य चाह्रुतस्य च, अह्रुतमसि हविर्धानम्; in speech ह्वृतम्. */
object HruHvareshChandasiSutra : NisthaItSutra(
    "7.2.31", "ह्रु ह्वरेश्छन्दसि", "वेद में निष्ठा परे ह्वृ को ह्रु आदेश होता है।",
    listOf(
        ItCase(setOf("01.1080", "01.1084"), CHANDAS, form = "ह्रु"),
    ),
)
