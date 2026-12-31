package dev.panini.ashtadhyayi.vartika.adhyaya5.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*

/** Vārttikas on 5.3.32: पश्चार्ध, and after a word for a direction दक्षिणपश्चार्ध, उत्तरपश्चार्ध. */
object ArdhottarapadasyaPashcabhavaVartika : SamasaVidhiSutra(
    "vartika:5.3.32:ardhottarapadasya", "विनापि पूर्वपदेन पश्चभावो वक्तव्यः",
    "अर्ध परे अपर को पश्च होता है, चाहे उससे पहले दिशावाची शब्द हो या न हो।",
    setOf(SamasaType.TATPURUSA, SamasaType.KARMADHARAYA), priority = 60,
) {
    override fun applies(context: SamasaRuleContext) = context.uttaraPada.upadesha == "अर्ध" && context.padas[context.padas.lastIndex - 1].upadesha == "अपर"

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(context.padas.lastIndex - 1 to "पश्च"))
}
