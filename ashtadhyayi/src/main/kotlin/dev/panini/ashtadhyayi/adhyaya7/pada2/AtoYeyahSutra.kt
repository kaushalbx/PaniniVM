package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.isAshirling
import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.80: ato yeyah. Replaces the liṅ augment यास् with इय् after an a-final aṅga. */
object AtoYeyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.80",
    text = "अतो येयः",
    hindiExplanation = "अकारान्त अङ्ग के बाद लिङ् का यास् इय् हो जाता है।",
    type = SutraType.APAVADA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720080,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
    priority = SutraPriority.APAVADA,
    blocks = setOf("7.2.79"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.effectiveContext.rupa.lakara != Lakara.LING) return false
        if (context.effectiveContext.isAshirling) return false // 7.2.77 सार्वधातुके continues here.

        val yasutIndex = context.terms.indexOfFirst { it.id == "yasut" }
        if (yasutIndex <= 0) return false

        val dhatu = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        if (dhatu?.gana in setOf(DhatuGana.ADADI, DhatuGana.JUHOTYADI)) return false

        val precedingAnga = context.terms[yasutIndex - 1]
        val yasut = context.terms[yasutIndex]
        val endsInA = precedingAnga.varnas.lastOrNull() == Svara.A || precedingAnga.id in setOf("shyan", "sha")
        return endsInA && yasut.varnas == listOf(Vyanjana.YA, Svara.AA, Vyanjana.SA)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val yasut = context.terms.first { it.id == "yasut" }
        return DerivationChange(
            context.replaceWholeAffix(yasut.id, listOf(Svara.I, Vyanjana.YA), sutra, dev.panini.derivation.WholeAffixDesignationPolicy.Consume),
            "7.2.80 replaces यास् with इय् after the a-final aṅga.",
        )
    }
}
