package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 6.3.124 दस्ति (with 6.3.123 इकः): the इक् ending an upasarga is lengthened before the त-initial दा that
 * 7.4.47 leaves (द्त्): नि + दा + क्त → नीत्त, सु + दा + क्त → सूत्त.
 */
object DastiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.124",
    text = "दस्ति",
    hindiExplanation = "तकारादि दा-आदेश (द्त्) परे उपसर्ग के अन्त्य इक् को दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630124,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
    dependencies = setOf("7.4.47"),
), DerivationSutra {
    private val daGhu = setOf("डुदाञ्", "दाण्", "देङ्")
    private val long = mapOf(Svara.I to Svara.II, Svara.U to Svara.UU)

    private fun upasarga(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst {
            it.kind == TermKind.DHATU && it.varnas == listOf(Vyanjana.DA, Vyanjana.TA) &&
                (it.sourceDhatuId?.let { id -> dev.panini.dhatupatha.DhatuPatha.find(id)?.upadesha } ?: it.upadesha) in daGhu
        }
        if (index < 1) return null
        val prior = context.terms[index - 1]
        if (SamjnaAssignment(prior.id, Samjna.UPASARGA) !in context.samjnas) return null
        return prior.takeIf { it.varnas.lastOrNull() in long }
    }

    override fun matches(context: DerivationState) = upasarga(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(upasarga(context))
        return DerivationChange(
            context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(long.getValue(term.varnas.last() as Svara)), sutra),
            "6.3.124 lengthens the upasarga's final इक् before the त-initial दा.",
        )
    }
}
