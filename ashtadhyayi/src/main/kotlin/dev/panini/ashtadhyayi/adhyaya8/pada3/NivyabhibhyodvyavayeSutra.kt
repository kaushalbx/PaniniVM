package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.3.119 निव्यभिभ्योऽड्व्यवाये वा छन्दसि: in the Veda, after नि, वि and अभि, the स् across अट् may stay: न्यषीदत् / न्यसीदत्, व्यषीदत् / व्यसीदत्,
 * अभ्यषीदत् / अभ्यसीदत्. The Kāśikā takes it of every root these sūtras name, not of सद् and स्वञ्ज् alone: व्यष्टौत् / व्यस्तौत्.
 */
object NivyabhibhyodvyavayeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.119",
    text = "निव्यभिभ्योऽड्व्यवाये वा छन्दसि",
    hindiExplanation = "वेद में नि, वि, अभि से परे अट् के व्यवधान में सकार को मूर्धन्य विकल्प से नहीं होता।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830119,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.3.63", "8.3.67", "8.3.69", "8.3.71"),
), DerivationSutra {
    private val prefixes = setOf("नि", "वि", "अभि")
    private val across = listOf<DerivationSutra>(PrakSitadAdvyavayeSutra, StambhehSutra, VeshcaSvanoBhojaneSutra, SivadinamVaSutra)

    private fun target(state: DerivationState): String? {
        if (!state.context.has(DerivationalEnvironment.CHANDAS)) return null
        val verb = state.terms.zipWithNext().firstOrNull { (prefix, verb) -> prefix.upadesha in prefixes &&
            verb.varnas.take(2) == listOf(Svara.A, Vyanjana.SA) && sutra !in verb.establishedBySutras }?.second ?: return null
        return verb.id.takeIf { across.any { it.matches(state) } }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override val hasAlternatives = true

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val id = requireNotNull(target(state))
        return listOf(
            DerivationChange(state.replaceTermVarna(id, 1, listOf(Vyanjana.SSA), sutra), "8.3.119: across अट् the स् becomes ष् (one option)."),
            DerivationChange(state.retainTermVarna(id, 1, Vyanjana.SA, sutra), "8.3.119: in the Veda the स् stays across अट् (the other option)."))
    }
}
