package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.3.93: ब्रुव ईट्. ब्रू adds ईट् to a हलादि pit सार्वधातुक: ब्रवीति. */
object BruvaItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.93",
    text = "ब्रुव ईट्",
    hindiExplanation = "ब्रू से परे हलादि पित् सार्वधातुक को ईट् होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730093,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState): DerivationTerm? {
        val root = context.verbalRoot() ?: return null
        if (root.varnas.take(2) != listOf(Vyanjana.BA, Vyanjana.RA)) return null
        if (root.varnas.getOrNull(2) !in setOf(Svara.UU, Svara.O)) return null
        val next = context.terms.getOrNull(context.terms.indexOf(root) + 1) ?: return null
        // पित्: the हि that replaces सिप् is apit (3.4.87), so ब्रूहि takes no ईट्.
        return next.takeIf { term -> listOf("तिप्", "सिप्", "मिप्").any(term::matchesUpadesha) &&
            term.hasEffectiveMarker(ItMarker.P) && term.varnas.firstOrNull() is Vyanjana }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.II, affix.varnas.first()), sutra),
            "7.3.93 adds ईट् to the हलादि pit ending after ब्रू.")
    }
}
