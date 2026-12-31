package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 8.4.47: a stop or nasal after a semivowel is doubled, उल्क्का, वल्म्मीक; as others read it, the semivowel after a stop, दध्य्यत्र, मध्व्वत्र. */
object YanoMayahVartika : DvitvaVartika("yano-mayah", "यणो मयो द्वे भवत इति वक्तव्यम्", "यण् के बाद मय् को, या मय् के बाद यण् को, विकल्प से द्वित्व होता है।") {
    override fun doubles(sounds: List<Varna>, at: Int, state: DerivationState) = sounds.getOrNull(at - 1).let { before ->
        before in yan && sounds[at] in may || before in may && sounds[at] in yan && sounds.getOrNull(at - 2) is Svara && sounds.getOrNull(at + 1) is Svara }
}
