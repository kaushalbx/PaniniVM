package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada2.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.33: आकम् for आम् with the सुट् it would take (7.1.52), so that सुट् never comes: युष्माकम्, अस्माकम्.
 */
object SamaAkamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.33",
    text = "साम आकम्",
    hindiExplanation = "युष्मद् और अस्मद् के बाद षष्ठी बहुवचन को आकम् आदेश होता है: युष्माकम्, अस्माकम्।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710033,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.1.52", "7.1.54"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsPronounSup(SupAffix.AM_6)

    override fun apply(context: DerivationState) = DerivationChange(context.replacePronounSup("आकम्", sutra), "7.1.33 puts आकम् for the whole ending after युष्मद् or अस्मद्.")
}
