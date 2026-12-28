package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.116 कर्मणि च येन संस्पर्शात्कर्तुः शरीरसुखम्: पयःपान, ओदनभोजन. */
object KarmaniCaYenaSutra : KrtAffixSutra(
    "3.3.116", "कर्मणि च येन संस्पर्शात्कर्तुः शरीरसुखम्",
    "जिस कर्म के स्पर्श से सुख हो, उसके उपपद रहते ल्युट् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA),
    affixes = listOf("ल्युट्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.says(SHARIRA_SUKHA)
}
