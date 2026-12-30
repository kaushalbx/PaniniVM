package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.isIn
import dev.panini.derivation.*

/** The धा of 5.3.42 or 5.3.43 when it stands after one of [stems] and nothing has been put for it. */
internal fun DerivationState.dhaAfter(vararg stems: String): DerivationTerm? = terms.takeIf { it.size == 2 && it[0].isIn(*stems) && context.requestedMeaning in setOf(DerivationalMeaning.VIDHA, DerivationalMeaning.ADHIKARANA_VICALA) }
    ?.last()?.takeIf { it.upadesha == "धा" }

/** [affix] takes the place of [dha] with its markers still on it. */
internal fun DerivationState.dhaBecomes(dha: DerivationTerm, affix: String, sutra: String): DerivationState = copy(terms = terms.map {
    if (it.id != dha.id) it else DerivationTerm("taddhita", affix, TermKind.PRATYAYA, upadesha = affix, createdBySutra = sutra, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
}, stage = DerivationStage.PRATYAYA_SELECTED)
