package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.70 गतिर्गतौ: अ॒भ्युद्ध॑रति (Kāśikā). */
object GatirGatauSutra : VakyaSvaraSutra("8.1.70", "गतिर्गतौ",
    "गति परे हो तो गति अनुदात्त होती है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.word.kind == VakyaWordKind.GATI && it.next?.kind == VakyaWordKind.GATI
}
