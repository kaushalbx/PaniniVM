package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.147 आश्चर्यमनित्ये: आश्चर्य means what is out of the ordinary; the स् becomes श् by 8.4.40. Otherwise आचर्य.
 */
object AshcaryamAnityeSutra : SutNipatanaSutra("6.1.147", "आश्चर्यमनित्ये",
    "जो रोज़ नहीं होता, ऐसे अनोखे के अर्थ में आ और चर्य के बीच सुट् होकर आश्चर्य बनता है।", 610147,
    senses = setOf(DerivationalEnvironment.ANITYA),
    entries = listOf(
        SutEntry("आ", "चर्य", Vyanjana.SA),
    ),
)
