package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** The root before च्लि in kartari लुङ्, with the च्लि still standing for its substitute (3.1.44–3.1.66). */
internal class CliSite(val root: DerivationTerm, val cli: DerivationTerm, val ending: DerivationTerm) {
    val id = root.sourceDhatuId
    val parasmaipada get() = ending.sourceTingAffix?.pada == PadaType.PARASMAIPADA
}

internal fun DerivationState.cliSite(): CliSite? {
    if (effectiveContext.rupa.lakara != Lakara.LUNG || effectiveContext.rupa.prayoga.let { it != null && it != Prayoga.KARTARI }) return null
    val index = terms.indexOfFirst { it.upadesha == "च्लि" }
    // A root with a sanādi affix is another root: अजीगमत्.
    if (index <= 0 || effectiveContext.requestedSanadi.isNotEmpty()) return null
    val root = terms[index - 1].takeIf { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    return CliSite(root, terms[index], terms.last())
}

internal fun DerivationState.replaceCli(cli: DerivationTerm, upadesha: String, sutra: String): DerivationState =
    replaceWholeAffix(cli.id, upadesha, sutra, WholeAffixDesignationPolicy.FreshUpadesha, upadesha = upadesha)
        .copy(stage = DerivationStage.PRATYAYA_SELECTED)

/** The sūtras that always give च्लि another substitute than सिच्, where 3.1.44 does not name them itself. */
internal val aoristSubstitutes: List<DerivationSutra> by lazy {
    listOf(AsyativaktikhyatibhyoAngSutra, LipisicihvashCaSutra, SartishastyartibhyashCaSutra, CinTePadahSutra)
}

/** स्पृशमृशकृषतृपदृपां सिज् वा वक्तव्यः (vārttika on 3.1.44): अक्राक्षीत्, अकार्क्षीत् beside अकृक्षत्. */
internal fun sicVaRoot(root: DerivationTerm) = root.sourceDhatuId in setOf("06.0158", "06.0161", "01.1145", "06.0006", "04.0092", "04.0093")
