package dev.panini.ashtadhyayi.vartika.adhyaya2.pada1

import dev.panini.ashtadhyayi.vartika.VartikaSetting
import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 2.1.36: ब्राह्मणार्थं पयः, ब्राह्मणार्था यवागूः. */
object ArthenaNityasamasaVartika : SamasaVidhiSutra(
    "vartika:2.1.36:arthena-nitya", "अर्थेन नित्यसमासवचनं सर्वलिङ्गता च वक्तव्या",
    "अर्थ के साथ नित्य समास होता है और विशेष्य का लिङ्ग होता है।",
    setOf(SamasaType.TATPURUSA), priority = 90,
) {
    /** The compound has the gender of what is meant for one, with टाप् where that is feminine. */
    fun names(context: SamasaRuleContext) = VartikaSetting.on && (context.samasaType == SamasaType.TATPURUSA && context.purvaPada.vibhakti == Vibhakti.CHATURTHI && context.uttaraPada.upadesha == "अर्थ")

    override fun applies(context: SamasaRuleContext) = names(context)
}
