package dev.panini.ashtadhyayi.vartika.adhyaya2.pada2

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 2.2.9: सर्वश्वेत, whiter than all; सर्वमहत्. */
object GunattarenaTaralopaVartika : SamasaVidhiSutra(
    "vartika:2.2.9:gunat-tarena", "गुणात्तरेण तरलोपश्चेति वक्तव्यम्",
    "निर्धारण षष्ठी का तरप्-अन्त गुणवाची से समास होता है और तर का लोप होता है।",
    setOf(SamasaType.TATPURUSA), priority = 90,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.upadesha == "सर्व" && context.purvaPada.vibhakti == Vibhakti.SASTHI && context.uttaraPada.upadesha.toVarnas().let { it.size > 5 && it.takeLast(4) == "तर".toVarnas() }

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(context.padas.lastIndex to context.uttaraPada.varnas.dropLast(4).toDevanagari()))
}
