package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana

/** The abhyāsa before यङ् once 7.4.60 has left it one consonant and अ, and the root after it. */
internal class YangAbhyasa(val abhyasa: DerivationTerm, val root: DerivationTerm, val upadesha: String)

internal fun DerivationState.yangAbhyasa(): YangAbhyasa? {
    if (allEffectiveTerms.none { it.upadesha == "यङ्" }) return null
    val abhyasa = terms.firstOrNull { it.id == "abhyasa" } ?: return null
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    if (abhyasa.varnas.size != 2 || abhyasa.varnas[0] !is Vyanjana || abhyasa.varnas[1] != Svara.A) return null
    val upadesha = root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha
    return YangAbhyasa(abhyasa, root, upadesha)
}

/** 7.4.84's roots: वञ्चु, स्रंसु, ध्वंसु, भ्रंसु, कस, पत्लृ, पद, स्कन्दिर्. */
internal val nikRoots = setOf("वञ्चुँ", "स्रंसुँ", "ध्वंसुँ", "भ्रंसुँ", "कसँ", "पतॢँ", "पदँ", "स्रन्सुँ", "ध्वन्सुँ", "भ्रन्सुँ", "वन्चुँ", "स्कन्दिँर्")

/** 7.4.87's roots: चर and फल. */
internal val caraPhalIds = setOf("01.0640", "01.0594", "01.0608")

/** 7.4.86's roots: जप, जभ, दह, दश, भञ्ज, पश. */
internal val japadiRoots = setOf("जपँ", "जभँ", "जभीँ", "दहँ", "दन्शँ", "भञ्जोँ", "भन्जोँ", "पशँ")

private val nasals: Set<Varna> = setOf(Vyanjana.MA, Vyanjana.NA, Vyanjana.NNA, Vyanjana.NYA, Vyanjana.NGA)

/**
 * 7.4.85: the root ends in a nasal and its own vowel is अ, never long (तपर: बाभाम्यते, not बम्भाम्यते).
 */
internal fun YangAbhyasa.anunasikanta(): Boolean =
    root.varnas.lastOrNull() in nasals && root.varnas.lastOrNull { it is Svara } == Svara.A

/** 7.4.90 with रीगृत्वत इति वक्तव्यम् (vārttika): the root has an ऋ before its end (वृत्, नृत्, कृष्; पृच्छ्, वृश्च्). */
internal fun YangAbhyasa.rdupadha(): Boolean = Svara.R in root.varnas.dropLast(1)

/** यङ् has gone by 2.4.74. */
internal val DerivationState.isYangLuk get() = droppedTerms.any { it.upadesha == "यङ्" && it.droppedBySutra == "2.4.74" }

/** The ऋ-final root standing directly before a यङ् that is still there. */
internal fun DerivationState.rtBeforeYang(): DerivationTerm? {
    val index = terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
    val next = terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }
    return terms.getOrNull(index)?.takeIf { it.varnas.lastOrNull() == Svara.R && next?.upadesha == "यङ्" && next.varnas.firstOrNull() == Vyanjana.YA }
}

/** Which of 7.4.84–7.4.86 and 7.4.90 gives the abhyāsa an augment (नीक्, नुक्, रीक्); 7.4.83 holds only where none does. */
internal fun YangAbhyasa.augmentSutra(luk: Boolean = false): String? = when {
    // कस गतौ of the भ्वादि, not the अदादि कस्.
    upadesha in nikRoots && root.sourceDhatuId != "02.0015" -> "7.4.84"
    root.sourceDhatuId in caraPhalIds -> "7.4.87"
    anunasikanta() -> "7.4.85"
    upadesha in japadiRoots -> "7.4.86"
    rdupadha() -> if (luk) "7.4.91" else "7.4.90"
    luk && root.varnas.lastOrNull() == Svara.R -> "7.4.92"
    else -> null
}

/** पापति has no नीक् (vārttika on 3.2.171), so its abhyāsa is long. */
internal fun DerivationState.pata() = "कि" in context.requestedKrt

/** The abhyāsa has had its augment already. */
internal fun DerivationState.yangAbhyasaShaped() = listOf("7.4.83", "7.4.84", "7.4.85", "7.4.86", "7.4.87", "7.4.90", "7.4.91", "7.4.92").any { it in appliedSutras }
