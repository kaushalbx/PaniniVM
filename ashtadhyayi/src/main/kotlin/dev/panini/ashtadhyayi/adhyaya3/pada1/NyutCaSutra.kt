package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.147 ण्युट् च: गायनः, गायनी. */
object NyutCaSutra : KrtAffixSutra(
    "3.1.147", "ण्युट् च",
    "शिल्पी अर्थ में गै से ण्युट् भी होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण्युट्"),
) {
    override fun applies(it: KrtAsk) = it.says(DerivationalEnvironment.SHILPIN) && it.root("गै")
}
