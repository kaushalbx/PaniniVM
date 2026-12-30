package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.93 अधिपरी अनर्थकौ: अधि and परि when they add no meaning: कुतोऽध्यागच्छति, कुतः पर्यागच्छति. No case follows; they only are no upasarga. */
object AdhipariAnarthakauSutra : KarmapravacaniyaSutra("1.4.93", "अधिपरी अनर्थकौ",
    "अर्थ न बदलने वाले अधि और परि कर्मप्रवचनीय होते हैं।", holds = { it.word in setOf("अधि", "परि") && it.means(NipataSense.ANARTHAKA) })
