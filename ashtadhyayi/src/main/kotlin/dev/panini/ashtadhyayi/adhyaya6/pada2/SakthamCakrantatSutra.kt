package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.198 सक्थं चाक्रान्तात्: गौ॒र॒स॒क्थः, गौ॒रस॑क्थः (Kāśikā).
 */
object SakthamCakrantatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.198",
    text = "सक्थं चाक्रान्तात्",
    hindiExplanation = "क्र में अन्त न होने वाले पद से परे सक्थ विकल्प से अन्तोदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620198,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "सक्थ" && !s.first.endsWith("क्र")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.198: the compound is accented at its end (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.198 is optional.", applied = false))
}
