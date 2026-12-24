package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*

/** The sūtras that make the इट् of a valādi ārdhadhātuka optional, each with both forms as its alternatives, and 7.2.72. 7.2.35 leaves their places to them. */
internal fun DerivationState.optionalItPending(): Boolean = once("optionalItPending") {
    SvaratisutisuyatiSutra.matches(it) || RadhadibhyashCaSutra.matches(it) || LingsicorAtmanepadesuSutra.matches(it) ||
        RtashCaSamyogadehSutra.matches(it) || SesiciKrtacrtaSutra.matches(it) || TishasahalubharushaSutra.matches(it) || StusudhunbhyahParasmaipadesuSutra.matches(it)
}

/** The two alternatives: the affix at [index] with its इट्, and the root taken as aniṭ; [sutra] is marked on the affix so it is not asked again. */
internal fun DerivationState.withAndWithoutIt(index: Int, sutra: String, itFirst: Boolean): List<DerivationChange> {
    val marked = replaceTerm(terms[index].id, terms[index].copy(establishedBySutras = terms[index].establishedBySutras + sutra))
    val with = DerivationChange(marked.insertKvasuIt(index, sutra), "$sutra gives the affix its optional इट्.")
    val without = DerivationChange(marked.replaceTerm(terms[index - 1].id, marked.terms[index - 1].copy(itStatus = ItStatus.ANIT)), "$sutra: the affix stays without इट्.")
    return if (itFirst) listOf(with, without) else listOf(without, with)
}

/** The ātmanepada सिच् or the सीयुट् of āśīrliṅ, right after its root. */
internal fun DerivationState.atmanepadaLingSic(): Int? {
    if (allEffectiveTerms.any { it.id == "it-agama" } || effectiveContext.requestedSanadi.isNotEmpty()) return null
    val ending = terms.last()
    val pada = (ending.sourceTingAffix ?: dev.panini.core.TingAffix.entries.firstOrNull { it.upadesha == ending.upadesha })?.pada
    if (pada != dev.panini.core.PadaType.ATMANEPADA) return null
    val index = terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() ||
        effectiveContext.isAshirling && it.id == "siyut" && !it.itProcessingPending && it.varnas.firstOrNull() == Vyanjana.SA }
    return index.takeIf { it > 0 && terms[it - 1].kind == TermKind.DHATU && terms[it - 1].id != "abhyasa" }
}
