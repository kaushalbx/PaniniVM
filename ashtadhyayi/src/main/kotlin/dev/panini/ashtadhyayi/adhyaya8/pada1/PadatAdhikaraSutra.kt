package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.17 पदात्: from here to 8.1.68 the rule is for what follows a word. */
object PadatAdhikaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.17",
    text = "पदात्",
    hindiExplanation = "यहाँ से ८.१.६८ तक पद से परे का अधिकार है।",
    type = SutraType.ADHIKARA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810017,
    role = SutraRole.Adhikara(endKrama = 810068),
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.context.vakyaStep != null && "8.1.17" !in context.activeAdhikaras

    override fun apply(context: DerivationState) = DerivationChange(context.activateAdhikara("8.1.17"), "8.1.17: the adhikāra is in force.")
}
