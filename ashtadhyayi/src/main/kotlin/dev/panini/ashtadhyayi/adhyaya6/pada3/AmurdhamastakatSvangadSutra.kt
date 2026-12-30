package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.SamasaType
import dev.panini.core.Vibhakti

/** 6.3.12 अमूर्धमस्तकात् स्वाङ्गादकामे: कण्ठेकालः, उरसिलोमा; but मूर्धशिखः, मुखकामः. */
object AmurdhamastakatSvangadSutra : SamasaAlukSutra("6.3.12", "अमूर्धमस्तकात् स्वाङ्गादकामे",
    "मूर्धन् और मस्तक से भिन्न अपने अङ्ग की सप्तमी का काम से भिन्न उत्तरपद परे अलुक् होता है।", Vibhakti.SAPTAMI, types = setOf(SamasaType.BAHUVRIHI)) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = SamasaSemanticRelation.BODY_PART in context.semanticRelations && first.isHaladanta() && first.upadesha !in setOf("मूर्धन्", "मस्तक") && second.upadesha != "काम"
}
