package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.1.17 तिष्ठद्गुप्रभृतीनि च: तिष्ठद्गु, खलेयवम्, आयतीगवम्, सुषमम्, प्राह्णम् are ready-made. */
object TishthadguprabhrtiniCaSutra : SamasaVidhiSutra("2.1.17", "तिष्ठद्गुप्रभृतीनि च",
    "तिष्ठद्गु आदि शब्द अव्ययीभाव निपातित हैं।", setOf(SamasaType.AVYAYIBHAVA), priority = 60) {
    /** The members, and what is ready-made in them. */
    private val ready: Map<Pair<String, String>, Map<Int, String>> = buildMap {
        for (first in listOf("तिष्ठत्", "वहत्")) put(first to "गो", emptyMap())
        put("आयती" to "गो", mapOf(1 to "गव"))
        for (first in listOf("खल", "लून", "लूयमान", "पूत", "पूयमान", "संहृत", "संह्रियमाण")) put(first to "यव", emptyMap())
        for (first in listOf("खल", "संहृत", "संह्रियमाण")) put(first to "बुस", emptyMap())
        put("सम" to "भूमि", emptyMap())
        put("सम" to "पदाति", emptyMap())
        for (first in listOf("सु", "वि")) put(first to "सम", mapOf(1 to "षम"))
        put("निस्" to "सम", mapOf(0 to "निष्", 1 to "षम"))
        put("दुस्" to "सम", mapOf(0 to "दुष्", 1 to "षम"))
        for (first in listOf("अपर", "आयती", "पाप", "पुण्य")) put(first to "सम", emptyMap())
        put("प्र" to "अहन्", mapOf(1 to "अह्ण"))
        for (second in listOf("रथ", "मृग", "दक्षिण")) put("प्र" to second, emptyMap())
        put("अपर" to "दक्षिण", emptyMap())
    }

    override fun applies(context: SamasaRuleContext) = context.padas.size == 2 && (context.purvaPada.upadesha to context.uttaraPada.upadesha) in ready

    override fun apply(context: SamasaRuleContext): SamasaRuleResult =
        formed(context, ready.getValue(context.purvaPada.upadesha to context.uttaraPada.upadesha), keptCase = Vibhakti.SAPTAMI.takeIf { context.purvaPada.upadesha == "खल" })
}
