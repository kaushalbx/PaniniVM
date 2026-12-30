package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.33 सोमे ह्वरितः: मा नः सोमो ह्वरितः, विह्वरितस्त्वम्. */
object SomeHvaritahSutra : NisthaItSutra(
    "7.2.33", "सोमे ह्वरितः", "वेद में सोम के विषय में ह्वरित निपातन है।",
    listOf(
        ItCase(setOf("01.1080", "01.1084"), CHANDAS, SOMA_ARTHA, affixes = setOf(KrtAffix.KTA), form = "ह्वर्", it = true),
    ), bars = setOf("7.2.31"),
)
