package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.144 अपरस्पराः क्रियासातत्ये: अपरस्पर when an action goes on without break: अपरस्पराः सार्था गच्छन्ति; otherwise अपरपर.
 */
object AparasparahKriyasatatyeSutra : SutNipatanaSutra("6.1.144", "अपरस्पराः क्रियासातत्ये",
    "लगातार होती क्रिया के अर्थ में अपर और पर के बीच सुट् होकर अपरस्पर बनता है।", 610144,
    senses = setOf(DerivationalEnvironment.KRIYA_SATATYA),
    entries = listOf(
        SutEntry("अपर", "पर", Vyanjana.SA),
    ),
)
