package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.22 परेश्च घाङ्कयोः: the र् of परि optionally becomes ल् before the words घ and अङ्क: परिघः/पलिघः,
 * पर्यङ्कः/पल्यङ्कः. घ is the word itself, not the तरप्/तमप् of 1.1.22 (स्वरूपग्रहणम्). The vārttika योगे च adds
 * योग: परियोगः/पलियोगः. Read where परि is the first member of a compound, with the following member as given.
 */
object PareshcaGhankayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.22",
    text = "परेश्च घाङ्कयोः",
    hindiExplanation = "घ और अङ्क शब्द परे होने पर परि के रेफ को विकल्प से लकार होता है, जैसे पलिघः, पल्यङ्कः।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820022,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    // The default keeps र् (परिघः, पर्यङ्कः), as for the other optional sounds of 8.2.
    override val appliesByDefault = false

    private val words = listOf("घ", "अङ्क", "योग").map { it.toVarnas() }
    private val par = listOf<Varna>(Vyanjana.PA, Svara.A, Vyanjana.RA)

    private data class Located(val termId: String, val index: Int, val varna: Varna, val origin: Set<String>)

    private fun target(state: DerivationState): Located? {
        if (sutra in state.appliedSutras || !state.context.has(DerivationalEnvironment.SAMASA_PURVAPADA)) return null
        val flat = state.terms.flatMap { term ->
            val origins = term.completedPadaOrigins.takeIf { it.size == term.varnas.size } ?: List(term.varnas.size) { setOf(term.id) }
            term.varnas.mapIndexed { i, v -> Located(term.id, i, v, origins[i]) }
        }
        val leftId = flat.firstOrNull()?.origin?.singleOrNull() ?: return null
        val left = flat.takeWhile { it.origin == setOf(leftId) }
        if (left.size != 4 || left.take(3).map { it.varna } != par || left[3].varna !in setOf(Svara.I, Vyanjana.YA)) return null
        val right = flat.drop(left.size).map { it.varna }.let { if (it.lastOrNull() == Ayogavaha.VISARGA) it.dropLast(1) else it }
        val stem = right.let { if (left[3].varna == Vyanjana.YA && it.firstOrNull() == Svara.A) listOf<Varna>(Svara.A) + it.drop(1) else it }
        return left[2].takeIf { stem in words }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val ra = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(ra.termId, ra.index, listOf(Vyanjana.LA), sutra),
            "8.2.22 replaces the र् of परि with ल् before घ, अङ्क or योग.")
    }
}
