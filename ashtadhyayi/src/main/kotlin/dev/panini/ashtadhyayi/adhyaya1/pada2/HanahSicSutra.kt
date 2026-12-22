package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 1.2.14 हनः सिच्: after हन् सिच् is kit, so 6.4.37 drops the न्: आहत, आहसाताम्, आहसत (Kāśikā), and in the passive अहसाताम्. In the
 * parasmaipada वध always replaces हन् (2.4.43), so only the ātmanepada shows it.
 */
object HanahSicSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.2.14",
    text = "हनः सिच्",
    hindiExplanation = "हन् धातु से परे सिच् कित् होता है, इसलिए न् का लोप होता है: आहत।",
    type = SutraType.ATIDESHA,
    chapter = 1,
    pada = 2,
    optional = false,
    kramaValue = 120014,
    role = SutraRole.Vidhi,
    action = SutraAction.ATIDESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun sic(context: DerivationState): DerivationTerm? = jhaladiAtmanepadaSic(context)?.let { (root, sic) ->
        sic.takeIf { it.upadesha == "सिँच्" && sutra !in it.establishedBySutras && root.sourceDhatuId == "02.0002" && root.upadesha != "वध" &&
            !dev.panini.ashtadhyayi.adhyaya6.pada4.CinvadSutra.withholdsAdesha(context) }
    }

    override fun matches(context: DerivationState) = sic(context) != null

    override fun apply(context: DerivationState) = markKit(context, requireNotNull(sic(context)), sutra, "1.2.14 makes सिच् kit after हन्.")
}
