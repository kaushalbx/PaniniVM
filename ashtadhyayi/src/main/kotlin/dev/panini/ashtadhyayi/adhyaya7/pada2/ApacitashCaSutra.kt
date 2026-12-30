package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.30 अपचितश्च: अपचितोऽनेन गुरुः, अपचायितोऽनेन गुरुः. */
object ApacitashCaSutra : NisthaItSutra(
    "7.2.30", "अपचितश्च", "अप पूर्वक चाय् से अपचित विकल्प से निपातन है।",
    listOf(
        ItCase(setOf("01.1023"), affixes = setOf(KrtAffix.KTA), upasargas = setOf("अप"), form = "चि"),
    ), optional = true,
)
