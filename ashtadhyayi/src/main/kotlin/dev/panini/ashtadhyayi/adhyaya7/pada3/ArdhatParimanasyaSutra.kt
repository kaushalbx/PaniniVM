package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.26 अर्धात् परिमाणस्य पूर्वस्य तु वा: आर्धद्रौणिकम्, अर्धद्रौणिकम्; आर्धकौडविकम्, अर्धकौडविकम्. */
object ArdhatParimanasyaSutra : UttarapadaVrddhiSutra(
    "7.3.26", "अर्धात् परिमाणस्य पूर्वस्य तु वा",
    "अर्ध से पर परिमाणवाची उत्तरपद को नित्य और पूर्वपद को विकल्प से वृद्धि होती है।",
) {
    /** The measures of 5.1.19 and after. */
    internal val measures = listOf("द्रोण", "कुडव", "प्रस्थ", "कंस", "आढक", "खारी", "शूर्प", "निष्क", "पल")

    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = later(stem, measures)?.takeIf { it == 4 && after(stem, listOf("अर्ध")) == 4 && !NatahParasyaSutra.forbids(stem, it) }?.let { MemberVrddhi(it, *FIRST_OPTIONAL) }
}
