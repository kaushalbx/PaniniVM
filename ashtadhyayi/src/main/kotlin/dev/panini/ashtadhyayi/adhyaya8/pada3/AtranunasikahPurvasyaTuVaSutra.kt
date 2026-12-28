package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.nasalParasavarna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object AtranunasikahPurvasyaTuVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.2",
    text = "अत्रानुनासिकः पूर्वस्य तु वा",
    hindiExplanation = "इस रुप्रकरण में रु के स्थानिन् से पूर्व वर्ण का विकल्प से अनुनासिक होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = true,
    kramaValue = 830002,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private data class Target(val term: DerivationTerm, val varna: Varna, val nasalized: Boolean)
    private fun target(context: DerivationState): Target? {
        val term = chaviRutvaTarget(context) ?: otherRutvaTarget(context) ?: return null
        val previous = term.phonologicalText.effectiveVarnas.getOrNull(term.varnas.lastIndex - 1) ?: return null
        if (previous.isAnunasika() || atoAtiTarget(context)?.id == term.id) return null // 8.3.3 is without option.
        if (previous.varna is Svara) return Target(term, previous.varna, true)
        val replacement = previous.varna.nasalParasavarna() ?: return null
        return Target(term, replacement.varna, replacement.nasalized)
    }
    override fun matches(context: DerivationState): Boolean = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (term, varna, nasalized) = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(term.id, term.varnas.lastIndex - 1,
            listOf(varna), sutra, nasalizedReplacement = nasalized),
            "8.3.2 optionally nasalizes the occurrence preceding the source of 8.3.7 ru.")
    }
}
