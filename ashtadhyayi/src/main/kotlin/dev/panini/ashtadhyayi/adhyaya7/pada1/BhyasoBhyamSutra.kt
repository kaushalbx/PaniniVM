package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada2.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.30: read as अभ्यम्, since 7.2.90 drops the टि of the pronoun (Kāśikā): युष्मभ्यम्, अस्मभ्यम्.
 */
object BhyasoBhyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.30",
    text = "भ्यसो भ्यम्",
    hindiExplanation = "युष्मद् और अस्मद् के बाद चतुर्थी के भ्यस् को अभ्यम् आदेश होता है: युष्मभ्यम्, अस्मभ्यम्।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710030,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsPronounSup(SupAffix.BHYAS_4)

    override fun apply(context: DerivationState) = DerivationChange(context.replacePronounSup("अभ्यम्", sutra), "7.1.30 puts अभ्यम् for the whole ending after युष्मद् or अस्मद्.")
}
