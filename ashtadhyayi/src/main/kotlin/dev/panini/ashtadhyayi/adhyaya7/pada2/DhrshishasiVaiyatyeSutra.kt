package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.DerivationalEnvironment.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.19 धृषिशसी वैयात्ये: धृष्टोऽयम्, विशस्तोऽयम्; elsewhere धर्षितः, विशसितः, since वैयात्ये restricts what 7.2.16 and 7.2.15 would give. */
object DhrshishasiVaiyatyeSutra : NisthaItSutra(
    "7.2.19", "धृषिशसी वैयात्ये", "धृष्, शस् से पर निष्ठा को धृष्टता अर्थ में ही इट् नहीं होता।",
    listOf(
        ItCase(setOf("05.0025", "01.0828"), VAIYATYA),
    ),
) {
    /** Any other sense keeps the इट् that 7.2.16 and 7.2.15 would take away. */
    internal fun leaves(dhatu: dev.panini.derivation.DerivationTerm) = dhatu.sourceDhatuId != "05.0025" && dhatu.sourceDhatuId != "01.0828"
}
