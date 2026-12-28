package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.4.76: भृञामित्. The ऋ of a reduplicated भृञ् root is replaced by इ. */
object BhrnamItSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.76",
    text = "भृञामित्",
    hindiExplanation = "भृञ्-धातु के अभ्यास में ऋ-वर्ण के स्थान पर इ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740076,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val replaced = setOf(Svara.R, Svara.RR, Svara.A, Svara.AA)

    override fun matches(context: DerivationState): Boolean {
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        // श्लौ (from 7.4.75): only before श्लु, and before the आम् of 3.1.39, which counts as श्लु: बिभर्ति, बिभराञ्चकार; but बभार.
        if (context.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LIT && "3.1.39" !in context.appliedSutras) return false
        if (context.allEffectiveTerms.any { it.upadesha == "यङ्" }) return false // जाहायते
        return context.samjnas.any { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA } &&
            (dhatu.varnas == listOf(Vyanjana.BHA, Svara.R) &&
                dhatu.upadeshaVarnas.takeLast(3) == listOf(Vyanjana.BHA, Svara.R, Vyanjana.NYA) ||
                // भृञां त्रयाणाम्: माङ् and ओहाङ् too: मिमीते, जिहीते; not जहाति (Kāśikā).
                dhatu.sourceDhatuId in setOf("03.0006", "03.0007", "03.0008")) &&
            abhyasa.varnas.any { it in replaced }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        val replacements = abhyasa.varnas.indices.filter { abhyasa.varnas[it] in replaced }
            .associateWith { Svara.I }
        return DerivationChange(
            context.replaceTermVarnaOccurrences(abhyasa.id, replacements, sutra),
            "7.4.76 gives इ in the abhyāsa ${abhyasa.surface}.",
        )
    }
}
