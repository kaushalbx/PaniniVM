package dev.panini.execution.binding

import dev.panini.derivation.AmaraSense
import dev.panini.derivation.AmaraSenses

/**
 * What some nouns mean, where the kāraka turns on it and no ending shows it. The senses come from the Amarakośa ([AmaraSenses]); the short lists here add words
 * that it has in another form or not at all. A word in neither is read by its case alone.
 */
internal object WordKinds {
    private fun isPassion(stem: String?): Boolean = stem in passions || AmaraSenses.means(stem, AmaraSense.STATE)

    /** States that come over one. Whatever is done through them, they are its reason (2.3.23 हेतौ) and no tool taken up for it: लोभेन पतति, क्रोधेन हन्ति. */
    private val passions = setOf("लोभ", "विषाद", "आलस्य", "अनुराग", "द्वेष", "तृष्णा", "क्षुधा")

    /** Qualities one has. They are a reason too, but one can also win something by them (धैर्येण शत्रुं जयति). */
    private val virtues = setOf("विनय", "धैर्य", "शौर्य", "जाड्य", "पाण्डित्य", "औद्धत्य", "उत्साह", "सत्य", "दान", "तपस्", "पुण्य", "पाप", "धर्म")

    /** 2.3.23: the instrumental of a reason. */
    fun isReason(stem: String?, hasObject: Boolean): Boolean = isPassion(stem) || !hasObject && stem in virtues

    /** 2.3.25 विभाषा गुणेऽस्त्रियाम्: the ablative of a quality. One does not leave it behind on the way to something: विनयात् पात्रतां याति. */
    fun isQuality(stem: String?): Boolean = isPassion(stem) || stem in virtues

    /** A limb acts for its owner, so it is the means and never the one made to act: गजः शुण्डया वृक्षम् उन्मूलयति. */
    fun isLimb(stem: String?): Boolean = stem in limbs || AmaraSenses.means(stem, AmaraSense.LIMB)

    /** What is told, beside the one it is told to: राजानं सत्यं वदति. */
    fun isSaying(stem: String?): Boolean = stem in sayings

    private val sayings = setOf("सत्य", "असत्य", "अनृत", "मिथ्या", "वचन", "वचस्", "वाक्य", "वाच्", "वाणी", "कथा", "वृत्तान्त", "वार्त्ता", "वार्ता", "सन्देश", "धर्म", "रहस्य", "हित")

    private val limbs = setOf("शुण्डा", "अङ्गुली", "चञ्चू", "शृङ्ग")
}
