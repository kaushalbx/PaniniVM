package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.142 संपृचानुरुधाङ्यमाङ्यसपरिसृसंसृजपरिदेविसंज्वरपरिक्षिपपरिरटपरिवदपरिदहपरिमुहदुषद्विषद्रुहदुहयुजाक्रीडविविचत्यजरजभजातिचरापचरामुषाभ्याहनश्च: सम्पर्किन्, अनुरोधिन्, आयामिन्. */
object SamprcanurudhaSutra : KrtAffixSutra(
    "3.2.142", "संपृचानुरुधाङ्यमाङ्यसपरिसृसंसृजपरिदेविसंज्वरपरिक्षिपपरिरटपरिवदपरिदहपरिमुहदुषद्विषद्रुहदुहयुजाक्रीडविविचत्यजरजभजातिचरापचरामुषाभ्याहनश्च",
    "संपृच् आदि से शील अर्थ में घिनुण् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("घिनुँण्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "सम्" && it.root("पृच्") || it.pre == "अनु" && it.root("रुध्") || it.pre == "आङ्" && it.root("यम्") || it.pre == "आङ्" && it.root("यस्") || it.pre == "परि" && it.root("सृ") || it.pre == "सम्" && it.root("सृज्") || it.pre == "परि" && it.root("देव्") || it.pre == "सम्" && it.root("ज्वर्") || it.pre == "परि" && it.root("क्षिप्") || it.pre == "परि" && it.root("रट्") || it.pre == "परि" && it.root("वद्") || it.pre == "परि" && it.root("दह्") || it.pre == "परि" && it.root("मुह्") || it.pres.isEmpty() && it.root("दुष्") || it.pres.isEmpty() && it.root("द्विष्") || it.pres.isEmpty() && it.root("द्रुह्") || it.pres.isEmpty() && it.root("दुह्") || it.pres.isEmpty() && it.root("युज्") || it.pre == "आङ्" && it.root("क्रीड्") || it.pre == "वि" && it.root("विच्") || it.pres.isEmpty() && it.root("त्यज्") || it.pres.isEmpty() && it.root("रञ्ज्") || it.pres.isEmpty() && it.root("भज्") || it.pre == "अति" && it.root("चर्") || it.pre == "अप" && it.root("चर्") || it.pre == "आङ्" && it.root("मुष्") || it.pres == listOf("अभि", "आङ्") && it.root("हन्")
}
