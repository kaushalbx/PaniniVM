package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.41 गौः सादसादिसारथिषु: गोसा॑दः, गोसा॑दिः, गोसा॑रथिः (Kāśikā).
 */
object GauhSadasadisarathishuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.41",
    text = "गौः सादसादिसारथिषु",
    hindiExplanation = "साद, सादि और सारथि से पहले गो अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620041,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first == "गो" && s.second in setOf("साद", "सादि", "सारथि")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.41: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
