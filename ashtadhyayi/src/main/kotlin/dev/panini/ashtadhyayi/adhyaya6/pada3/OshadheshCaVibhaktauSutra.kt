package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.132 ओषधेश्च विभक्तावप्रथमायाम्: in a mantra ओषधि ends long before every case but the first: ओषधीभिः, ओषधीभ्यः; not ओषधिः, nor the call ओषधे.
 */
object OshadheshCaVibhaktauSutra : AngaDirghaSutra("6.3.132", "ओषधेश्च विभक्तावप्रथमायाम्",
    "मन्त्र में प्रथमा से भिन्न विभक्ति परे ओषधि का इकार दीर्घ होता है।", 630132, setOf(), setOf(DerivationalEnvironment.MANTRA)) {
    override fun fits(state: DerivationState, stem: DerivationTerm) = stem.surface == "ओषधि" && state.effectiveContext.rupa.vibhakti != Vibhakti.PRATHAMA
}
