package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.28 अन उपधालोपिनोऽन्यतरस्याम्: बहुराज्ञी; otherwise बहुराजा and the bare stem. सुपर्वन् keeps its अ (6.4.137), so it has no ङीप्. */
object AnaUpadhalopinoSutra : StriAffixSutra(
    "4.1.28", "अन उपधालोपिनोऽन्यतरस्याम्",
    "जिस अन्नन्त बहुव्रीहि में उपधालोप होता है उससे विकल्प से ङीप् होता है।",
    "ङीप्", blocks = setOf("4.1.5", "4.1.11", "4.1.12", "4.1.13"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.NA) && state.says(DerivationalEnvironment.BAHUVRIHI) && !stem.isInVan() &&
            !dev.panini.ashtadhyayi.adhyaya6.pada4.AllopoAnahSutra.afterClusterInVaOrMa(stem)
}
