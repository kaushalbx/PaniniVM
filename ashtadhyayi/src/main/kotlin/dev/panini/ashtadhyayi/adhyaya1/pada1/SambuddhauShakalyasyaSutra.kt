package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.core.Vacana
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

/**
 * 1.1.16 सम्बुद्धौ शाकल्यस्येतावनार्षे: in Śākalya's view the ओ of a sambuddhi (the vocative singular) is pragṛhya
 * before a non-Vedic इति, so the option stands beside ordinary sandhi. Kāśikā: वायो इति, वायविति; with 8.3.19, वाय इति.
 */
object SambuddhauShakalyasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.16",
    text = "सम्बुद्धौ शाकल्यस्येतावनार्षे",
    hindiExplanation = "शाकल्य के मत में अनार्ष इति परे होने पर सम्बुद्धि-निमित्तक ओकार प्रगृह्य होता है।",
    type = SutraType.VIBHASHA,
    chapter = 1,
    pada = 1,
    optional = true,
    kramaValue = 110016,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.VARNA,
), DerivationSutra {
    private fun targets(context: DerivationState) = context.terms.zipWithNext().filter { (left, right) ->
        val rupa = left.formedPadaRupa
        rupa != null && rupa.isVocative && rupa.vacana == Vacana.EKAVACANA &&
            left.varnas.lastOrNull() == Svara.O && right.surface == "इति" &&
            context.samjnas.none { it.targetId == left.id && it.samjna == Samjna.PRAGRHYA }
    }.map { it.first }
    override fun matches(context: DerivationState): Boolean = targets(context).isNotEmpty()
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.withSamjnas(targets(context).map { SamjnaAssignment(it.id, Samjna.PRAGRHYA) }.toSet()),
        "1.1.16 optionally designates the ओ of a sambuddhi before इति as pragṛhya (Śākalya).")
}
