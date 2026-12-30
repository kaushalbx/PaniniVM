package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.ashtadhyayi.*
import dev.panini.core.Linga
import dev.panini.core.Vacana

/** 2.4.11 गवाश्वप्रभृतीनि च: गवाश्वम्, अजाविकम्, पुत्रपौत्रम्, as they are listed. */
object GavashvaprabhrtiniCaSutra : DvandvaEkavadSutra("2.4.11", "गवाश्वप्रभृतीनि च",
    "गवाश्वम् आदि एकवत् द्वन्द्व निपातित हैं।", priority = 30) {
    private val listed = setOf("गो अश्व", "गो अविक", "गो एडक", "अज अविक", "अज एडक", "कुब्ज वामन", "कुब्ज कैरातक", "पुत्र पौत्र", "श्वन् चण्डाल", "स्त्री कुमार", "दासी माणवक", "शाटी पिच्छक", "उष्ट्र खर", "उष्ट्र शश",
        "मूत्र शकृत्", "मूत्र पुरीष", "यकृत् मेदस्", "मांस शोणित", "दर्भ शर", "दर्भ पूतीक", "अर्जुन शिरीष", "तृण उलप", "दासी दास", "कुटी कुट", "भागवती भागवत")

    override fun applies(context: SamasaRuleContext) = context.padas.joinToString(" ") { it.upadesha } in listed

    override fun apply(context: SamasaRuleContext): SamasaRuleResult =
        formed(context, if (context.purvaPada.upadesha == "गो") mapOf(0 to "गव") else emptyMap(), linga = Linga.NAPUMSAKA, vacana = Vacana.EKAVACANA)
}
