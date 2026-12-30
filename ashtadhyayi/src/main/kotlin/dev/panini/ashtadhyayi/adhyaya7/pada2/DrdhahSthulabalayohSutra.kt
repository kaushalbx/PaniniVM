package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.20 दृढः स्थूलबलयोः: दृढः स्थूलः, दृढो बलवान्; elsewhere दृंहितम्, दृहितम्. */
object DrdhahSthulabalayohSutra : NisthaItSutra(
    "7.2.20", "दृढः स्थूलबलयोः", "स्थूल और बलवान् अर्थ में दृढ निपातन है।",
    listOf(
        ItCase(setOf("01.0834", "01.0835"), STHULA_BALAVAT, affixes = setOf(KrtAffix.KTA), form = "दृ", initial = dev.panini.shiksha.Vyanjana.DDHA),
    ),
)
