package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.3.138 चौ — before च् (अञ्चुँ with its न and अ lost, 6.4.138), the pūrvapada's final अण् is lengthened:
 * प्रति च् → प्रतीचः, दधीचः, मधूचः (Kāśikā).
 */
object CauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.138", text = "चौ",
    hindiExplanation = "लुप्त नकार-अकार वाले अञ्चु (च्) परे पूर्वपद के अण् को दीर्घ होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630138,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val long = mapOf(Svara.A to Svara.AA, Svara.I to Svara.II, Svara.U to Svara.UU)

    private fun target(context: DerivationState): Pair<String, Int>? {
        if ("6.4.138" !in context.appliedSutras || "6.3.138" in context.appliedSutras) return null
        val stem = context.terms.getOrNull(context.terms.size - 2) ?: return null
        val v = stem.varnas
        if (v.lastOrNull() != Vyanjana.CA || v.getOrNull(v.lastIndex - 1) !in long) return null
        return stem.id to v.lastIndex - 1
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (id, at) = requireNotNull(target(context))
        val vowel = context.terms.first { it.id == id }.varnas[at] as Svara
        return DerivationChange(context.replaceTermVarna(id, at, listOf(long.getValue(vowel)), sutra)
            .copy(stage = DerivationStage.PADA_FORMED), "6.3.138 lengthens the pūrvapada's $vowel before च्.")
    }
}
