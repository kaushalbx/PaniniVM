package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 1.2.17 स्थाघ्वोरिच्च: the आ of स्था and the घु roots becomes इ before an ātmanepada सिच्, which is kit: अस्थिषाताम्, अदिषाताम्. */
object SthaghvorIccaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.17",
    text = "स्थाघ्वोरिच्च",
    hindiExplanation = "स्था और घु धातुओं के आ को इ होता है और आत्मनेपद में सिच् कित् होता है।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120017,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (dhatu, sic) = jhaladiAtmanepadaSic(context) ?: return false
        return sic.upadesha == "सिँच्" && dhatu.varnas.lastOrNull() == Svara.AA && (dhatu.sourceDhatuId == "01.1077" ||
            SamjnaAssignment(dhatu.id, Samjna.GHU) in context.samjnas)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val (dhatu, sic) = requireNotNull(jhaladiAtmanepadaSic(context))
        val marked = context.replaceTerm(sic.id, sic.copy(establishedBySutras = sic.establishedBySutras + sutra))
        return DerivationChange(marked.replaceTermVarna(dhatu.id, dhatu.varnas.lastIndex, listOf(Svara.I), sutra),
            "1.2.17 makes the आ of ${dhatu.surface} इ and the ātmanepada सिच् kit.")
    }
}
