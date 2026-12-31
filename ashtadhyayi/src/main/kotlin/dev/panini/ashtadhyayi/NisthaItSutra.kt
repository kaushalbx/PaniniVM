package dev.panini.ashtadhyayi

import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.ashtadhyayi.adhyaya7.pada2.insertKvasuIt
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * What one sūtra of 7.2.17–7.2.54 says of a root before a niṣṭhā, क्त्वा or तृच्: that the affix takes इट् or that it does not, and,
 * where the word is given ready-made, what the root looks like in it.
 */
internal class ItCase(
    val roots: Set<String>,
    vararg val said: DerivationalEnvironment,
    val affixes: Set<KrtAffix> = setOf(KrtAffix.KTA, KrtAffix.KTAVATU),
    val upasargas: Set<String> = emptySet(),
    /** The root as the ready-made word has it: म्लिछ् of म्लिष्ट. */
    val form: String? = null,
    /** The sound the ready-made word has for the त् of the affix: न् of लग्न. */
    val initial: Varna? = null,
    /** The root stands with णिच्, which goes. */
    val nic: Boolean = false,
    val it: Boolean = false,
    /** An augment of the Vedic words other than इट्: तरुतृ, तरूतृ. */
    val agama: Svara? = null,
)

/** A sūtra on the इट् of the affix right after the root, by its cases. With [both] it gives the affix with and without; if optional, 7.2.35 is heard where it is declined. */
abstract class NisthaItSutra internal constructor(
    number: String, text: String, hindi: String,
    private val cases: List<ItCase>,
    optional: Boolean = false,
    private val both: Boolean = false,
    bars: Set<String> = emptySet(),
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi,
    type = if (optional || both) SutraType.VIBHASHA else SutraType.APAVADA, chapter = 7, pada = 2, optional = optional,
    kramaValue = 720000 + number.substringAfterLast('.').toInt(),
    role = SutraRole.Apavada, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA, priority = SutraPriority.APAVADA, stage = SutraStage.IT_PROCESSING,
    blocks = setOf("7.2.28", "7.2.35", "7.2.44", "7.2.56", "7.2.116") + bars,
), DerivationSutra {
    /** One of the sūtras of this kind has spoken. */
    private val settled = (17..34).map { "7.2.$it" } + listOf("7.2.47", "7.2.50", "7.2.53", "7.2.54")

    override val appliesByDefault = !optional
    override val hasAlternatives = optional || both || cases.any { it.agama != null }

    private val roots = cases.flatMapTo(HashSet()) { it.roots }

    private fun found(context: DerivationState): List<ItCase> {
        // Few roots are named, so whether this is one of them is asked first.
        if (context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" }?.sourceDhatuId !in roots) return emptyList()
        if (context.appliedSutras.any { it in settled } || context.allEffectiveTerms.any { it.id == "it-agama" }) return emptyList()
        val at = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(at) ?: return emptyList()
        // 7.2.28 is later than these two and decides for सम्-घुष् and आङ्-स्वन् (Kāśikā).
        if ((number == "7.2.18" || number == "7.2.23") && context.terms.getOrNull(at + 1)?.let { dev.panini.ashtadhyayi.adhyaya7.pada2.rushyadiNistha(context, root, it) } == true) return emptyList()
        return cases.filter { case ->
            val affix = context.terms.getOrNull(if (case.nic) at + 2 else at + 1)
            root.sourceDhatuId in case.roots && affix != null && affix.matchesAnyAffix(*case.affixes.toTypedArray()) &&
                (!case.nic || context.terms[at + 1].matchesAffix(SanadiAffix.NIC)) && case.said.all(context::says) &&
                (case.upasargas.isEmpty() || context.terms.any { term -> term.upadesha in case.upasargas && context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } })
        }
    }

    override fun matches(context: DerivationState) = found(context).isNotEmpty()

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val given = found(state).flatMap { case -> if (both) listOf(change(state, case, true), change(state, case, false)) else listOf(change(state, case, case.it)) }
        return if (optional) given + DerivationChange(state, "$number declined.", applied = false) else given
    }

    private fun change(context: DerivationState, case: ItCase, withIt: Boolean): DerivationChange {
        val at = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms[at]
        var state = if (case.nic) context.removeTerm(context.terms[at + 1].id, sutra) else context
        case.form?.let { form -> state = state.replaceTermVarnaRange(root.id, 0, root.varnas.size, form.toVarnas(), emptyMap(), sutra) }
        case.initial?.let { sound -> state.terms[at + 1].let { affix -> state = state.replaceTermVarna(affix.id, affix.varnas.indexOf(Vyanjana.TA), listOf(sound), sutra) } }
        case.agama?.let { vowel ->
            state = state.copy(terms = state.terms.take(at + 1) + DerivationTerm("ut-agama", listOf<Varna>(vowel).toDevanagari(), TermKind.AGAMA, upadesha = "उट्", createdBySutra = sutra,
                itProcessingPhase = ItProcessingPhase.PROCESSED, augmentTargetId = state.terms[at + 1].id, mergeIntoAugmentTarget = false) + state.terms.drop(at + 1))
        }
        if (withIt) return DerivationChange(state.insertKvasuIt(at + 1, sutra), "$number gives ${root.surface} and its affix इट्.")
        state = state.replaceTerm(root.id, state.terms[at].copy(itStatus = ItStatus.ANIT))
        return DerivationChange(state.retaining(sutra), "$number leaves the affix after ${root.surface} without इट्.")
    }
}
