package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya7.pada1.stemBeforeSup
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.118: औ for ङि after a stem in इ that is neither नदी nor घि: सख्यौ, पत्यौ.
 */
object AutSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.118",
    text = "औत्",
    hindiExplanation = "नदी और घि संज्ञा से रहित इकारान्त के बाद ङि को औ आदेश होता है: सख्यौ, पत्यौ।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730118,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (stem, sup) = context.stemBeforeSup() ?: return false
        return stem.varnas.last() == Svara.I && sup.sourceSupAffix == SupAffix.NGI && sup.varnas == listOf(Svara.I) && sutra !in sup.establishedBySutras &&
            context.samjnas.none { it.targetId == stem.id && it.samjna in setOf(Samjna.GHI, Samjna.NADI) } && stem.upadesha in setOf("सखि", "पति")
    }

    override fun apply(context: DerivationState): DerivationChange {
        val replaced = context.replaceWholeAffix(context.terms.last().id, listOf(Svara.AU), sutra, WholeAffixDesignationPolicy.Consume)
        val sup = replaced.terms.last()
        return DerivationChange(replaced.replaceTerm(sup.id, sup.copy(establishedBySutras = sup.establishedBySutras + sutra)).copy(stage = DerivationStage.ANGAKARYA),
            "7.3.118 puts औ for ङि after a stem in इ that is neither नदी nor घि.")
    }
}
