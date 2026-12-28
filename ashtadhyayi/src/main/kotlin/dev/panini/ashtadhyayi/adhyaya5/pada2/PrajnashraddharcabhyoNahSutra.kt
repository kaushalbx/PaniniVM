package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.101 प्रज्ञाश्रद्धार्चाभ्यो णः: प्राज्ञ, श्राद्ध, आर्च, वार्त्त. */
object PrajnashraddharcabhyoNahSutra : TaddhitaAffixSutra(
    "5.2.101", "प्रज्ञाश्रद्धार्चाभ्यो णः",
    "प्रज्ञा, श्रद्धा, अर्चा, वृत्ति से मत्वर्थ में ण होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ण"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रज्ञा", "श्रद्धा", "अर्चा", "वृत्ति")
}
