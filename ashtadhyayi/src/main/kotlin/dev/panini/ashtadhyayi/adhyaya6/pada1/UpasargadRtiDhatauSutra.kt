package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya1.pada4.hasKriyayoga
import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.*

/**
 * "उपसर्गात् … धातौ" (6.1.91, carried into 6.1.94): the left term is an upasarga and the right
 * one is the dhātu it is joined to — either the DHATU term itself inside a derivation, or, at a
 * completed boundary in क्रियायोग, the verbal form that follows it. UPASARGA alone is not enough:
 * प्र + ऋषभ is no prefix–root boundary and keeps 6.1.87 (प्रर्षभ).
 */
internal fun isUpasargaBeforeItsDhatu(state: DerivationState, left: DerivationTerm, right: DerivationTerm): Boolean {
    if (SamjnaAssignment(left.id, Samjna.UPASARGA) !in state.samjnas) return false
    if (right.kind == TermKind.DHATU) return true
    return hasKriyayoga(state) && SamjnaAssignment(right.id, Samjna.UPASARGA) !in state.samjnas
}

/**
 * 6.1.91 उपसर्गादृति धातौ — an अवर्ण-final upasarga before an ऋ-initial dhātu takes vṛddhi
 * (आर्) as the single substitute, against 6.1.87's guṇa: प्र + ऋच्छति → प्रार्च्छति.
 */
object UpasargadRtiDhatauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.91", text = "उपसर्गादृति धातौ",
    hindiExplanation = "अवर्णान्त उपसर्ग से परे ऋकारादि धातु हो तो वृद्धि एकादेश होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610091,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.87"),
), DerivationSutra {
    private fun target(state: DerivationState): Int? = upasargaRtiSite(state, sutra, namadhatu = false)

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState) = upasargaRtiVrddhi(context, requireNotNull(target(context)), sutra)
}

private fun upasargaRtiSite(state: DerivationState, sutra: String, namadhatu: Boolean): Int? {
        if (state.stage == DerivationStage.FINAL) return null
        if ((DerivationalEnvironment.NAMADHATU in state.context.environments) != namadhatu) return null
        return (0 until state.terms.lastIndex).firstOrNull { index ->
            val left = state.terms[index]
            val right = state.terms[index + 1]
            left.varnas.lastOrNull() in setOf(Svara.A, Svara.AA) &&
                right.varnas.firstOrNull() in setOf(Svara.R, Svara.RR) &&
                isUpasargaBeforeItsDhatu(state, left, right) &&
                !state.isBlockedAtBoundary(sutra, left.id, right.id)
        }
}

private fun upasargaRtiVrddhi(context: DerivationState, index: Int, sutra: String): DerivationChange {
        val left = context.terms[index]
        val right = context.terms[index + 1]
        val substitute = requireNotNull(Varnamala.getVrddhi(right.varnas.first() as Svara))
        val composed = context.replaceTermVarna(left.id, left.varnas.lastIndex, substitute, sutra)
            .deleteTermVarnas(right.id, 0, 1, sutra)
            .concatenateAfterInitialVowelCoalescence(left.id, right, sutra,
                transferDeferredDesignations = true,
                coalescedLeftVarnaIndices = left.varnas.lastIndex until left.varnas.lastIndex + substitute.size)
        val state = if (right.kind == TermKind.DHATU) composed.copy(stage = DerivationStage.ANGAKARYA) else composed
        return DerivationChange(state, "$sutra: vṛddhi (${substitute.toDevanagari()}) for upasarga अवर्ण + ऋ of the dhātu.")
}

/**
 * 6.1.92 वा सुप्यापिशलेः: before a nāmadhātu (सुब्धातु) the vṛddhi of 6.1.91 is optional, in Āpiśali's view; otherwise
 * 6.1.87 gives guṇa. Kāśikā: उप + ऋषभीयति → उपार्षभीयति / उपर्षभीयति. The nāmadhātu is marked by the caller.
 */
object VaSupyApishalehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.92", text = "वा सुप्यापिशलेः",
    hindiExplanation = "आपिशलि के मत में अवर्णान्त उपसर्ग से परे ऋकारादि नामधातु हो तो विकल्प से वृद्धि एकादेश होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610092,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.VOWEL_SANDHI, priority = SutraPriority.APAVADA,
    blocks = setOf("6.1.87"),
), DerivationSutra {
    override fun matches(context: DerivationState) = upasargaRtiSite(context, sutra, namadhatu = true) != null
    override fun apply(context: DerivationState) =
        upasargaRtiVrddhi(context, requireNotNull(upasargaRtiSite(context, sutra, namadhatu = true)), sutra)
}
