package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.151 ह्रस्वाच्चन्द्रोत्तरपदे मन्त्रे: in a mantra, चन्द्र after a member ending in a short vowel takes सुट्: सुश्चन्द्र (स् to श् by 8.4.40).
 */
object HrasvacCandrottarapadeMantreSutra : SutNipatanaSutra("6.1.151", "ह्रस्वाच्चन्द्रोत्तरपदे मन्त्रे",
    "मन्त्र में, ह्रस्व स्वर पर समाप्त पूर्वपद के बाद चन्द्र उत्तरपद हो तो बीच में सुट् होता है, जैसे सुश्चन्द्र।", 610151,
    senses = setOf(DerivationalEnvironment.MANTRA),
    entries = listOf(
        SutEntry("*", "चन्द्र", Vyanjana.SA),
    ),
)
