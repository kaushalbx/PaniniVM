package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.80 वाऽम्शसोः: before अम् and शस्, स्त्री takes इयङ् (6.4.79) only optionally: स्त्रियम्/स्त्रीम्,
 * स्त्रियः/स्त्रीः. The इयङ् branch is the default; the other leaves the stem for 6.1.107 and 6.1.102.
 */
object VamShasohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.80", text = "वाऽम्शसोः",
    hindiExplanation = "अम् और शस् परे होने पर स्त्री शब्द को इयङ् आदेश विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, optional = true, kramaValue = 640080,
    role = SutraRole.Apavada, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    nimittaScope = NimittaScope.BOTH, priority = SutraPriority.APAVADA, blocks = setOf("6.4.79"),
    dependencies = setOf("6.4.1"),
), DerivationSutra {
    /** Set on the stem once the option is taken either way, so neither 6.4.80 nor 6.4.79 applies again. */
    const val DECIDED = "6.4.80"

    private val striiVarnas: List<Varna> = listOf(Vyanjana.SA, Vyanjana.TA, Vyanjana.RA, Svara.II)
    private val striyVarnas: List<Varna> = listOf(Vyanjana.SA, Vyanjana.TA, Vyanjana.RA, Svara.I, Vyanjana.YA)

    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras || context.terms.size < 2) return false
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        if (DECIDED in stem.establishedBySutras || stem.varnas != striiVarnas) return false
        // Only once the affix begins with its vowel (शस्'s श् is an it, 1.3.8–1.3.9), as 6.4.79 requires.
        if (affix.varnas.firstOrNull() !is Svara) return false
        return affix.matchesUpadesha(SupAffix.AM.upadesha) || affix.matchesUpadesha(SupAffix.SAS.upadesha)
    }

    private fun iyang(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val substituted = context.substituteTermVarnas(stem.id, striyVarnas, Svara.II, listOf(Svara.I, Vyanjana.YA), sutra)
        val marked = substituted.terms.first { it.id == stem.id }
        return DerivationChange(
            substituted.replaceTerm(stem.id, marked.copy(establishedBySutras = marked.establishedBySutras + DECIDED))
                .copy(stage = DerivationStage.ANGAKARYA),
            "6.4.80: स्त्री takes इयङ् before ${context.terms.last().upadesha} (one option).")
    }

    private fun retained(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        return DerivationChange(
            context.replaceTerm(stem.id, stem.copy(establishedBySutras = stem.establishedBySutras + DECIDED)),
            "6.4.80: स्त्री keeps its ई before ${context.terms.last().upadesha} (the other option).")
    }

    override fun apply(context: DerivationState): DerivationChange = iyang(context)
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(iyang(state), retained(state))
}
