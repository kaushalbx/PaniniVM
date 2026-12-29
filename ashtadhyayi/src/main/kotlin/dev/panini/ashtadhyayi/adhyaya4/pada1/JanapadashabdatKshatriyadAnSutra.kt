package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.168 जनपदशब्दात् क्षत्रियादञ्: पाञ्चाल, ऐक्ष्वाक, वैदेह; also of the king of the land (vārttika). A brahmin named पञ्चाल has the son पाञ्चालि. */
object JanapadashabdatKshatriyadAnSutra : TaddhitaAffixSutra(
    "4.1.168", "जनपदशब्दात् क्षत्रियादञ्",
    "जो शब्द जनपद और क्षत्रिय दोनों का नाम है, उससे अपत्य में अञ् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अञ्"), blocks = setOf("4.1.95", "4.1.99", "4.1.112"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_KSHATRIYA)
}
