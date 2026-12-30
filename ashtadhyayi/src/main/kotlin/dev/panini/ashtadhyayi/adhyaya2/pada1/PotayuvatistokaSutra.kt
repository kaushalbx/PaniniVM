package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType

/** 2.1.65 पोटायुवतिस्तोककतिपयगृष्टिधेनुवशावेहद्बष्कयणीप्रवक्तृश्रोत्रियाध्यापकधूर्तैर्जातिः: इभयुवतिः, अग्निस्तोकः, गोधेनुः, कठश्रोत्रियः: the word for the kind comes first. */
object PotayuvatistokaSutra : SamasaVidhiSutra("2.1.65", "पोटायुवतिस्तोककतिपयगृष्टिधेनुवशावेहद्बष्कयणीप्रवक्तृश्रोत्रियाध्यापकधूर्तैर्जातिः",
    "जातिवाची का पोटा, युवति, स्तोक आदि के साथ तत्पुरुष होता है और जातिवाची पहले आता है।", setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA)) {
    override fun applies(context: SamasaRuleContext) = SamasaMorphologicalFeature.JATI in context.purvaPada.morphologicalFeatures && context.uttaraPada.upadesha in setOf("पोटा", "युवति", "स्तोक", "कतिपय", "गृष्टि", "धेनु", "वशा", "वेहत्", "बष्कयणी", "प्रवक्तृ", "श्रोत्रिय", "अध्यापक", "धूर्त")
}
