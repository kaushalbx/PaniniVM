package dev.panini.ashtadhyayi.vartika.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** A vārttika on 8.2.18 by which the र् of the [words] it names may be ल्, where one of the [asked] is stated. */
abstract class LatvaVartika(name: String, text: String, hindi: String, private val asked: Set<DerivationalEnvironment>, private val words: Set<String>) : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.2.18:$name", text = text, hindiExplanation = hindi,
    type = SutraType.VIBHASHA, chapter = 8, pada = 2, optional = true, kramaValue = 820018,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.2.18", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/8/8.2.18.htm")

    override val hasAlternatives = true

    private fun site(state: DerivationState): Pair<DerivationTerm, Int>? = if (sutra in state.appliedSutras || asked.none { state.context.has(it) }) null
        else state.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA && it.upadesha in words }?.let { stem -> stem.varnas.indexOfLast { it == Vyanjana.RA }.takeIf { it >= 0 }?.let { stem to it } }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (stem, at) = requireNotNull(site(state))
        return listOf(DerivationChange(state.replaceTermVarna(stem.id, at, listOf(Vyanjana.LA), sutra), "$text: र् of ${stem.surface} becomes ल्."),
            DerivationChange(state.retainTermVarna(stem.id, at, Vyanjana.RA, sutra), "$text is optional: र् stays."))
    }
}
