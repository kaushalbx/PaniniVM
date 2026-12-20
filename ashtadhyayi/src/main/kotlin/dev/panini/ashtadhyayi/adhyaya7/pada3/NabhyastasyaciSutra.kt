package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.87 नाभ्यस्तस्याचि पिति सार्वधातुके: the light upadhā of a doubled root takes no guṇa before a vowel-initial pit
 * sārvadhātuka: नेनिजानि, वरीवृतीति; but नेनेक्ति. 7.3.86 reads [forbids].
 */
object NabhyastasyaciSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.87",
    text = "नाभ्यस्तस्याचि पिति सार्वधातुके",
    hindiExplanation = "अभ्यस्त अङ्ग की लघु उपधा को अजादि पित् सार्वधातुक परे गुण नहीं होता, जैसे वरीवृतीति।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730087,
    role = SutraRole.Nishedha,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    fun forbids(context: DerivationState): Boolean {
        if (context.terms.none { it.id == "abhyasa" }) return false
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val next = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return false
        // 3.4.92 आडुत्तमस्य पिच्च: the लोट् first person begins with आ (or is ऐ) and is pit: नेनिजाव, नेनिजै.
        if (index >= 0 && context.effectiveContext.rupa.lakara == Lakara.LOT && context.effectiveContext.rupa.purusha == dev.panini.core.Purusha.UTTAMA &&
            context.terms.last().sourceTingAffix != null) return true
        return index >= 0 && next.sourceTingAffix != null && next.varnas.first() is Svara && next.hasEffectiveMarker(ItMarker.P) &&
            context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG)
    }
    /** It acts only by keeping 7.3.86 away. */
    override fun matches(context: DerivationState) = false
    override fun apply(context: DerivationState) = DerivationChange(context, "7.3.87 keeps 7.3.86 away.")
}
