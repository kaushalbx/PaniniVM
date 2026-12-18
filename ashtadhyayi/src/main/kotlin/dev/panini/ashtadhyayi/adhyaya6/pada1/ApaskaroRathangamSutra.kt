package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.149 अपस्करो रथाङ्गम्: अपस्कर is a part of a chariot; otherwise अपकर.
 */
object ApaskaroRathangamSutra : SutNipatanaSutra("6.1.149", "अपस्करो रथाङ्गम्",
    "रथ के किसी अंग के अर्थ में अप और कर के बीच सुट् होकर अपस्कर बनता है।", 610149,
    senses = setOf(DerivationalEnvironment.RATHANGA),
    entries = listOf(
        SutEntry("अप", "कर", Vyanjana.SA),
    ),
)
