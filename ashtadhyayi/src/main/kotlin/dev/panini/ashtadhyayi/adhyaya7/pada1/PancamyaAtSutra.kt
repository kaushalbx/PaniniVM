package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada2.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.31: अत् for the भ्यस् of the fifth case: युष्मत्, अस्मत्.
 */
object PancamyaAtSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.31",
    text = "पञ्चम्या अत्",
    hindiExplanation = "युष्मद् और अस्मद् के बाद पञ्चमी के भ्यस् को अत् आदेश होता है: युष्मत्, अस्मत्।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710031,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsPronounSup(SupAffix.BHYAS_5)

    override fun apply(context: DerivationState) = DerivationChange(context.replacePronounSup("अत्", sutra), "7.1.31 puts अत् for the whole ending after युष्मद् or अस्मद्.")
}
