package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada2.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.29: न् for the first sound of शस् (1.1.54), in every gender; 8.2.23 drops the स्: युष्मान्, अस्मान्.
 */
object ShasoNaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.29",
    text = "शसो न",
    hindiExplanation = "युष्मद् और अस्मद् के बाद शस् के आदि को न् आदेश होता है: युष्मान्, अस्मान्।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710029,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.101", "6.1.102", "6.1.103"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsPronounSup(SupAffix.SAS)

    override fun apply(context: DerivationState) = DerivationChange(context.replacePronounSup("न्स्", sutra), "7.1.29 puts न्स् for the whole ending after युष्मद् or अस्मद्.")
}
