package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.2.13 उदन्वानुदधौ च: उदक with मतुप् gives उदन्वत् for the ocean, and as a name.
 */
internal object UdanvanUdadhauCaSutra : VatvaSutra("8.2.13", "उदन्वानुदधौ च",
    "समुद्र के अर्थ में, और नाम के रूप में भी, उदक से मतुप् होने पर उदन्वत् बनता है।", 820013,
    senses = setOf(DerivationalEnvironment.UDADHI, DerivationalEnvironment.SAMJNA),
    stems = mapOf("उदक" to "उदन्"))
