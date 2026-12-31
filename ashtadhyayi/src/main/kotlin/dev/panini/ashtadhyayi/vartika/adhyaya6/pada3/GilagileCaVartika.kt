package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: तिमिङ्गिलगिल. */
object GilagileCaVartika : SamasaVidhiSutra(
    "vartika:6.3.70:gilagile-ca", "गिलगिले चेति वक्तव्यम्",
    "गिलगिल परे भी मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "गिलगिल"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
