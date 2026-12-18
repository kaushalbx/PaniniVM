package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.143 कुस्तुम्बुरूणि जातिः: कुस्तुम्बुरु names a kind of plant; elsewhere कुतुम्बुरु.
 */
object KustumburuniJatihSutra : SutNipatanaSutra("6.1.143", "कुस्तुम्बुरूणि जातिः",
    "एक वनस्पति-जाति के नाम में कु और तुम्बुरु के बीच सुट् होकर कुस्तुम्बुरु बनता है।", 610143,
    senses = setOf(DerivationalEnvironment.JATI),
    entries = listOf(
        SutEntry("कु", "तुम्बुरु", Vyanjana.SA),
    ),
)
