package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.isAshirling
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.4.104 किदाशिषि: in āśīrliṅ the यासुट् of 3.4.103 is kit (not ṅit), so 1.1.5 still bars guṇa, and the kit-
 * conditioned rules apply: भूयात्, चीयात् (7.4.25), क्रियात् (7.4.28), इज्यात् (6.1.15), देयात् (6.4.67).
 */
object KidAshishiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.104",
    text = "किदाशिषि",
    hindiExplanation = "आशीर्लिङ् में यासुट् कित् होता है।",
    type = SutraType.ATIDESHA,
    chapter = 3,
    pada = 4,
    optional = false,
    kramaValue = 340104,
    role = SutraRole.Atidesha,
    action = SutraAction.SAMJNA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun yasut(context: DerivationState): DerivationTerm? =
        if (!context.effectiveContext.isAshirling) null
        else context.terms.firstOrNull { it.id == "yasut" && ItMarker.KIT !in it.itMarkers }

    override fun matches(context: DerivationState) = yasut(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(yasut(context))
        return DerivationChange(
            context.replaceTerm(term.id, term.copy(itMarkers = term.itMarkers - ItMarker.NGIT + ItMarker.KIT,
                establishedBySutras = term.establishedBySutras + sutra)),
            "3.4.104 makes यासुट् kit in āśīrliṅ.",
        )
    }
}
