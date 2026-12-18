package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.2.14 राजन्वान् सौराज्ये: राजन् with मतुप् gives राजन्वत् when a land has a good king; elsewhere राजवत्.
 */
internal object RajanvanSaurajyeSutra : VatvaSutra("8.2.14", "राजन्वान् सौराज्ये",
    "अच्छे राजा वाले देश के अर्थ में राजन् से मतुप् होने पर राजन्वत् बनता है, न् का लोप नहीं होता।", 820014,
    senses = setOf(DerivationalEnvironment.SAURAJYA),
    stems = mapOf("राजन्" to "राजन्"))
