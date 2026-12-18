package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.157 पारस्करप्रभृतीनि च संज्ञायाम्: पारस्कर and the rest, as names: पारस्कर, रथस्पा, तस्कर and बृहस्पति (with the final त् dropped), वनस्पति, प्रायश्चित्त and प्रायश्चित्ति.
 */
object PaaraskaraPrabhrtiniSutra : SutNipatanaSutra("6.1.157", "पारस्करप्रभृतीनि च संज्ञायाम्",
    "नाम के रूप में पारस्कर आदि शब्दों में सुट् होता है, जैसे पारस्कर, तस्कर, बृहस्पति, वनस्पति, प्रायश्चित्त।", 610157,
    senses = setOf(DerivationalEnvironment.SAMJNA),
    entries = listOf(
        SutEntry("पार", "कर", Vyanjana.SA),
        SutEntry("रथ", "पा", Vyanjana.SA),
        SutEntry("तद्", "कर", Vyanjana.SA, leftAs = "त"),
        SutEntry("बृहत्", "पति", Vyanjana.SA, leftAs = "बृह"),
        SutEntry("वन", "पति", Vyanjana.SA),
        SutEntry("प्राय", "चित्त", Vyanjana.SA),
        SutEntry("प्राय", "चित्ति", Vyanjana.SA),
    ),
)
