package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 1.2.12 उश्च: after an ऋ-final root a झलादि ātmanepada सिच् is kit too: अकृत, अकृषाताम्, not अकर्षत. */
object UshcaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.12",
    text = "उश्च",
    hindiExplanation = "ऋवर्णान्त धातु से परे झलादि लिङ् और सिच् आत्मनेपद में कित् होते हैं।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120012,
    role = SutraRole.Atidesha,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val (dhatu, sic) = jhaladiAtmanepadaSic(context) ?: return false
        return sutra !in sic.establishedBySutras && dhatu.varnas.lastOrNull() in setOf(Svara.R, Svara.RR)
    }

    override fun apply(context: DerivationState): DerivationChange =
        markKit(context, requireNotNull(jhaladiAtmanepadaSic(context)).second, sutra,
            "1.2.12 makes the झलादि ātmanepada सिच् kit after an ऋ-final root.")
}
