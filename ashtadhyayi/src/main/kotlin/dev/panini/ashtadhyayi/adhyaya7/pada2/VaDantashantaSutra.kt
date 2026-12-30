package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.27 वा दान्तशान्तपूर्णदस्तस्पष्टच्छन्नज्ञप्ताः: दान्तः, दमितः; शान्तः, शमितः; पूर्णः, पूरितः; दस्तः, दासितः; स्पष्टः, स्पाशितः; छन्नः, छादितः; ज्ञप्तः, ज्ञपितः. */
object VaDantashantaSutra : NisthaItSutra(
    "7.2.27", "वा दान्तशान्तपूर्णदस्तस्पष्टच्छन्नज्ञप्ताः", "ण्यन्त दम्, शम् आदि से दान्त, शान्त आदि विकल्प से निपातन हैं।",
    listOf(
        ItCase(setOf("04.0100", "04.0098", "04.0046", "10.0334", "04.0110", "01.1032", "10.0370", "10.0118"), affixes = setOf(KrtAffix.KTA), nic = true),
    ), optional = true,
)
