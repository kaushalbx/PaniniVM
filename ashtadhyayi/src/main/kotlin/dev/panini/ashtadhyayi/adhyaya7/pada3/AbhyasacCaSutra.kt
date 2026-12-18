package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 7.3.55 अभ्यासाच्च: हन्'s ह becomes घ after an abhyāsa too: जघ्नतुः, जघन्थ, जिघांसति. */
object AbhyasacCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.55",
    text = "अभ्यासाच्च",
    hindiExplanation = "अभ्यास से परे हन् धातु के हकार को कवर्ग (घ) होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730055,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val dhatu = context.hanti() ?: return false
        val index = context.terms.indexOf(dhatu)
        return dhatu.varnas.firstOrNull() == Vyanjana.HA && context.terms.take(index).any { it.id == "abhyasa" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(context.hanti())
        return DerivationChange(context.replaceTermVarna(dhatu.id, 0, listOf(Vyanjana.GHA), sutra),
            "7.3.55 substitutes घ् for the ह् of हन् after the abhyāsa.")
    }
}
