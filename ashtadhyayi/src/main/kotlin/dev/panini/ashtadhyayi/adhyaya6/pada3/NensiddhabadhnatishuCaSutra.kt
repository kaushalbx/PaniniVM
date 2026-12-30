package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** 6.3.19 नेन्सिद्धबध्नातिषु च: स्थण्डिलवर्ती, सांकाश्यसिद्धः, चक्रबद्धः. */
object NensiddhabadhnatishuCaSutra : SamasaVidhiSutra("6.3.19", "नेन्सिद्धबध्नातिषु च",
    "इन्नन्त, सिद्ध और बध्नाति से बने उत्तरपद परे सप्तमी का अलुक् नहीं होता।", setOf(SamasaType.TATPURUSA, SamasaType.UPAPADA_TATPURUSA), nishedha = true) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.SAPTAMI && (context.uttaraPada.varnas.takeLast(2) == listOf(Svara.I, Vyanjana.NA) && context.uttaraPada.upadesha != "वासिन्" || context.uttaraPada.upadesha in setOf("सिद्ध", "बद्ध"))
}
