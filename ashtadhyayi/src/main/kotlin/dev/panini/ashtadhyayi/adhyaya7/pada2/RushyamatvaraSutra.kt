package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.2.28 रुष्यमत्वरसङ्घुषास्वनाम्: the niṣṭhā takes इट् only optionally after these: रुष्ट/रुषित, अभ्यान्त/अभ्यमित,
 * तूर्ण/त्वरित; and घुष् after सम् and स्वन् after आङ्: संघुष्ट/संघुषित, आस्वान्त/आस्वनित. Being later, it decides for these two
 * whatever 7.2.23 and 7.2.18 say of the bare root (Kāśikā).
 */
object RushyamatvaraSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.28", text = "रुष्यमत्वरसङ्घुषास्वनाम्",
    hindiExplanation = "रुष्, अम्, त्वर् आदि से परे निष्ठा को विकल्प से इट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = false, kramaValue = 720028,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA,
    stage = dev.panini.sutra.SutraStage.IT_PROCESSING,
), DerivationSutra {
    override val hasAlternatives = true

    override fun matches(context: DerivationState): Boolean = targetIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val index = requireNotNull(targetIndex(state))
        val itAgama = DerivationTerm("it-agama", "इट्", TermKind.AGAMA, upadesha = "इट्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = state.terms[index].id,
            mergeIntoAugmentTarget = false)
        return listOf(
            DerivationChange(state.copy(terms = state.terms.take(index) + itAgama + state.terms.drop(index),
                stage = maxOf(state.stage, DerivationStage.IT_PROCESSED)), "7.2.28 inserts the optional इट् after a रुषादि root."),
            DerivationChange(state.copy(terms = state.terms.mapIndexed { i, t ->
                if (i == index - 1) t.copy(itStatus = dev.panini.shiksha.ItStatus.ANIT) else t }),
                "7.2.28: the affix stays aniṭ; the रुषादि root is aniṭ here."),
        )
    }

    private fun targetIndex(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" }) return null
        if (context.terms.any { it.kind == TermKind.DHATU && it.itStatus == dev.panini.shiksha.ItStatus.ANIT }) return null
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (rootIndex < 0 || rootIndex != context.terms.lastIndex - 1) return null
        if (!rushyadiNistha(context, context.terms[rootIndex], context.terms.last())) return null
        return rootIndex + 1
    }
}

/** The niṣṭhā after रुष्, अम्, त्वर्, सम्-घुष् or आङ्-स्वन्; 7.2.35 leaves it to 7.2.28. */
internal fun rushyadiNistha(context: DerivationState, dhatu: DerivationTerm, ending: DerivationTerm): Boolean {
    if (!ending.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU)) return false
    val before = context.terms.takeWhile { it.id != dhatu.id }.lastOrNull { term -> context.samjnas.any { it.targetId == term.id && it.samjna == dev.panini.shiksha.Samjna.UPASARGA } }?.upadesha
    return when (dhatu.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha }) {
        "रुषँ", "अमँ", "ञित्वराँ" -> true
        "घुषिँर्" -> before == "सम्"
        "स्वनँ" -> before == "आङ्" || before == "आ"
        else -> false
    }
}
