package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.125 तद्वानासामुपधानो मन्त्र इतीष्टकासु लुक् च मतोः: वर्चस्य, तेजस्य, पयस्य. */
object TadvanasamupadhanoSutra : TaddhitaAffixSutra(
    "4.4.125", "तद्वानासामुपधानो मन्त्र इतीष्टकासु लुक् च मतोः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.ISHTAKA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = listOf("वत्", "मत्").any(stem::endsWith) && state.says(DerivationalEnvironment.CHANDAS)

    /** लुक् च मतोः: the मतुप् of the stem goes. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.deleteTermVarnas(stem.id, stem.varnas.size - 3, 3, sutra)
}
