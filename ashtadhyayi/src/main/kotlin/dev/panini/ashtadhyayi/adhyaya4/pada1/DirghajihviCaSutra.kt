package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.59 दीर्घजिह्वी च च्छन्दसि: दीर्घजिह्वी in the Veda, against the two consonants before its अ. */
object DirghajihviCaSutra : StriAffixSutra(
    "4.1.59", "दीर्घजिह्वी च च्छन्दसि",
    "छन्द में दीर्घजिह्वी निपातन है।",
    "ङीष्", blocks = setOf("4.1.4"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.CHANDAS) && stem.isIn("दीर्घजिह्व")
}
