package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.92: when two are meant: युवाम्, आवाभ्याम्, युवयोः.
 */
object YuvavauDvivacaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.92",
    text = "युवावौ द्विवचने",
    hindiExplanation = "द्विवचन में युष्मद् और अस्मद् के मपर्यन्त भाग को युव और आव आदेश होते हैं: युवाम्, आवयोः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720092,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsMaparyanta(sutra) { it.vacana == Vacana.DVIVACANA }

    override fun apply(context: DerivationState) = DerivationChange(context.replaceUpToM(sutra, "युव", "आव", joins = true),
        "7.2.92 puts युव or आव for the pronoun up to its म्.")
}
