package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.35 छन्दस्यनेकमपि साकाङ्क्षम्: अनृतं हि मत्तो वद॑ति, पाप्मा एनं विपुनाति॑; but अग्निर्हि पूर्वमुदज॑यत्, तमिन्द्रोऽनू॒द॒ज॒य॒त् (Kāśikā). */
object ChandasyAnekamSutra : VakyaSvaraSutra("8.1.35", "छन्दस्यनेकमपि साकाङ्क्षम्",
    "वेद में हि से युक्त साकाङ्क्ष अनेक तिङन्त भी, कभी एक ही, अनुदात्त नहीं होते।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.chandas && !it.firstVerb && it.said("हि")
}
