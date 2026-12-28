package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.18 अनुदात्तं सर्वमपादादौ: to the end of the pāda, the whole word is anudātta, and only when it does not begin a quarter of a verse. */
object AnudattamSarvamApadadauSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.18",
    text = "अनुदात्तं सर्वमपादादौ",
    hindiExplanation = "यहाँ से पाद की समाप्ति तक सब अनुदात्त और पाद के आदि में न होने का अधिकार है।",
    type = SutraType.ADHIKARA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810018,
    role = SutraRole.Adhikara(endKrama = 810074),
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.context.vakyaStep != null && "8.1.18" !in context.activeAdhikaras

    override fun apply(context: DerivationState) = DerivationChange(context.activateAdhikara("8.1.18"), "8.1.18: the adhikāra is in force.")
}
