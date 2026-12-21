package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.94 दीर्घो लघोः: in the same context the light abhyāsa vowel is lengthened: चि → ची (अचीकरत्), चु → चू
 * (अचूचुरत्). Before a root-initial cluster the abhyāsa is heavy and stays short: अदुद्रवत्.
 */
object DirghoLaghohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.94",
    text = "दीर्घो लघोः",
    hindiExplanation = "सन्वद्भाव के विषय में लघु अभ्यास को दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740094,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val long: Map<Varna, Varna> = mapOf(Svara.I to Svara.II, Svara.U to Svara.UU)

    private fun target(context: DerivationState): DerivationTerm? {
        if (SanvalLaghuniCanpareSutra.matches(context)) return null
        val abhyasa = sanvatAbhyasa(context) ?: return null
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        // The abhyāsa is light only when a single consonant begins the root.
        if (root.varnas.size >= 2 && root.varnas[0] is Vyanjana && root.varnas[1] is Vyanjana) return null
        // The छ् of the root takes तुक् before it (6.1.73), so the abhyāsa is heavy: अचुच्छुटत्.
        if (root.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.CHA) return null
        return abhyasa.takeIf { it.varnas[1] in long }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = requireNotNull(target(context))
        return DerivationChange(
            context.replaceTermVarna(abhyasa.id, 1, listOf(long.getValue(abhyasa.varnas[1])), sutra),
            "7.4.94 lengthens the light abhyāsa vowel.",
        )
    }
}
