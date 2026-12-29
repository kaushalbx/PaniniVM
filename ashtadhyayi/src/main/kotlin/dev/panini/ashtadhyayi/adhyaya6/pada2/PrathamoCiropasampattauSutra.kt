package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.56 प्रथमोऽचिरोपसम्पत्तौ: प्र॒थ॒मवै॑याकरणः, one new to grammar, or प्र॒थ॒म॒वै॒या॒क॒र॒णः (Kāśikā).
 */
object PrathamoCiropasampattauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.56",
    text = "प्रथमोऽचिरोपसम्पत्तौ",
    hindiExplanation = "अभी-अभी आरम्भ करने के अर्थ में प्रथम विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620056,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "प्रथम" && SamasaSense.ACIROPASAMPATTI in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.56: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.56 is optional.", applied = false))
}
