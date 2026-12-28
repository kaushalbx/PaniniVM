package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.135 द्व्यचोऽतस्तिङः: in a ṛk the अ that ends a verb of two vowels is long: विद्मा हि त्वा, विद्मा शरस्य; not अश्वा भवत वाजिनः (three vowels) or वक्षि यक्षि (no अ).
 */
object DvyacoAtasTinahSutra : SamhitaDirghaSutra("6.3.135", "द्व्यचोऽतस्तिङः",
    "ऋचा में दो स्वरों वाले तिङन्त का अन्तिम अकार दीर्घ होता है।", 630135, setOf(DerivationalEnvironment.RK)) {
    override fun fits(state: DerivationState, word: DerivationTerm, next: DerivationTerm) =
        word.formedPadaRupa?.lakara != null && word.varnas.last() == Svara.A && word.varnas.count { it is Svara } == 2
}
