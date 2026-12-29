package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.Vyanjana

/** 4.3.138 त्रपुजतुनोः षुक्: त्रापुष, जातुष. */
object TrapujatunohShukSutra : TaddhitaAffixSutra(
    "4.3.138", "त्रपुजतुनोः षुक्",
    "त्रपु और जतु से विकार में अण् और षुक् आगम होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अण्"), blocks = setOf("4.3.139"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("त्रपु", "जतु")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = 
        state.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, stem.varnas + Vyanjana.SSA, emptyMap(), sutra)
}
