package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.156 कारस्करो वृक्षः: कारस्कर is a tree.
 */
object KaraskaroVrkshahSutra : SutNipatanaSutra("6.1.156", "कारस्करो वृक्षः",
    "वृक्ष के नाम के रूप में कार और कर के बीच सुट् होकर कारस्कर बनता है।", 610156,
    senses = setOf(DerivationalEnvironment.VRKSHA),
    entries = listOf(
        SutEntry("कार", "कर", Vyanjana.SA),
    ),
)
