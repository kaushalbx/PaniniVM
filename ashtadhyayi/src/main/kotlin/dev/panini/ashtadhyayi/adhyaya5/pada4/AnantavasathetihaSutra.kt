package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.23 अनन्तावसथेतिहभेषजाञ्ञ्यः: आनन्त्य, आवसथ्य, ऐतिह्य, भैषज्य. */
object AnantavasathetihaSutra : TaddhitaAffixSutra(
    "5.4.23", "अनन्तावसथेतिहभेषजाञ्ञ्यः",
    "अनन्त, आवसथ, इतिह और भेषज से स्वार्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अनन्त", "आवसथ", "इतिह", "भेषज")
}
