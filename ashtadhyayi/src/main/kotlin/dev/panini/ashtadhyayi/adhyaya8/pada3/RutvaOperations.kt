package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya6.pada1.sutAgamaSutras
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.pratyahara.ItMarker
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

internal val khay = Pratyahara(Vyanjana.KHA, ItMarker.Y)

internal val pum = "पुम्".toVarnas()

internal val nrn = "नॄन्".toVarnas()

internal val kan = "कान्".toVarnas()

/** A pada-final word [word] before a following term whose varṇas satisfy [following]. */
internal fun DerivationState.padaFinalBefore(word: List<Varna>, following: (DerivationTerm, DerivationTerm) -> Boolean): DerivationTerm? {
    for (index in 0 until terms.lastIndex) {
        val left = terms[index]
        val right = terms[index + 1]
        if (left.varnas.filter { it != Ayogavaha.ANUSVARA } != word || !isPadaFinalVarna(left, left.varnas.lastIndex)) continue
        if (following(left, right)) return left
    }
    return null
}

/** 8.3.6 पुमः खय्यम्परे — पुम् takes रु before a खय् followed by an अम्: पुम् + कोकिलः → पुंस्कोकिलः. */
internal fun pumRutvaTarget(state: DerivationState) = state.padaFinalBefore(pum) { _, right ->
    val first = right.varnas.getOrNull(0)
    val second = right.varnas.getOrNull(1)
    first != null && second != null && Ashtadhyayi.pratyaharaEngine.contains(khay, first) &&
        Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AM, second)
}

/** 8.3.10 नॄन् पे — नॄन् takes रु before प: नॄन् + पाहि → नॄँः पाहि. */
internal fun nrnRutvaTarget(state: DerivationState) = state.padaFinalBefore(nrn) { _, right ->
    right.varnas.firstOrNull() == Vyanjana.PA
}

/** 8.3.12 कानाम्रेडिते — कान् takes रु before its āmreḍita (the repeated कान्, 8.1.2): कांस्कान्. */
internal fun kanRutvaTarget(state: DerivationState) = state.padaFinalBefore(kan) { left, right ->
    right.varnas == kan
}

/**
 * 8.3.5 समः सुटि — सम् takes रु before the augment सुट् (6.1.137–6.1.139): सम् + स्करोति → संस्स्करोति, सँस्स्करोति.
 */
internal fun samRutvaTarget(state: DerivationState) = state.padaFinalBefore("सम्".toVarnas()) { _, right ->
    state.appliedSutras.any { it in sutAgamaSutras } && right.varnas.take(2) == listOf(Vyanjana.SA, Vyanjana.KA)
}

/** The sources of रु in 8.3.5–8.3.12 that 8.3.2 and 8.3.4 also see. */
internal fun otherRutvaTarget(state: DerivationState): DerivationTerm? =
    samRutvaTarget(state) ?: pumRutvaTarget(state) ?: nrnRutvaTarget(state) ?: kanRutvaTarget(state)
