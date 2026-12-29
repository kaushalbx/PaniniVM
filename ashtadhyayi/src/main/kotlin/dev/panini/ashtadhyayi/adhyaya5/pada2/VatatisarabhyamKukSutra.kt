package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 5.2.129 वातातिसाराभ्यां कुक्च: वातकिन्, अतिसारकिन्; and पिशाचकिन् by the vārttika. */
object VatatisarabhyamKukSutra : TaddhitaAffixSutra(
    "5.2.129", "वातातिसाराभ्यां कुक्च",
    "वात और अतिसार से मत्वर्थ में इनि होता है और उन्हें कुक् का आगम होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वात", "अतिसार", "पिशाच")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, (stem.varnas + "क्".toVarnas()).toDevanagari())
}
