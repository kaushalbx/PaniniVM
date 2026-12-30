package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Vyanjana

/** 6.3.10 कारनाम्नि च प्राचां हलादौ: स्तूपेशाणः, दृषदिमाषकः; not before a vowel, as अविकटोरणः. */
object KaranamniCaPracamHaladauSutra : SamasaAlukSutra("6.3.10", "कारनाम्नि च प्राचां हलादौ",
    "प्राच्य देश के कर के नाम में हलादि उत्तरपद परे सप्तमी का अलुक् होता है।", Vibhakti.SAPTAMI) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = SamasaSemanticRelation.EASTERN_DUE in context.semanticRelations && first.isHaladanta() && second.varnas.firstOrNull() is Vyanjana
}
