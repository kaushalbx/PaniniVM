package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.70: अस्तुंकार. */
object AstusatyagadasyaKaraVartika : SamasaVidhiSutra(
    "vartika:6.3.70:astoh-kare", "अस्तुसत्यागदस्य कार इति वक्तव्यम्",
    "कार परे अस्तु को भी मुम् आगम होता है।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA, SamasaType.UPAPADA_TATPURUSA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "अस्तु" && context.uttaraPada.upadesha == "कार"

    override fun apply(context: SamasaRuleContext) = withMum(context, number)
}
