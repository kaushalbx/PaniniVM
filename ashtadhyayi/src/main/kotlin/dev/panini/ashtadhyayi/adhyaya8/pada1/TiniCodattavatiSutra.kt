package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.71 तिङि चोदात्तवति: यत् प्र॒पच॑ति (Kāśikā). */
object TiniCodattavatiSutra : VakyaSvaraSutra("8.1.71", "तिङि चोदात्तवति",
    "उदात्तयुक्त तिङन्त परे हो तो गति अनुदात्त होती है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.word.kind == VakyaWordKind.GATI && it.next?.kind == VakyaWordKind.TINANTA && it.step.udattavat
}
