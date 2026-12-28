package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.8 नेड् वशि कृति: a kṛt affix that begins with a sound of वश् takes no इट्: ईश्वर, दीप्र, भस्मन्, याच्ञा.
 */
object NedVashiKrtiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.8",
    text = "नेड् वशि कृति",
    hindiExplanation = "वश्-आदि कृत् प्रत्यय को इट् आगम नहीं होता: ईश्वर, दीप्र, याच्ञा।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720008,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val vash = "वरलञमङणनझभघढधजबगडद".map(Char::toString).flatMap { it.toVarnas() }.filterIsInstance<Vyanjana>().toSet()

    fun forbids(ending: DerivationTerm): Boolean =
        ending.id == "krt" && ending.varnas.firstOrNull() in vash || ending.matchesAnyAffix(KrtAffix.NANG, KrtAffix.NAN)

    /** It acts through 7.2.35, which asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.8 forbids the इट्.")
}
