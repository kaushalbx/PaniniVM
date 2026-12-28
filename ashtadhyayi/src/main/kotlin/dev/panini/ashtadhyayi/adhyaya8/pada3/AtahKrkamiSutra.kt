package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.ganapatha.GanaPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.46 अतः कृकमिकंसकुम्भपात्रकुशाकर्णीष्वनव्ययस्य — in a compound, the visarga after अ of a
 * non-avyaya pūrvapada becomes स् before (forms of) कृ, कम्, and कंस, कुम्भ, पात्र, कुशा, कर्णी:
 * अयस्कुम्भः, अयस्पात्रम्. A form of कृ/कम् is known only by the dhātu it was derived from
 * (`sourceDhatuId`); an avyaya (स्वरादि, 1.1.37) such as अधस् is excluded.
 */
object AtahKrkamiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.46",
    text = "अतः कृकमिकंसकुम्भपात्रकुशाकर्णीष्वनव्ययस्य",
    hindiExplanation = "समास में अकार से परे अनव्यय के विसर्ग को कृ, कम्, कंस, कुम्भ, पात्र, कुशा, कर्णी परे सकार होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830046,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SIBILANT_SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.34", "8.3.37"),
), DerivationSutra {
    private val nouns = setOf("कंस", "कुम्भ", "पात्र", "कुशा", "कर्णी")
    private val roots = setOf("डुकृञ्", "कमुँ")
    private fun isUttarapada(term: DerivationTerm) = term.upadesha in nouns ||
        term.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } in roots
    private fun target(state: DerivationState): DerivationTerm? {
        if (!state.isPurvapadaBoundary()) return null
        val left = state.ownSVisargaBeforeKupu() ?: return null
        if (left.varnas.getOrNull(left.varnas.lastIndex - 1) != Svara.A) return null
        if (GanaPatha.isEligibleMember(2, left.upadesha, left.lexicalUses)) return null
        val right = state.followingTerm(left) ?: return null
        return left.takeIf { isUttarapada(right) && !state.isBlockedAtBoundary(sutra, left.id, right.id) }
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val left = requireNotNull(target(context))
        return DerivationChange(context.replaceVisarga(left, Vyanjana.SA, sutra),
            "8.3.46 replaces the visarga of ${left.surface} with स् before कृ, कम्, कंस, कुम्भ, पात्र, कुशा or कर्णी.")
    }
}
