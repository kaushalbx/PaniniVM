package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.63 राजा च प्रशंसायाम्: राज॑नापितः, रा॒ज॒ना॒पि॒तः (Kāśikā). The sense is the speaker's to state.
 */
object RajaCaPrashamsayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.63",
    text = "राजा च प्रशंसायाम्",
    hindiExplanation = "प्रशंसा में, कारीगर के नाम से पहले राजन् विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620063,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "राजन्" && (SamasaSense.SHILPI in s.senses) && (SamasaSense.PRASHAMSA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.63: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.63 is optional.", applied = false))
}
