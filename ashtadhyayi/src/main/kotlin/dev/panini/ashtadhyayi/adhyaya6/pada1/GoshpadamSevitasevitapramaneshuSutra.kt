package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.145 गोष्पदं सेवितासेवितप्रमाणेषु: गोष्पद, with सुट् and ष्, for a place cows frequent, a place they never reach, or a measure as small as a hoofprint; otherwise गोपद.
 */
object GoshpadamSevitasevitapramaneshuSutra : SutNipatanaSutra("6.1.145", "गोष्पदं सेवितासेवितप्रमाणेषु",
    "गायों के आने-जाने की जगह, जहाँ गायें नहीं जातीं वह जगह, या गाय के खुर जितना माप — इन अर्थों में गोष्पद बनता है।", 610145,
    senses = setOf(DerivationalEnvironment.SEVITA_ASEVITA_PRAMANA),
    entries = listOf(
        SutEntry("गो", "पद", Vyanjana.SSA),
    ),
)
