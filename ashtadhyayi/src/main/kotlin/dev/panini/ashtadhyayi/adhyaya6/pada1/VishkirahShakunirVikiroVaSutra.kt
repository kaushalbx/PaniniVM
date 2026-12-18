package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.150 विष्किरः शकुनिर्विकिरो वा: a bird is विष्किर or विकिर.
 */
object VishkirahShakunirVikiroVaSutra : SutNipatanaSutra("6.1.150", "विष्किरः शकुनिर्विकिरो वा",
    "पक्षी के अर्थ में वि और किर के बीच विकल्प से सुट् (और ष्) होता है — विष्किर या विकिर।", 610150,
    senses = setOf(DerivationalEnvironment.SHAKUNI),
    entries = listOf(
        SutEntry("वि", "किर", Vyanjana.SSA),
    ), optional = true,
)
