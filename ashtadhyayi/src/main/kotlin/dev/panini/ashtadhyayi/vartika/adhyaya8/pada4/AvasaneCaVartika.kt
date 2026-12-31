package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 8.4.47: a consonant at the end, before a pause, is doubled: वाक्क्, त्वक्क्, षट्ट्, तत्त्. */
object AvasaneCaVartika : DvitvaVartika("avasane-ca", "अवसाने च यरो द्वे भवत इति वक्तव्यम्", "अवसान में यर् को विकल्प से द्वित्व होता है।",
    // पूर्वत्रासिद्धीयमद्विर्वचने (paribhāṣā): a doubling sees what the later sūtras gave, here the क् of 8.4.56.
    krama = 840057) {
    override fun doubles(sounds: List<Varna>, at: Int, state: DerivationState) = at == sounds.lastIndex && sounds[at] in khay && sounds.getOrNull(at - 1) is Svara &&
        state.context.finalBoundary == SpeechBoundary.AVASANA
}
