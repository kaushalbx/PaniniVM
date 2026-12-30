package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.9 येषां च विरोधः शाश्वतिकः: अहिनकुलम्, मार्जारमूषकम्: natural enemies make a group. That they are so is said by the speaker. */
object YeshamCaVirodhahShashvatikahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "2.4.9", text = "येषां च विरोधः शाश्वतिकः",
    hindiExplanation = "जिनका विरोध नित्य है, उनका द्वन्द्व एकवत् होता है।",
    type = SutraType.NITYA, chapter = 2, pada = 4, optional = false, kramaValue = 240009,
    role = SutraRole.Vidhi, action = SutraAction.VIDHI, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.DVANDVA, samasaPriority = 12,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.samasaType == SamasaType.DVANDVA && SamasaSemanticRelation.PERPETUAL_ENMITY in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.Formed(context.padas.joinToString("") { it.upadesha }, "2.4.9: a द्वन्द्व of natural enemies is one group.", linga = dev.panini.core.Linga.NAPUMSAKA, vacana = dev.panini.core.Vacana.EKAVACANA)
}
