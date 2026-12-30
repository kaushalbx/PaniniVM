package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.shiksha.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.3.27 नातः परस्य: अर्धप्रस्थिकः, आर्धप्रस्थिकः; अर्धकंसिकः, आर्धकंसिकः. */
object NatahParasyaSutra : UttarapadaVrddhiSutra(
    "7.3.27", "नातः परस्य",
    "अर्ध से पर परिमाणवाची के अकार को वृद्धि नहीं होती, पूर्वपद को विकल्प से होती है।",
) {
    internal fun forbids(stem: List<Varna>, start: Int) = stem.drop(start).first { it is Svara } == Svara.A

    override fun place(stem: List<Varna>, state: DerivationState): MemberVrddhi? = later(stem, ArdhatParimanasyaSutra.measures)?.takeIf { it == 4 && after(stem, listOf("अर्ध")) == 4 && forbids(stem, it) }?.let { MemberVrddhi(it, true to false, false to false) }
}
