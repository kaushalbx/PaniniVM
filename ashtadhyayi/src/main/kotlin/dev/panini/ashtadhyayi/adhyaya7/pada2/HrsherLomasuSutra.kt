package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.29 हृषेर्लोमसु: हृष्टानि लोमानि, हृषितानि लोमानि; हृष्टाः केशाः, हृषिताः केशाः. */
object HrsherLomasuSutra : NisthaItSutra(
    "7.2.29", "हृषेर्लोमसु", "लोम के विषय में हृष् से पर निष्ठा को विकल्प से इट् होता है।",
    listOf(
        ItCase(setOf("01.0806", "04.0142"), LOMAN_ARTHA),
        // विस्मितप्रतिघातयोश्च (vārttika): हृष्टो देवदत्तः, हृषितो देवदत्तः, of one in wonder; हृष्टा दन्ताः.
        ItCase(setOf("01.0806", "04.0142"), VISMAYA),
    ), both = true,
)
