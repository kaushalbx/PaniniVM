package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.1.8 वाक्यादेरामन्त्रितस्यासूयासम्मतिकोपकुत्सनभर्त्सनेषु: a vocative at the head of a sentence, in envy, praise, anger, blame or threat: माणवक माणवक. The pluta is by 8.2.95 and 8.2.103 (Kāśikā). */
object VakyaderAmantritasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.1.8",
    text = "वाक्यादेरामन्त्रितस्यासूयासम्मतिकोपकुत्सनभर्त्सनेषु",
    hindiExplanation = "असूया, सम्मति, कोप, कुत्सन, भर्त्सन में वाक्य के आदि के आमन्त्रित को द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 1,
    optional = false,
    kramaValue = 810008,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = context.undoubled()?.let { it.kind == VakyaWordKind.AMANTRITA && it.sense in setOf(DvirvacanaSense.ASUYA, DvirvacanaSense.SAMMATI, DvirvacanaSense.KOPA, DvirvacanaSense.KUTSANA, DvirvacanaSense.BHARTSANA) } == true

    override fun apply(context: DerivationState) = DerivationChange(context.doubled(sutra), "8.1.8: ${context.terms.single().surface} is said twice.")
}
