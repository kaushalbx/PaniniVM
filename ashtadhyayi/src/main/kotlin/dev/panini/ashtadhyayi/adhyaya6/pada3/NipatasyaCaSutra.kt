package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.136 निपातस्य च: in a ṛk a particle ends long: एवा ते, अच्छा. The speaker says that the word is a particle.
 */
object NipatasyaCaSutra : SamhitaDirghaSutra("6.3.136", "निपातस्य च",
    "ऋचा में निपात का अन्तिम स्वर दीर्घ होता है।", 630136, setOf(DerivationalEnvironment.RK)) {
    override fun fits(state: DerivationState, word: DerivationTerm, next: DerivationTerm) =
        state.samjnas.any { it.targetId == word.id && it.samjna == Samjna.NIPATA } && word.varnas.size > 1
}
