package dev.panini.ashtadhyayi

import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.sutra.*

/** What the elision of a taddhita affix by लुक्, लुप् (1.1.61) has to say to the other sūtras. */
internal object TaddhitaLuk {
    /** Nothing the affix would cause in the stem happens (1.1.63 न लुमताङ्गस्य), so the elision comes before these. */
    val stemRules = setOf("1.4.17", "1.4.18", "6.1.73", "6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.97", "6.1.101", "7.1.2", "7.2.117", "7.2.118", "7.3.3", "7.3.4", "7.3.15", "7.3.16", "7.3.17", "7.3.19", "7.3.20",
        "7.3.50", "7.3.51", "6.4.144", "6.4.146", "6.4.148", "6.4.151", "7.3.111", "7.4.13", "8.2.7", "8.2.30", "8.2.39", "8.4.56")

    /** The sūtras that elide by लुक्; लुप् (4.2.4, 4.2.81, 4.3.166 …) keeps the feminine affix of the stem (1.2.51). */
    val byLuk = setOf("vartika:5.1.111:punyahavacanadibhyo-luk", "2.4.58", "2.4.59", "2.4.60", "2.4.62", "2.4.63", "2.4.64", "2.4.65", "2.4.66", "2.4.69", "2.4.70", "4.1.88", "4.1.176", "4.1.177", "4.2.64", "4.2.65", "4.3.34", "4.3.35", "4.3.36", "4.3.37", "4.3.107", "4.3.163", "4.4.24", "4.4.79", "5.1.28", "5.1.29", "5.1.30",
        "5.1.31", "5.1.55", "5.1.88", "5.1.89")
}

/** The stem and the taddhita affix just given to it. */
internal fun DerivationState.newTaddhita(): Pair<DerivationTerm, DerivationTerm>? = terms.takeIf { it.size == 2 && it[0].kind == TermKind.PRATIPADIKA && it[1].kind == TermKind.PRATYAYA }
    ?.takeIf { it[1].sourceSupAffix == null && it[1].createdBySutra?.firstOrNull() in setOf('4', '5') }?.let { it[0] to it[1] }

/** The affix goes, and with it the sense is expressed: no other affix is wanted. */
internal fun DerivationState.elideTaddhita(affix: DerivationTerm, sutra: String): DerivationState =
    listOf("8.2.7", "8.2.30", "8.2.39", "8.4.56").fold(removeTerm(affix.id, sutra)) { state, other -> state.blockSutra(other, sutra) }.let { it.copy(context = it.context.copy(requestedMeaning = null)) }

/** 2.4.62 बहुषु तेनैवास्त्रियाम्: many are meant by this very affix, and not women. */
internal fun DerivationState.isManyMen() = says(DerivationalEnvironment.BAHUSHU) && !says(DerivationalEnvironment.STRI_APATYA)

/** The sense asked for, a descendant of any degree being अपत्य. */
internal fun DerivationState.isOneOf(senses: Set<DerivationalMeaning>): Boolean {
    val asked = context.requestedMeaning ?: return false
    return asked in senses || DerivationalMeaning.APATYA in senses && (asked == DerivationalMeaning.GOTRA || asked == DerivationalMeaning.YUVAN_APATYA && "4.1.94" in activeAdhikaras)
}

/** A sūtra that elides the taddhita affix another sūtra has given in the sense stated: पञ्चकपाल, आमलक, पञ्चालाः. */
abstract class TaddhitaLukSutra(
    number: String, text: String, hindi: String, private val senses: Set<DerivationalMeaning>, vibhasha: Boolean = false, blocks: Set<String> = emptySet(),
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi, type = if (vibhasha) SutraType.VIBHASHA else SutraType.APAVADA,
    chapter = placeOf(number).substringBefore('.').toInt(), pada = placeOf(number).split('.')[1].toInt(), optional = vibhasha,
    kramaValue = placeOf(number).split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = blocks + TaddhitaLuk.stemRules,
), DerivationSutra, StandingNishedha {
    override val source: dev.panini.sutra.runtime.SutraSource? get() = vartikaSource(number, text) ?: super.source

    protected abstract fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState): Boolean

    /** Once the stem is called भ or पद before the affix, the affix has stayed. */
    private val stemNames = setOf(Samjna.BHA, Samjna.PADA)

    private fun affix(state: DerivationState) = if (!state.isOneOf(senses)) null else state.newTaddhita()?.takeIf { it.first.id !in state.samjnas.filter { s -> s.samjna in stemNames }.map { s -> s.targetId } }?.takeIf { (stem, affix) -> applies(stem, affix, state) }?.second

    /** What is left is a stem still, and no pada: the Tripādī waits (शतभिषज्). */
    private fun keepsStem(state: DerivationState) = sutra in state.appliedSutras && state.context.rupa.vibhakti == null && state.terms.singleOrNull()?.kind == TermKind.PRATIPADIKA

    override fun matches(context: DerivationState) = affix(context) != null || keepsStem(context)

    override fun apply(context: DerivationState): DerivationChange {
        val affix = affix(context) ?: return DerivationChange(context, "$number leaves a stem.")
        return DerivationChange(context.elideTaddhita(affix, sutra), "$number elides ${affix.upadesha} after ${context.terms.first().surface}.")
    }

    override fun applyAll(state: DerivationState) =
        if (optional) listOf(apply(state), DerivationChange(state, "$number declined: the affix stays.", applied = false)) else listOf(apply(state))
}

/** A sūtra that sends one sense to the affixes of another (…वत्): मासिक of the deity as of what is in the month (4.2.34). It also gives a descendant the name गोत्र or युवन् (4.1.162–4.1.167). */
abstract class TaddhitaAtideshaSutra(
    number: String, text: String, hindi: String, private val from: Set<DerivationalMeaning>, private val to: DerivationalMeaning,
    private val also: Set<DerivationalEnvironment> = emptySet(), vibhasha: Boolean = false, blocks: Set<String> = emptySet(), type: SutraType = SutraType.ATIDESHA,
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi, type = if (vibhasha) SutraType.VIBHASHA else type,
    chapter = number.substringBefore('.').toInt(), pada = number.split('.')[1].toInt(), optional = vibhasha,
    kramaValue = number.split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
    role = SutraRole.Vidhi, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = blocks + from.mapNotNull(TaddhitaArtha.namedBy::get) - number,
), DerivationSutra {
    protected abstract fun applies(stem: DerivationTerm, state: DerivationState): Boolean

    override fun matches(context: DerivationState) = context.context.requestedMeaning in from && context.context.rupa.vibhakti == null &&
        context.allEffectiveTerms.none { it.kind == TermKind.PRATYAYA || it.kind == TermKind.DHATU } &&
        context.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA }?.let { applies(it, context) } == true

    override fun apply(context: DerivationState) = DerivationChange(
        context.copy(context = context.context.copy(requestedMeaning = to, environments = context.context.environments + also)), "$number: the sense takes the affixes of $to.")

    override fun applyAll(state: DerivationState) = if (optional) listOf(apply(state), DerivationChange(state, "$number declined.", applied = false)) else listOf(apply(state))
}

/** A sūtra that keeps others from the stem as long as it speaks of it; once it has spoken it has nothing more to do. */
interface StandingNishedha

/** A sūtra that forbids an affix, or its elision: पैङ्गीय (4.2.113), मौञ्ज (4.3.151), पाञ्चाली (4.1.178). */
abstract class TaddhitaNishedhaSutra(number: String, text: String, hindi: String, private val senses: Set<DerivationalMeaning>, private val forbids: Set<String>) :
    Sutra<DerivationState, DerivationChange>(
        number = number, text = text, hindiExplanation = hindi, type = SutraType.NISHEDHA,
        chapter = number.substringBefore('.').toInt(), pada = number.split('.')[1].toInt(), optional = false,
        kramaValue = number.split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
        role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA, blocks = forbids,
    ), DerivationSutra, StandingNishedha {
    protected abstract fun applies(stem: DerivationTerm, state: DerivationState): Boolean

    override fun matches(context: DerivationState) = context.isOneOf(senses) && context.context.rupa.vibhakti == null &&
        context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA }?.let { applies(it, context) } == true

    override fun apply(context: DerivationState) = DerivationChange((forbids - context.blockedSutras.keys).fold(context) { state, other -> state.blockSutra(other, number) },
        "$number keeps ${forbids.joinToString()} from ${context.terms.first().surface}.")
}
