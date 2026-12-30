package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/** 6.3.21 षष्ठ्या आक्रोशे: चौरस्यकुलम्; and by the vārttikas वाचोयुक्तिः, दिशोदण्डः, पश्यतोहरः, देवानांप्रियः, शुनःशेपः, दिवोदासः. */
object ShashthyaAkrosheSutra : SamasaAlukSutra("6.3.21", "षष्ठ्या आक्रोशे",
    "निन्दा में षष्ठी का अलुक् होता है।", Vibhakti.SASTHI) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = SamasaSemanticRelation.CENSURE in context.semanticRelations && first.isHaladanta() && second.upadesha != "पुत्र" || "${first.upadesha} ${second.upadesha}" in ready

    private val ready = setOf("वाच् युक्ति", "दिश् दण्ड", "पश्यत् हर", "देव प्रिय", "श्वन् शेप", "श्वन् पुच्छ", "श्वन् लाङ्गूल", "दिव् दास")
}
