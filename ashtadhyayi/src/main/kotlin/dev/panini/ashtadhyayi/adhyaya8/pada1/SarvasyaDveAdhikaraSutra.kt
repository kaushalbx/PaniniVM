package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.1 सर्वस्य द्वे: from here to 8.1.15 a whole word is said twice. */
object SarvasyaDveAdhikaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.1",
    text = "सर्वस्य द्वे",
    hindiExplanation = "यहाँ से ८.१.१५ तक पूरे शब्द के स्थान पर दो होने का अधिकार है।",
    type = SutraType.ADHIKARA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810001,
    role = SutraRole.Adhikara(endKrama = 810015),
    action = SutraAction.ADHIKARA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.context.dvirvacana != null && "8.1.1" !in context.activeAdhikaras

    override fun apply(context: DerivationState) = DerivationChange(context.activateAdhikara("8.1.1"), "8.1.1: the adhikāra is in force.")
}
