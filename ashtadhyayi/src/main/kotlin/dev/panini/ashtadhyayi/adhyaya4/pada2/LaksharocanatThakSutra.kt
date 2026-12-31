package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.2 लाक्षारोचनाट्ठक्: लाक्षिक, रौचनिक.
 *
 * Vārttika: `PitatKanVartika`.
 */
object LaksharocanatThakSutra : TaddhitaAffixSutra(
    "4.2.2", "लाक्षारोचनाट्ठक्",
    "लाक्षा, रोचना आदि से रँगा हुआ अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.RAKTA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("लाक्षा", "रोचना", "शकल", "कर्दम")
}
