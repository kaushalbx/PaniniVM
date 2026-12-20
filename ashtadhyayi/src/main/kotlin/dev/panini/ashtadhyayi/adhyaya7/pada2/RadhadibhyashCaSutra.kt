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
 * 7.2.45 रधादिभ्यश्च: after the eight roots रध् … ष्णिह् (दिवादि 4.83–4.90 in the Kāśikā's count) a valādi
 * ārdhadhātuka takes इट् optionally (Kāśikā: रद्धा/रधिता, नंष्टा/नशिता, द्रोग्धा/द्रोढा/द्रोहिता). The इट् branch comes
 * first; the other marks the root aniṭ. Modelled before तास् and स्य and the kṛt क्त्वा, तुमुन्, तृच्, तव्यत्: the niṣṭhā takes no
 * इट् by 7.2.15 (नष्टः), and the Kāśikā reports a dispute for लिट्, left alone here.
 */
object RadhadibhyashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.45", text = "रधादिभ्यश्च",
    hindiExplanation = "रध् आदि आठ धातुओं से परे वलादि आर्धधातुक को विकल्प से इट् होता है।",
    type = SutraType.VIBHASHA, chapter = 7, pada = 2, optional = false, kramaValue = 720045,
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
                stage = maxOf(state.stage, DerivationStage.IT_PROCESSED)), "7.2.45 inserts the optional इट् after a रधादि root."),
            DerivationChange(state.copy(terms = state.terms.mapIndexed { i, t ->
                if (i == index - 1) t.copy(itStatus = dev.panini.shiksha.ItStatus.ANIT) else t }),
                "7.2.45: the affix stays aniṭ; the रधादि root is aniṭ here."),
        )
    }

    private fun targetIndex(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" }) return null
        if (context.terms.any { it.kind == TermKind.DHATU && it.itStatus == dev.panini.shiksha.ItStatus.ANIT }) return null
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        SvaratisutisuyatiSutra.valadiIndex(context)?.let { if (radhadiRoot(context.terms[it - 1])) return it }
        if (rootIndex < 0 || rootIndex != context.terms.lastIndex - 1) return null
        if (!radhadiOptionalItAffix(context.terms[rootIndex], context.terms.last())) return null
        return rootIndex + 1
    }
}

private val radhadiUpadeshas = setOf("रधँ", "णशँ", "तृपँ", "दृपँ", "द्रुहँ", "मुहँ", "ष्णुहँ", "ष्णिहँ")

internal fun radhadiRoot(dhatu: DerivationTerm): Boolean {
    val id = dhatu.sourceDhatuId ?: return false
    val entry = dev.panini.dhatupatha.DhatuPatha.find(id) ?: return false
    return id.startsWith("04.") && entry.upadesha in radhadiUpadeshas
}

/** The affixes 7.2.45 is modelled for, after a रधादि root; 7.2.35 leaves them to it. */
internal fun radhadiOptionalItAffix(dhatu: DerivationTerm, ending: DerivationTerm): Boolean =
    radhadiRoot(dhatu) && ending.matchesAnyAffix(KrtAffix.KTVA, KrtAffix.TUMUN, KrtAffix.TRC, KrtAffix.TAVYAT)
