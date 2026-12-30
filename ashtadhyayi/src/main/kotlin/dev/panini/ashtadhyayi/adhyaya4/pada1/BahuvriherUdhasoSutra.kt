package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.25 बहुव्रीहेरूधसो ङीष्: घटोध्नी, a cow with an udder like a jar, once 5.4.131 has made घटोधन्. */
object BahuvriherUdhasoSutra : StriAffixSutra(
    "4.1.25", "बहुव्रीहेरूधसो ङीष्",
    "ऊधस् अन्त वाले बहुव्रीहि से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.5", "4.1.12", "4.1.13", "4.1.28"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.headIs("ऊधस्") && stem.varnas.lastOrNull() == Vyanjana.NA && state.says(DerivationalEnvironment.BAHUVRIHI)
}
