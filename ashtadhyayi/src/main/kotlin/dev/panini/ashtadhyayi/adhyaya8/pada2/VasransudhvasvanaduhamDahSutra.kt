package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.KrtAffix
import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.sutra.SutraStage
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.PadaFinalDIdentity
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari

/**
 * 8.2.72 वस्रंसुध्वंस्वनडुहां दः: at the end of a pada the final of a वसु stem, स्रंस्, ध्वंस् and अनडुह् is द्. Kāśikā: विद्वद्भ्याम्,
 * उखास्रद्भ्याम्, पर्णध्वद्भ्याम्, अनडुद्भ्याम्. It sets aside the रुँ of 8.2.66 and the ढ् of 8.2.31 (रुत्वे नाप्राप्त इदमारभ्यते … अनडुहोऽपि ढत्वमनेन बाध्यते).
 * The first pair of functions serves the first member of a compound, the second a word before its own ending.
 */
object VasransudhvasvanaduhamDahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "8.2.72",
    text = "वस्रंसुध्वंस्वनडुहां दः",
    hindiExplanation = "वस्, स्रंस्, ध्वंस् और अनडुह् के अन्त्य वर्ण के स्थान पर पदान्त में द् होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820072,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 70,
    stage = SutraStage.RUTVA,
    blocks = setOf("8.2.66", "8.2.31", "8.2.39"),
), SamasaSutra, UniversalSamasaTransformation, DerivationSutra {
    override fun matches(context: SamasaRuleContext): Boolean =
        context.padas.size >= 2 && PadaFinalDIdentity.contains(context.purvaPada.varnas)

    override fun apply(context: SamasaRuleContext): SamasaRuleResult.Formed {
        val source = context.purvaPada.upadesha
        val replacement = replaceFinalConsonantWithD(context.purvaPada.varnas).toDevanagari()
        return SamasaRuleResult.Formed(
            compoundStem = replacement + context.padas.drop(1).joinToString("") { it.upadesha },
            explanation = "8.2.72 replaces the final consonant of $source with द् in pada position.",
            memberEdits = mapOf(0 to replacement),
        )

    }

    private fun replaceFinalConsonantWithD(stem: List<Varna>): List<Varna> {
        require(stem.lastOrNull() is Vyanjana) { "8.2.72 requires a consonant-final stem: $stem" }
        return stem.dropLast(1) + Vyanjana.DA
    }

    override fun matches(context: DerivationState): Boolean = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val word = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(word.id, word.varnas.lastIndex, listOf(Vyanjana.DA), sutra),
            "8.2.72: the pada-final ${word.varnas.last()} of a वसु stem, स्रंस्, ध्वंस् or अनडुह् becomes द्.")
    }

    private fun target(context: DerivationState): DerivationTerm? =
        SasajusoRuhSutra.target(context)?.takeIf { isVasu(it) || isSramsuDhvamsu(it) } ?: anaduh(context)

    private fun isVasu(term: DerivationTerm) = term.kind == TermKind.PRATIPADIKA &&
        term.varnas.takeLast(3) == listOf(Vyanjana.VA, Svara.A, Vyanjana.SA) &&
        ("क्वसुँ" in term.sourceSuffixUpadeshas || term.upadesha == "विद्वस्")

    /** उखास्रत्, पर्णध्वत्: the क्विप् stem of स्रंस् or ध्वंस्. */
    private fun isSramsuDhvamsu(term: DerivationTerm) = term.kind == TermKind.PRATIPADIKA &&
        KrtAffix.KVIP.upadesha in term.sourceSuffixUpadeshas &&
        term.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } in setOf("स्रन्सुँ", "ध्वन्सुँ")

    /** अनडुह् as a pada before a consonant of a सुप् (1.4.17). */
    private fun anaduh(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, sup) -> stem.kind == TermKind.PRATIPADIKA &&
        stem.upadesha == "अनडुह्" && stem.varnas.lastOrNull() == Vyanjana.HA && sup.sourceSupAffix != null &&
        sup.varnas.firstOrNull() in setOf(Vyanjana.BHA, Vyanjana.SA) && sup.sourceSupAffix != SupAffix.SU }?.first
}
