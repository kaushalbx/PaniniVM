package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.32 अपरिह्वृताश्च: अपरिह्वृताः सनुयाम वाजम्: no ह्रु here. */
object AparihvrtashCaSutra : NisthaItSutra(
    "7.2.32", "अपरिह्वृताश्च", "वेद में अपरिह्वृताः निपातन है।",
    listOf(
        ItCase(setOf("01.1080", "01.1084"), CHANDAS, NAN_PURVA, affixes = setOf(KrtAffix.KTA), upasargas = setOf("परि")),
    ), bars = setOf("7.2.31"),
)
