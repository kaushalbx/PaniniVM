package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.4.60: हलादिः शेषः. */
object HaladisSeshahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.60", text = "हलादिः शेषः",
    hindiExplanation = "अभ्यास में केवल आरम्भ का हल् रहता है; बाद के हलों का लोप होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740060,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        // The इय्/उव् of 6.4.78 is a later substitute in the abhyāsa, not a consonant of the copied root: इयेष.
        if ("6.4.78" in context.appliedSutras) return false
        // The नीक् and नुक् of 7.4.84–7.4.86 come after the abhyāsa is shaped: पनीपत्यते, जङ्गम्यते.
        if (listOf("7.4.84", "7.4.85", "7.4.86", "7.4.87", "7.4.90", "7.4.91", "7.4.92").any { it in context.appliedSutras }) return false
        // 6.1.17 and its 6.1.108 read the whole abhyāsa first: सुष्वाप, not सस्वाप.
        if (SharpurvahKhayahSutra.matches(context)) return false
        if (dev.panini.ashtadhyayi.adhyaya6.pada1.LityabhyasasyobhayesamSutra.matches(context) ||
            dev.panini.ashtadhyayi.adhyaya6.pada1.SamprasaranacCaSutra.matches(context)) return false
        return context.samjnas.any { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA } &&
            shortenedAbhyasa(abhyasa.varnas) != abhyasa.varnas
    }

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        val removed = abhyasa.varnas.indices.filter { it > 0 && abhyasa.varnas[it] !is dev.panini.shiksha.Svara }.toSet()
        return DerivationChange(
            context.deleteTermVarnaOccurrences(abhyasa.id, removed, sutra),
            "7.4.60 retains only the initial consonant of the abhyāsa ${abhyasa.surface}.",
        )
    }

    private fun shortenedAbhyasa(varnas: List<Varna>) =
        if (varnas.firstOrNull() is Vyanjana) {
            // An anusvāra written in the root is its न् or म्: ददंश, जिहिंस.
            varnas.filterIndexed { index, varna -> index == 0 || varna is dev.panini.shiksha.Svara }
        } else {
            varnas.filter { it is dev.panini.shiksha.Svara }
        }
}
