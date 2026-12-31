package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 8.4.47: ख्, त् and their like after a sibilant are doubled, स्त्थाली; as others read it, the sibilant after them, वत्स्सः, इक्ष्षुः, अप्स्सराः. */
object SharahKhayahVartika : DvitvaVartika("sharah-khayah", "शरः खयो द्वे भवत इति वक्तव्यम्", "शर् के बाद खय् को, या खय् के बाद शर् को, विकल्प से द्वित्व होता है।") {
    override fun doubles(sounds: List<Varna>, at: Int, state: DerivationState) = sounds.getOrNull(at - 1).let { before -> before in shar && sounds[at] in khay || before in khay && sounds[at] in shar }
}
