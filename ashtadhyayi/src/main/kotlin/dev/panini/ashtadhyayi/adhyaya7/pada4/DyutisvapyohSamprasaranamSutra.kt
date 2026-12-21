package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.67 द्युतिस्वाप्योः सम्प्रसारणम्: विदिद्युते, व्यदिद्युतत्, विदिद्योतिषते, विदेद्युत्यते; सुष्वापयिषति (Kāśikā). Modelled for द्युत्; the ṇyanta स्वापि with सन् is not derived.
 */
object DyutisvapyohSamprasaranamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.67",
    text = "द्युतिस्वाप्योः सम्प्रसारणम्",
    hindiExplanation = "द्युत् और स्वापि के अभ्यास को सम्प्रसारण होता है: दिद्युते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740067,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun abhyasa(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.terms.none { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "01.0842" }) return null
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return null
        return abhyasa.takeIf { context.samjnas.any { s -> s.targetId == abhyasa.id && s.samjna == Samjna.ABHYASA } && it.varnas.getOrNull(1) == Vyanjana.YA }
    }

    override fun matches(context: DerivationState) = abhyasa(context) != null

    // 6.1.108 keeps the इ and drops the उ after it.
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.replaceTermVarnaRange(requireNotNull(abhyasa(context)).id, 1, 2, listOf(Svara.I), emptyMap(), sutra), "7.4.67 gives the abhyāsa of द्युत् samprasāraṇa.")
}
