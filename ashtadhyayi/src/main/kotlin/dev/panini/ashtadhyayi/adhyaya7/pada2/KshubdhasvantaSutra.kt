package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.18 क्षुब्धस्वान्तध्वान्तलग्नम्लिष्टविरिब्धफाण्टबाढानि मन्थमनस्तमःसक्ताविस्पष्टस्वरानायासभृशेषु: क्षुब्धो मन्थः (क्षुभितम्), स्वान्तं मनः (स्वनितम्), ध्वान्तं तमः, लग्नं सक्तम्, म्लिष्टमविस्पष्टम्, विरिब्धं स्वरः, फाण्टमनायासः, बाढं भृशम्. */
object KshubdhasvantaSutra : NisthaItSutra(
    "7.2.18", "क्षुब्धस्वान्तध्वान्तलग्नम्लिष्टविरिब्धफाण्टबाढानि मन्थमनस्तमःसक्ताविस्पष्टस्वरानायासभृशेषु", "मन्थ, मनस्, तमस् आदि अर्थों में क्षुब्ध, स्वान्त, ध्वान्त आदि निपातन हैं।",
    listOf(
        ItCase(setOf("01.0854", "04.0154", "09.0055"), MANTHA, affixes = setOf(KrtAffix.KTA)),
        ItCase(setOf("01.0932", "01.0961"), MANAS_ARTHA, affixes = setOf(KrtAffix.KTA)),
        ItCase(setOf("01.0928", "01.0962"), TAMAS_ARTHA, affixes = setOf(KrtAffix.KTA)),
        ItCase(setOf("01.0895"), SAKTA, affixes = setOf(KrtAffix.KTA), initial = dev.panini.shiksha.Vyanjana.NA),
        ItCase(setOf("01.0233"), AVISPASHTA, affixes = setOf(KrtAffix.KTA), form = "म्लिच्छ्"),
        ItCase(setOf("01.0447"), SVARA_ARTHA, affixes = setOf(KrtAffix.KTA), upasargas = setOf("वि"), form = "रिभ्"),
        ItCase(setOf("01.0955"), ANAYASA, affixes = setOf(KrtAffix.KTA)),
        ItCase(setOf("01.0732"), BHRSHA_ARTHA, affixes = setOf(KrtAffix.KTA)),
    ),
)
