package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.57 मुचोऽकर्मकस्य गुणो वा: before a स्-initial सन् मुच् without an object takes guṇa optionally, although सन् is kit by 1.2.10, and by 7.4.58 there is then
 * no abhyāsa: मोक्षते or मुमुक्षते वत्सः स्वयमेव; but मुमुक्षति वत्सं देवदत्तः (Kāśikā). The speaker states that there is no object.
 */
object MucokarmakasyaGunoVaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.57",
    text = "मुचोऽकर्मकस्य गुणो वा",
    hindiExplanation = "सकारादि सन् परे रहते अकर्मक मुच् को विकल्प से गुण होता है: मोक्षते, मुमुक्षते।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 4,
    optional = true,
    kramaValue = 740057,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val hasAlternatives = true

    private const val MUC = "06.0166"

    private fun root(context: DerivationState): DerivationTerm? {
        if (DerivationalEnvironment.AKARMAKA !in context.effectiveContext.environments || sutra in context.appliedSutras) return null
        val index = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA && !it.itProcessingPending }
        if (index < 1 || context.terms[index].varnas.firstOrNull() != Vyanjana.SA || context.terms.any { it.id == "abhyasa" }) return null
        return context.terms[index - 1].takeIf { it.kind == TermKind.DHATU && it.sourceDhatuId == MUC }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.O), sutra).copy(stage = maxOf(context.stage, DerivationStage.ANGAKARYA)),
            "7.4.57 gives मुच् guṇa before सन्.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.4.57 is optional.", applied = false))
}
