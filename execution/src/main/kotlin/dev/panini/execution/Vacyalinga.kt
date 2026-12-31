package dev.panini.execution

/**
 * Words with no gender of their own, which take that of the word they describe (वाच्यलिङ्ग, the विशेष्यनिघ्न words of the kośas):
 * शुष्कं पत्रम्, शुष्का लता. Colours are masculine as names of the colour and take the thing's gender when they describe it
 * (गुणे शुक्लादयः पुंसि गुणिलिङ्गास्तु तद्वति, Amarakośa 1.5). A word that is as often a noun
 * or a name by itself (कृष्ण, अरुण, मुक्त, शून्य) is not here. The words of the kośa come from [dev.panini.derivation.AmaraSenses], each with its line; those written
 * here are ones it does not have in this form.
 */
internal object Vacyalinga {
    private val colours = emptySet<String>()
    private val qualities = setOf("नव", "बृहत्", "उष्ण", "शीत", "शीतल", "निर्मल", "विचित्र", "अद्भुत", "शुभ", "अशुभ", "अलस", "नीरोग", "धार्मिक", "शीघ्र", "अस्पष्ट", "हित", "अहित", "अनित्य", "सन्दिग्ध", "असन्दिग्ध", "विस्मित", "पङ्किल",
        // Amarakośa 3.3: कुशलं शिक्षिते त्रिषु, of the skilled in all three genders.
        "कुशल")
    /** Written as stems and not as root and क्त: 8.2.42 (भिन्न, जीर्ण), 8.2.51 (शुष्क), 8.2.52 (पक्व), 8.2.53 (क्षाम). */
    private val participles = setOf("पिहित", "अपावृत", "विवृत", "संवृत", "उद्घाटित", "समाप्त", "शुष्क", "क्षाम", "खिन्न", "जीर्ण", "शीर्ण", "पतित", "क्षीण", "म्लान", "श्रान्त", "क्लान्त", "नष्ट", "भग्न", "मग्न", "तुष्ट", "क्रुद्ध", "लुब्ध", "मुग्ध", "सिक्त", "विकसित", "भक्त", "स्नात", "वृद्ध", "परिचित", "अपरिचित", "दुःखित")

    private val all = colours + qualities + participles

    fun contains(stem: String): Boolean = stem in all || dev.panini.derivation.AmaraSenses.means(stem, dev.panini.derivation.AmaraSense.QUALITY)
}
