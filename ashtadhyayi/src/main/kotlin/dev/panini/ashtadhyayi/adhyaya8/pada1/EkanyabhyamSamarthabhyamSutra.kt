package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.65 एकान्याभ्यां समर्थाभ्याम्: प्र॒जामेका॒ जिन्व॒त्यूर्ज॒मेका॑; not for एक as a number (एको देवानुपा॒ति॒ष्ठ॒त्) (Kāśikā). */
object EkanyabhyamSamarthabhyamSutra : VakyaSvaraSutra("8.1.65", "एकान्याभ्यां समर्थाभ्याम्",
    "वेद में एक, अन्य के योग में पहला तिङन्त विकल्प से अनुदात्त नहीं होता।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.chandas && it.firstVerb && (it.said("अन्य") || it.said("एक") && it.says(VakyaSense.VYAVASTHA))
}
