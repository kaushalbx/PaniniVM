package dev.panini.ashtadhyayi.adhyaya2.pada1

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.KrtAffix
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 2.1.33 कृत्यैरधिकार्थवचने: काकपेया नदी, a river a crow can drink up; श्वलेह्यः कूपः. */
object KrtyairAdhikarthavacaneSutra : SamasaVidhiSutra("2.1.33", "कृत्यैरधिकार्थवचने",
    "कर्ता या करण की तृतीया का कृत्यान्त के साथ अतिशयोक्ति में तत्पुरुष होता है।", setOf(SamasaType.TATPURUSA)) {
    private val krtyas = setOf(KrtAffix.YAT, KrtAffix.NYAT, KrtAffix.TAVYAT, KrtAffix.ANIYAR)

    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.TRTIYA && context.uttaraPada.krtAffix in krtyas && SamasaSemanticRelation.OVERSTATEMENT in context.semanticRelations
}
