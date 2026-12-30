package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.4.1 धातुसम्बन्धे प्रत्ययाः: अग्निष्टोमयाज्यस्य पुत्रो जनिता: the time of one act bends to that of the other. The rules up to 3.4.6 are for such an act. */
object DhatusambandhePratyayahSutra : LakaraAdhikaraSutra("3.4.1", "धातुसम्बन्धे प्रत्ययाः", "दूसरी क्रिया से सम्बद्ध धातु से अन्य काल में कहे प्रत्यय भी होते हैं।", 340006) {
    override fun matches(context: LakaraAsk) = context.means(LakaraArtha.DHATU_SAMBANDHA)
}
