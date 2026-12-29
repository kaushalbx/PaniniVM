package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada2.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.32: अत् for ङसिँ too: त्वत्, मत्.
 */
object EkavacanasyaCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.32",
    text = "एकवचनस्य च",
    hindiExplanation = "युष्मद् और अस्मद् के बाद पञ्चमी एकवचन को अत् आदेश होता है: त्वत्, मत्।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710032,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.1.12", "7.1.15"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsPronounSup(SupAffix.NGASI)

    override fun apply(context: DerivationState) = DerivationChange(context.replacePronounSup("अत्", sutra), "7.1.32 puts अत् for the whole ending after युष्मद् or अस्मद्.")
}
