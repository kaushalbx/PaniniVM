package dev.panini.ashtadhyayi.vartika.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.4.1: सौस्नातिक, सौखरात्रिक, and सौखशायनिक with both members strengthened. */
object PrcchatauSusnatadibhyahVartika : TaddhitaAffixSutra(
    "vartika:4.4.1:susnatadi", "पृच्छतौ सुस्नातादिभ्यः",
    "सुस्नात आदि से वह ऐसा पूछता है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.PRCCHATI), listOf("ठक्"), ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सुस्नात", "सुखरात्रि", "सुखशयन")

    /** 7.3.20 अनुशतिकादीनां च strengthens the later member too. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = if (stem.isIn("सुखशयन")) state.stemBecomes(stem, "सुखशायन") else state
}
