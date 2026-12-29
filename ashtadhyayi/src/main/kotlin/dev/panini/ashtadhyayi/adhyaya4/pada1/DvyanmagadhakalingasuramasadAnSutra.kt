package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.170 द्व्यञ्मगधकलिङ्गसूरमसादण्: आङ्ग, वाङ्ग, मागध, कालिङ्ग. */
object DvyanmagadhakalingasuramasadAnSutra : TaddhitaAffixSutra(
    "4.1.170", "द्व्यञ्मगधकलिङ्गसूरमसादण्",
    "दो अच् वाले, मगध, कलिङ्ग और सूरमस से अण् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("अण्"), blocks = setOf("4.1.168", "4.1.95"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_KSHATRIYA) && (stem.svaraCount() == 2 || stem.isIn("मगध", "कलिङ्ग", "सूरमस"))
}
