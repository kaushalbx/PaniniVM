package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya6.pada4.isDhatuStem
import dev.panini.core.ItMarker
import dev.panini.core.SupAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.116: ṅerāmnadyāpo-nībhyaḥ.
 * The locative singular case affix ṅi is replaced by ām after nadī-designated terms,
 * terms ending in āp, or the term nī.
 */
object NeramNadyaPoNibhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.116",
    text = "ङेराम्नद्याम्नीभ्यः",
    hindiExplanation = "नदी संज्ञक, आप्-प्रत्यान्त और नी शब्दों के बाद ङि के स्थान पर आम् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730116,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.EXTERNAL,
    dependencies = setOf("6.4.1")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // The rule covers nadī, āp, and nī.  A nadī stem need not be ā-final.
        val isNadi = context.samjnas.any { it.targetId == stem.id && it.samjna == dev.panini.shiksha.Samjna.NADI }
        val isAp = stem.varnas.lastOrNull() == Svara.AA && !stem.isDhatuStem()
        // नी: the root नी, alone or at the end of a stem (ग्रामण्याम्).
        val isNi = stem.varnas == listOf(Vyanjana.NA, Svara.II) || stem.isDhatuStem() && stem.sourceDhatuId == "01.1049"
        if (!isNadi && !isAp && !isNi) return false

        // 2. Affix must be 'ṅi' (Locative Singular)
        return affix.sourceSupAffix == SupAffix.NGI && affix.hasCurrentAffix(SupAffix.NGI) &&
            affix.itProcessingPhase == ItProcessingPhase.PROCESSED && sutra !in affix.establishedBySutras &&
            "7.3.117" !in affix.establishedBySutras
    }

    override fun apply(context: DerivationState): DerivationChange {
        val affix = context.terms.last()
        val replaced = context.replaceWholeAffix(affix.id, listOf(Svara.AA, Vyanjana.MA), sutra,
            dev.panini.derivation.WholeAffixDesignationPolicy.Consume)
        val current = replaced.terms.single { it.id == affix.id }
        return DerivationChange(
            state = replaced.replaceTerm(affix.id, current.copy(establishedBySutras = current.establishedBySutras + sutra))
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.116: Replaced Locative Singular 'ṅi' with 'ām'."
        )
    }
}
