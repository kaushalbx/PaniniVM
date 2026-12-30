package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.49 इन्द्रवरुणभवशर्वरुद्रमृडहिमारण्ययवयवनमातुलाचार्याणामानुक्: इन्द्राणी, भवानी, रुद्राणी; हिमानी a mass of snow, अरण्यानी a great forest, यवानी bad barley, यवनानी the script of the यवनs; मातुलानी or मातुली, उपाध्यायानी or उपाध्यायी, आचार्यानी with न; अर्याणी, क्षत्रियाणी (or अर्या, क्षत्रिया) of the woman herself. */
object IndravarunaSutra : StriAffixSutra(
    "4.1.49", "इन्द्रवरुणभवशर्वरुद्रमृडहिमारण्ययवयवनमातुलाचार्याणामानुक्",
    "इन्द्र, वरुण आदि से ङीष् होता है और आनुक् आगम।",
    "ङीष्", blocks = setOf("4.1.4", "4.1.48", "4.1.63"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        (stem.isIn("इन्द्र", "वरुण", "भव", "शर्व", "रुद्र", "मृड", "मातुल", "उपाध्याय", "आचार्य") && state.says(DerivationalEnvironment.PUMYOGA) ||
            stem.isIn("हिम", "अरण्य", "यव", "यवन") && state.says(DerivationalEnvironment.STRI_VISHESHA) || stem.isIn("अर्य", "क्षत्रिय") && !state.says(DerivationalEnvironment.PUMYOGA))

    override fun declinable(stem: DerivationTerm, state: DerivationState) = stem.isIn("मातुल", "उपाध्याय", "अर्य", "क्षत्रिय")

    override fun shape(state: DerivationState, stem: DerivationTerm) = state.finalBecomes(stem, Svara.AA, Vyanjana.NA)
}
