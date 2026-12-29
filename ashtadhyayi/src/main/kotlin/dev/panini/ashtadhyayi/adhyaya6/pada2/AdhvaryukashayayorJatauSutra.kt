package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.10 अध्वर्युकषाययोर्जातौ: क॒ठाध्व॑र्युः, प्राच्या॑ध्वर्युः (Kāśikā).
 */
object AdhvaryukashayayorJatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.10",
    text = "अध्वर्युकषाययोर्जातौ",
    hindiExplanation = "जातिवाची समास में अध्वर्यु और कषाय से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620010,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second in setOf("अध्वर्यु", "कषाय") && SamasaSense.JATI in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.10: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
