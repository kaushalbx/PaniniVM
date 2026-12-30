package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.95 कृत्याः (प्राङ् ण्वुलः): the affixes taught from here to 3.1.132 are कृत्य: तव्यत्, अनीयर्, यत्, ण्यत्, क्यप्. 2.1.33, 2.3.71 and 3.4.70 speak of them. */
object KrtyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.95", text = "कृत्याः",
    hindiExplanation = "ण्वुल् से पहले तक कहे गये प्रत्यय कृत्य कहलाते हैं।",
    type = SutraType.SAMJNA, chapter = 3, pada = 1, optional = false, kramaValue = 310095,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    val affixes = setOf("तव्यत्", "तव्य", "अनीयर्", "यत्", "ण्यत्", "क्यप्")

    private fun affix(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (root, affix) ->
        root.kind == TermKind.DHATU && affix.kind == TermKind.PRATYAYA && affix.upadesha in affixes }?.second
        ?.takeIf { SamjnaAssignment(it.id, Samjna.KRTYA) !in context.samjnas }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.copy(samjnas = context.samjnas + SamjnaAssignment(affix.id, Samjna.KRTYA)), "3.1.95 calls ${affix.upadesha} कृत्य.")
    }
}
