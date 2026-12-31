package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.vartika.EkadeshaVartika
import dev.panini.derivation.*

/** Vārttika on 6.1.89: सुखेन ऋतः is सुखार्तः; but परमर्तः, no compound with a tṛtīyā. */
object RteCaTrtiyasamaseVartika : EkadeshaVartika(
    "rte-ca-trtiyasamase", "6.1.89", "ऋते च तृतीयासमासेऽवर्णाद् वृद्धिर्वक्तव्या",
    "तृतीया समास में अवर्ण के बाद ऋत आए तो वृद्धि होती है।", Result.VRDDHI,
) {
    override fun names(left: DerivationTerm, right: DerivationTerm, state: DerivationState) =
        state.inCompound() && state.context.has(DerivationalEnvironment.TRTIYA_SAMASA) && right.beginsWith("ऋत")
}
