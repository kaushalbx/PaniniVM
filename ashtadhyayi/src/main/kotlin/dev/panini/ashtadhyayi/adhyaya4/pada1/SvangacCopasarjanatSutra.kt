package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.54 स्वाङ्गाच्चोपसर्जनादसंयोगोपधात्: चन्द्रमुखी or चन्द्रमुखा, अतिकेशी or अतिकेशा; with two consonants before the अ only after अङ्ग, गात्र and कण्ठ (मृद्वङ्गी), so सुगुल्फा. */
object SvangacCopasarjanatSutra : StriAffixSutra(
    "4.1.54", "स्वाङ्गाच्चोपसर्जनादसंयोगोपधात्",
    "असंयोगोपध उपसर्जन स्वाङ्ग अन्त वाले प्रातिपदिक से विकल्प से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.SVANGA) && stem.endsInA() && stem.compoundHeadUpadesha != null && !stem.madeWith("क्त") &&
            (stem.headIs("अङ्ग", "गात्र", "कण्ठ") || !(stem.upadha() is Vyanjana && stem.varnas.getOrNull(stem.varnas.size - 3) is Vyanjana))
}
