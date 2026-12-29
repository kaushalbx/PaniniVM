package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.33 परिप्रत्युपापा वर्ज्यमानाहोरात्रावयवेषु: परि॑त्रिगर्तं वृष्टो देवः, प्रति॑पूर्वाह्णम्, अप॑त्रिगर्तम् (Kāśikā).
 */
object PariPratyupapaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.33",
    text = "परिप्रत्युपापा वर्ज्यमानाहोरात्रावयवेषु",
    hindiExplanation = "जिसे छोड़ा जाय उसके, और दिन या रात के भाग के नाम से पहले परि, प्रति, उप और अप अपना स्वर रखते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620033,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.avyayibhava && s.first in setOf("परि", "प्रति", "उप", "अप") && (SamasaSense.VARJYAMANA in s.senses || SamasaSense.AHORATRAVAYAVA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.33: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
