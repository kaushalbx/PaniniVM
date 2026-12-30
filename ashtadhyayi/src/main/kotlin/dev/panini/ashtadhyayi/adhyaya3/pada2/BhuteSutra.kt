package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.2.84 भूते: अग्निष्टोमयाजी, and the lakāras up to 3.2.122. */
object BhuteSutra : LakaraAdhikaraSutra("3.2.84", "भूते", "३.२.१२२ तक कहे गये प्रत्यय भूतकाल में होते हैं।", 320122) {
    override fun matches(context: LakaraAsk) = context.past
}
