package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.30 निपातैर्यद्यदिहन्तकुविन्नेच्चेच्चण्कच्चिद्यत्रयुक्तम्: यदि पच॑ति, स चेद् भु॒ङ्क्ते, अयं च म॒रि॒ष्यति॑ (च for चेत्) (Kāśikā). */
object NipatairYadyadiSutra : VakyaSvaraSutra("8.1.30", "निपातैर्यद्यदिहन्तकुविन्नेच्चेच्चण्कच्चिद्यत्रयुक्तम्",
    "यत्, यदि, हन्त, कुवित्, नेत्, चेत्, चण्, कच्चित्, यत्र निपातों से युक्त तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && (it.yukta("हन्त") && !it.sopasargaLot || // 8.1.54 makes that optional
        it.yukta("यत्", "यदि", "कुवित्", "नेत्", "चेत्", "कच्चित्", "यत्र") || it.says(VakyaSense.CED_ARTHA) && it.yukta("च"))
}
