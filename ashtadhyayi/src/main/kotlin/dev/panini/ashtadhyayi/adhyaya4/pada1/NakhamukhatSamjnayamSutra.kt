package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.58 नखमुखात् संज्ञायाम्: शूर्पणखा, गौरमुखा as names; a girl with red nails is ताम्रनखी. */
object NakhamukhatSamjnayamSutra : StriNishedhaSutra(
    "4.1.58", "नखमुखात् संज्ञायाम्",
    "संज्ञा में नख और मुख अन्त वाले से ङीष् नहीं होता।",
    forbids = setOf("4.1.54"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.SVANGA) && state.says(DerivationalEnvironment.SAMJNA_VISHAYA) && stem.headIs("नख", "मुख")
}
