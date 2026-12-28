package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.68 सगतिरपि तिङ्: यत् काष्ठं प॒च॒ति॒, यत् काष्ठं प्र॒प॒च॒ति॒ (Kāśikā). */
object SagatirApiTinSutra : VakyaSvaraSutra("8.1.68", "सगतिरपि तिङ्",
    "पूजनवाची काष्ठादि से परे तिङन्त, गति सहित भी, अनुदात्त होता है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.pujita && (it.tin || it.word.kind == VakyaWordKind.GATI && it.next?.kind == VakyaWordKind.TINANTA)
}
