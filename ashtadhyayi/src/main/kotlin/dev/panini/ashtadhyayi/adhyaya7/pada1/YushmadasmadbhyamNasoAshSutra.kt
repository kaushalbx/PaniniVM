package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada2.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.27: अश् for ङस्; its श् makes it replace the whole ending (1.1.55): तव, मम.
 */
object YushmadasmadbhyamNasoAshSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.27",
    text = "युष्मदस्मद्भ्यां ङसोऽश्",
    hindiExplanation = "युष्मद् और अस्मद् के बाद ङस् को अश् आदेश होता है: तव, मम।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710027,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.1.12"),
), DerivationSutra {
    override fun matches(context: DerivationState) = context.awaitsPronounSup(SupAffix.NGAS)

    override fun apply(context: DerivationState) = DerivationChange(context.replacePronounSup("अ", sutra), "7.1.27 puts अ for the whole ending after युष्मद् or अस्मद्.")
}
