package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.42 जानपदकुण्डगोणस्थलभाजनागकालनीलकुशकामुककबराद् वृत्त्यमत्रावपनाकृत्रिमाश्राणास्थौल्यवर्णानाच्छादनायोविकारमैथुनेच्छाकेशवेशेषु: जानपदी a livelihood, कुण्डी a vessel, गोणी a sack, स्थली natural ground, भाजी a cooked dish, नागी a stout one, काली of black colour, नीली not of clothing, कुशी of iron, कामुकी a lustful one, कबरी a braid. Each word has one such sense; elsewhere कुण्डा, काला. */
object JanapadakundaSutra : StriAffixSutra(
    "4.1.42", "जानपदकुण्डगोणस्थलभाजनागकालनीलकुशकामुककबराद् वृत्त्यमत्रावपनाकृत्रिमाश्राणास्थौल्यवर्णानाच्छादनायोविकारमैथुनेच्छाकेशवेशेषु",
    "जानपद आदि ग्यारह शब्दों से क्रमशः वृत्ति आदि ग्यारह अर्थों में ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4", "4.1.15"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("जानपद", "कुण्ड", "गोण", "स्थल", "भाज", "नाग", "काल", "नील", "कुश", "कामुक", "कबर") && state.says(DerivationalEnvironment.STRI_VISHESHA)
}
