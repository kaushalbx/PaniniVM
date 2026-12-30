package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.21 प्रभौ परिवृढः: परिवृढः कुटुम्बी; elsewhere परिवृंहितम्, परिवृहितम्. */
object PrabhauParivrdhahSutra : NisthaItSutra(
    "7.2.21", "प्रभौ परिवृढः", "स्वामी अर्थ में परिवृढ निपातन है।",
    listOf(
        ItCase(setOf("01.0852", "01.0877"), PRABHU_ARTHA, affixes = setOf(KrtAffix.KTA), upasargas = setOf("परि"), form = "वृ", initial = dev.panini.shiksha.Vyanjana.DDHA),
    ),
)
