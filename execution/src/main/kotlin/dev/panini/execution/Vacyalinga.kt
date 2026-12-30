package dev.panini.execution

/**
 * Words with no gender of their own, which take that of the word they describe (वाच्यलिङ्ग, the विशेष्यनिघ्न words of the kośas):
 * शुष्कं पत्रम्, शुष्का लता. Colours are masculine as names of the colour and take the thing's gender when they describe it
 * (गुणे शुक्लादयः पुंसि गुणिलिङ्गास्तु तद्वति, Amarakośa 1.5). A word that is as often a noun
 * or a name by itself (कृष्ण, अरुण, मुक्त, शून्य) is not here.
 */
internal object Vacyalinga {
    private val colours = setOf("शुक्ल", "श्वेत", "धवल", "नील", "पीत", "रक्त", "लोहित", "हरित", "पाण्डुर", "धूसर", "पिङ्गल")
    private val qualities = setOf("दीर्घ", "ह्रस्व", "उन्नत", "विशाल", "स्थूल", "कृश", "सूक्ष्म", "नूतन", "नवीन", "पुरातन", "सुन्दर", "शोभन", "रम्य", "मनोहर", "उष्ण", "शीत", "शीतल",
        "कठिन", "कठोर", "कोमल", "मधुर", "तीक्ष्ण", "गम्भीर", "निर्मल", "मलिन", "प्रिय", "निपुण", "चपल", "भीषण", "विचित्र", "अद्भुत", "शुभ", "अशुभ", "उत्तम", "अधम", "एकाकिन्", "अलस",
        "महत्", "बृहत्", "उच्च", "नीच", "वक्र", "मृदु", "अल्प")
    /** Written as stems and not as root and क्त: 8.2.42 (भिन्न, जीर्ण), 8.2.51 (शुष्क), 8.2.52 (पक्व), 8.2.53 (क्षाम). */
    private val participles = setOf("पिहित", "आवृत", "अपावृत", "विवृत", "संवृत", "उद्घाटित", "सिद्ध", "समाप्त", "शुष्क", "पक्व", "क्षाम", "भिन्न", "छिन्न", "खिन्न", "जीर्ण", "शीर्ण", "पूर्ण", "पतित", "क्षीण", "म्लान", "श्रान्त", "क्लान्त", "शान्त", "प्रसन्न", "नष्ट", "भग्न", "मग्न", "रुग्ण",
        "तुष्ट", "क्रुद्ध", "लुब्ध", "मुग्ध", "दग्ध", "सिक्त", "त्यक्त", "बद्ध", "विकसित", "छन्न", "भक्त", "स्नात", "वृद्ध", "परिचित", "अपरिचित", "दुःखित")

    private val all = colours + qualities + participles

    fun contains(stem: String): Boolean = stem in all
}
