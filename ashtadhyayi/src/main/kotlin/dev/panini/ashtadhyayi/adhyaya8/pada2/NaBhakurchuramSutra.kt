package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.79 न भकुर्छुराम्: 8.2.76–8.2.77 do not lengthen the vowel of कुर् (कृ as कुर्: कुर्मः, कुर्यात्) or of छुर्
 * (छुर्यात्). कृ's इर् is not कुर् (चिकीर्षति). A stem that ends in र् or व् and is भ stays short too, since 8.2.77 looks only at
 * roots there: धुर्य, दिव्य. The भ is said of the stem in र् or व्, so प्रतिदीव्ना, whose stem ends in न्, is long (Kāśikā).
 */
object NaBhakurchuramSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.79",
    text = "न भकुर्छुराम्",
    hindiExplanation = "भ-संज्ञक शब्द, कुर् और छुर् की उपधा को दीर्घ नहीं होता, जैसे कुर्मः, छुर्यात्।",
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820079,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DHATU,
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    /** The root, by its upadeśa, with [vowel] before its र्, is कुर् or छुर्. */
    fun forbids(upadesha: String?, vowel: Varna?) =
        upadesha == "छुरँ" || upadesha in setOf("डुकृञ्", "कृञ्") && vowel == Svara.U

    private fun site(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.takeIf { root ->
        val at = root.varnas.lastIndex
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        val next = context.terms.dropWhile { it.id != root.id }.drop(1).firstOrNull { it.varnas.isNotEmpty() }
        sutra !in context.appliedSutras && at >= 1 && root.varnas[at] == Vyanjana.RA && forbids(upadesha, root.varnas[at - 1]) &&
            next?.varnas?.firstOrNull() is Vyanjana
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context))
        val at = root.varnas.lastIndex - 1
        return DerivationChange(context.retainTermVarna(root.id, at, root.varnas[at], sutra), "8.2.79: the vowel stays short.")
    }
}
