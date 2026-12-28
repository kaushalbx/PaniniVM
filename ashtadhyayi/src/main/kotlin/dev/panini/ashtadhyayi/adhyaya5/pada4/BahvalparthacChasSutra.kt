package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 5.4.42 बह्वल्पार्थाच्छस्कारकादन्यतरस्याम्: शस् after a word for many or few that names a kāraka: बहुशो ददाति, अल्पशः, भूरिशः, स्तोकशः. Asked for by name ([Samjna.SHAS]), as
 * 5.4.43 is.
 */
object BahvalparthacChasSutra : Sutra<DerivationState, DerivationChange>(
    number = "5.4.42",
    text = "बह्वल्पार्थाच्छस्कारकादन्यतरस्याम्",
    hindiExplanation = "बहु और अल्प अर्थ वाले कारकवाची शब्दों से विकल्प से शस् होता है: बहुशः, अल्पशः।",
    type = SutraType.ANYATARASYAM,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540042,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val stems = setOf("बहु", "अल्प", "भूरि", "स्तोक")

    override fun matches(context: DerivationState) = context.samjnas.any { it.samjna == Samjna.SHAS } && context.terms.singleOrNull()?.upadesha in stems

    override fun apply(context: DerivationState) = DerivationChange(context.addTerm(DerivationTerm("taddhita_shas", "शस्", TermKind.PRATYAYA, upadesha = "शस्", createdBySutra = sutra)),
        "5.4.42 adds शस् after a word for many or few.")
}
