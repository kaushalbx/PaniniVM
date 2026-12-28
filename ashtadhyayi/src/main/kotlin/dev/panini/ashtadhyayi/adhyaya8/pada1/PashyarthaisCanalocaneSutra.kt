package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.25 पश्यार्थैश्चानालोचने: ग्रामस्त्वां समीक्ष्यागतः (Kāśikā). */
object PashyarthaisCanalocaneSutra : VakyaSvaraSutra("8.1.25", "पश्यार्थैश्चानालोचने",
    "अनालोचन अर्थ वाले पश्यार्थक धातु के योग में वाम्-नौ आदि नहीं होते।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.enclitic && it.says(VakyaSense.ANALOCANA)
}
