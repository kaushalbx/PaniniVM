package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Vyanjana

/**
 * 6.1.155 कास्तीराजस्तुन्दे नगरे: कास्तीर and अजस्तुन्द as names of towns.
 */
object KastiraAjastundeNagareSutra : SutNipatanaSutra("6.1.155", "कास्तीराजस्तुन्दे नगरे",
    "नगर के नाम के रूप में कास्तीर और अजस्तुन्द में सुट् होता है।", 610155,
    senses = setOf(DerivationalEnvironment.NAGARA),
    entries = listOf(
        SutEntry("का", "तीर", Vyanjana.SA),
        SutEntry("अज", "तुन्द", Vyanjana.SA),
    ),
)
