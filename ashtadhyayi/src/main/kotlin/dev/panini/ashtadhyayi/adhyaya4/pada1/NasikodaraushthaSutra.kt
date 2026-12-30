package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.55 नासिकोदरौष्ठजङ्घादन्तकर्णशृङ्गाच्च: तुङ्गनासिकी, बिम्बोष्ठी, चारुकर्णी, or with टाप्; so पुच्छ by the vārttika, always after कबर, मणि, विष, शर, and पक्ष and पुच्छ of a likeness always (उलूकपक्षी). */
object NasikodaraushthaSutra : StriAffixSutra(
    "4.1.55", "नासिकोदरौष्ठजङ्घादन्तकर्णशृङ्गाच्च",
    "नासिका, उदर, ओष्ठ, जङ्घा, दन्त, कर्ण, शृङ्ग अन्त वाले से विकल्प से ङीष् होता है।",
    "ङीष्", blocks = setOf("4.1.4", "4.1.54"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.endsInA() && (state.says(DerivationalEnvironment.SVANGA) && stem.headIs("नासिका", "उदर", "ओष्ठ", "जङ्घा", "दन्त", "कर्ण", "शृङ्ग", "पुच्छ") || state.says(DerivationalEnvironment.UPAMA) && stem.headIs("पक्ष", "पुच्छ"))

    override fun declinable(stem: DerivationTerm, state: DerivationState) = !(stem.headIs("पुच्छ") && stem.purvapadaUpadesha in setOf("कबर", "मणि", "विष", "शर") || state.says(DerivationalEnvironment.UPAMA))
}
