package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.154 मस्करमस्करिणौ वेणुपरिव्राजकयोः: मस्कर, a bamboo, and मस्करिन्, a wandering ascetic, from मा with कर/करिन्: मा is shortened and सुट् added.
 */
object MaskaraMaskarinauSutra : SutNipatanaSutra("6.1.154", "मस्करमस्करिणौ वेणुपरिव्राजकयोः",
    "बाँस के अर्थ में मस्कर और परिव्राजक (संन्यासी) के अर्थ में मस्करिन् बनता है — मा का ह्रस्व होकर बीच में सुट् आता है।", 610154,
    senses = setOf(DerivationalEnvironment.VENU, DerivationalEnvironment.PARIVRAJAKA),
    entries = listOf(
        SutEntry("मा", "कर", Vyanjana.SA, leftAs = "म"),
        SutEntry("मा", "करिन्", Vyanjana.SA, leftAs = "म"),
    ),
)
