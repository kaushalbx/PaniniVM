package dev.panini.ashtadhyayi

import dev.panini.core.DhatuGana
import dev.panini.derivation.*
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** What the speaker says when a kṛt affix is to be chosen: the root, the words before it, the sense and its circumstances. */
class KrtAsk private constructor(
    /** Null where the stem is a noun with क्यच् or another affix of 3.1.8–3.1.27. */
    private val dhatu: Dhatu?,
    private val surface: String,
    private val words: KrtWords,
    /** The root has णिच्. */
    val nic: Boolean,
    val meaning: DerivationalMeaning,
    private val state: DerivationalContext,
) {
    /** सन्, यङ्, क्यच् … where the stem has one (3.1.32). */
    val sanadi get() = state.requestedSanadi.firstOrNull()
    /** The word before the upapada. */
    val outer get() = words.outer
    /** The affix the speaker states. */
    val affix get() = words.affix
    val id get() = dhatu?.id
    val upadesha get() = dhatu?.upadesha ?: surface
    val upapada get() = words.upapada
    val pres get() = words.upasargas

    /** The upasarga, when there is just one. */
    val pre get() = pres.singleOrNull()
    val karman get() = words.relation == UpapadaRelation.KARMAN
    val adhikarana get() = words.relation == UpapadaRelation.ADHIKARANA
    val karana get() = words.relation == UpapadaRelation.KARANA
    val apadana get() = words.relation == UpapadaRelation.APADANA
    val kartrUpapada get() = words.relation == UpapadaRelation.KARTR
    val upamana get() = words.relation == UpapadaRelation.UPAMANA
    val sup get() = words.relation == UpapadaRelation.SUP
    val endsInHal get() = !nic && sounds.last() is Vyanjana
    val endsInI get() = nic || sounds.last() == Svara.I || sounds.last() == Svara.II

    /** 6.1.45 आदेच उपदेशेऽशिति: a root taught in एच् ends in आ before these affixes. */
    val endsInA get() = !nic && (sounds.last() == Svara.AA || sounds.last() in setOf(Svara.E, Svara.AI, Svara.O, Svara.AU))

    val endsInU get() = !nic && (sounds.last() == Svara.U || sounds.last() == Svara.UU)
    /** 3.1.98 पोः: a labial at the end. */
    val endsInPu get() = !nic && sounds.last() in setOf(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA)
    /** अ, and ऋ, just before the last sound. */
    val hasA get() = sounds.getOrNull(sounds.lastIndex - 1) == Svara.A
    /** 3.1.140: ज्वल् to कस्, 965 to 996 of the first class. A root named by its sounds alone (चल्) may be the one of this list. */
    val isJvaladi get() = id?.startsWith("01.") == true && DhatuPatha.all.any { it.id in "01.0965".."01.0996" && it.upadesha == upadesha }
    /** 3.1.135: an इक् just before the last consonant. */
    val isIgupadha get() = sounds.last() is Vyanjana && sounds.getOrNull(sounds.lastIndex - 1) in setOf(Svara.I, Svara.II, Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L, Svara.LL)
    val hasRUpadha get() = sounds.last() is Vyanjana && sounds.getOrNull(sounds.lastIndex - 1) == Svara.R

    val endsInVowelNotR get() = !nic && sounds.last() is Svara && sounds.last() != Svara.R && sounds.last() != Svara.RR

    /** 3.3.103 गुरोश्च हलः: a heavy vowel (1.4.11, 1.4.12) and a consonant at the end. */
    val hasGuruAndHal: Boolean get() {
        if (sounds.last() !is Vyanjana) return false
        val at = sounds.indexOfLast { it is Svara }
        return dev.panini.ashtadhyayi.adhyaya1.pada4.DirghamCaSutra.isGuru(sounds, at)
    }

    private val sounds: List<Varna> = surface.toVarnas()

    fun root(vararg roots: String) = roots.any { bare(it.toVarnas()) == bare(sounds) }

    /** A root taught with a final अ (कथ) is named with or without it. */
    private fun bare(root: List<Varna>) = if (root.last() == Svara.A) root.dropLast(1) else root

    fun endsIn(sound: Varna) = !nic && sounds.last() == sound

    fun up(vararg given: String) = words.upapada in given
    fun says(environment: DerivationalEnvironment) = environment in state.environments

    companion object {
        fun of(state: DerivationState): KrtAsk? {
            val words = state.context.krtWords ?: return null
            val root = state.terms.singleOrNull { it.kind == TermKind.DHATU } ?: return null
            if (state.terms.any { it.kind == TermKind.PRATYAYA && it.upadesha != "णिच्" }) return null
            return KrtAsk(root.sourceDhatuId?.let(DhatuPatha::find).also { if (it == null && state.context.requestedSanadi.isEmpty()) return null }, root.surface, words,
                state.samjnas.any { it.targetId == root.id && it.samjna == Samjna.NIC },
                state.context.requestedMeaning ?: return null, state.context)
        }
    }
}

/**
 * A sūtra of 3.2 or 3.3 that gives a kṛt affix in a sense the speaker states.
 *
 * [general]: it is about every root (3.2.1 अण्, 3.2.135 तृन्, 3.3.19 घञ्, 3.3.117 ल्युट्) and gives way to a sūtra that names its own.
 * [vibhasha]: the general affix stays as the other option. [bars]: the sūtras it keeps away although they too name this root; "*" is every other.
 */
abstract class KrtAffixSutra(
    number: String, text: String, hindi: String,
    val senses: Set<DerivationalMeaning>,
    val affixes: List<String>,
    val general: Boolean = false,
    val vibhasha: Boolean = false,
    val bars: Set<String> = emptySet(),
) : Sutra<DerivationState, DerivationChange>(
    number = number, text = text, hindiExplanation = hindi,
    type = if (vibhasha) SutraType.VIBHASHA else if (general) SutraType.UTSARGA else SutraType.APAVADA,
    chapter = placeOf(number).first().digitToInt(), pada = placeOf(number).split('.')[1].toInt(), optional = vibhasha,
    kramaValue = placeOf(number).split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    priority = if (general) SutraPriority.UTSARGA else SutraPriority.APAVADA,
), DerivationSutra {

    override val source: dev.panini.sutra.runtime.SutraSource? get() = vartikaSource(number, text) ?: super.source

    /** A sūtra about roots says nothing of a stem in सन्, यङ् or क्यच् unless it names one (3.2.166, 3.3.102). */
    protected open val takesSanadi: Boolean get() = general

    /** Whether the general affix stands beside this one. */
    open fun leavesGeneral(ask: KrtAsk): Boolean = vibhasha

    /** The affixes for this root, each a form of its own. */
    open fun affixesFor(ask: KrtAsk): List<String> = affixes

    /** A word the sūtra gives ready-made (निपातन), without its upasargas and upapada worked out: उष्णिह्. */
    open fun readyForm(ask: KrtAsk): String? = null

    /** The words the sūtra gives ready-made, where there are more than one (अमावास्या, अमावस्या). */
    open fun readyForms(ask: KrtAsk): List<String> = listOfNotNull(readyForm(ask))

    /** Whether the sūtra is about this root and these words; the sense is already settled. */
    protected open fun applies(it: KrtAsk): Boolean = true

    /** The form the sūtra tradition gives the upapada, where it is not the plain stem. */
    open fun upapadaForm(ask: KrtAsk): String? = null

    /** The form that the sūtra itself puts in place of the root (वध, घन). */
    open fun rootForm(ask: KrtAsk): String? = null

    /** The same, where the sūtra changes the root before one of its affixes only (स्तम्बघ्न, स्तम्बघन). */
    protected open fun rootForm(ask: KrtAsk, affix: String): String? = rootForm(ask)

    /** Every form the root takes before one affix, where the sūtra leaves a change to choice (गोष्पदपूरम्, गोष्पदप्रम्). */
    open fun rootForms(ask: KrtAsk, affix: String): List<String?> = listOf(rootForm(ask, affix))

    /** Whether the upapada and the word stay two words, by 2.2.20 and 2.2.21: नीचैः कृत्वा, अग्रे भोजम्. */
    open fun staysApart(affix: String): Boolean = affix == "क्त्वा"

    /** The Kāśikā gives the word with its upasarga long by 6.3.122 (नीवार, प्रावार), which that sūtra leaves to usage (बहुलम्). */
    open val longUpasarga: Boolean get() = false

    override fun matches(context: DerivationState): Boolean =
        context.terms.none { it.id == "krt" } && KrtAsk.of(context)?.let { it.meaning in senses && (it.sanadi == null || takesSanadi) && applies(it) } == true

    override val hasAlternatives: Boolean get() = affixes.size > 1

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        KrtAsk.of(state).let { ask -> (ask?.let(::affixesFor) ?: affixes).flatMap { affix -> (ask?.let { rootForms(it, affix) } ?: listOf(null)).map { give(state, affix, ask, it) } } }

    /** The उ of these is spoken only, so it is nasal (1.3.2). */
    private val nasal = mapOf("णमुल्" to "णमुँल्", "कमुल्" to "कमुँल्", "खमुञ्" to "खमुँञ्", "तुमुन्" to "तुमुँन्", "तोसुन्" to "तोसुँन्", "कसुन्" to "कसुँन्")

    /** The root of [state] with [affix] after it. */
    open fun give(state: DerivationState, affix: String, ask: KrtAsk?, form: String? = ask?.let { rootForm(it, affix) }): DerivationChange {
        val root = state.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val shaped = if (form == null) state else state.replaceTermVarnaRange(root.id, 0, root.varnas.size, form.toVarnas(), emptyMap(), number).let { changed ->
            changed.copy(terms = changed.terms.map { if (it.id == root.id) it.copy(upadesha = form) else it })
        }
        // The ट् of ष्ट्रन् is there only because of its ष्, and goes with it (निमित्तापाये नैमित्तिकस्याप्यपायः): दात्र, but दंष्ट्र by 8.4.41.
        val taught = if (affix == "ष्ट्रन्") "ष्त्रन्" else affix
        val term = dev.panini.core.KrtAffix.entries.firstOrNull { it.upadesha == taught && it.pronunciationOnlyVarnaIndices.isNotEmpty() }?.rawTerm("krt", number)
            ?: DerivationTerm("krt", nasal[taught] ?: taught, TermKind.PRATYAYA, upadesha = taught, createdBySutra = number, itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(shaped.addTerm(term).copy(stage = DerivationStage.PRATYAYA_SELECTED), "$number introduces $affix after ${root.surface}.")
    }
}

/** खश्, the kṛt श and the participle affixes of 3.2.124–3.2.133 and 3.3.14: सार्वधातुक by 3.4.113, so the present stem stands before them (जनमेजय, क्रिया, पवमान). */
internal fun DerivationTerm.isShitKrt() = id == "krt" && createdBySutra != "3.3.101" && // इच्छा has no यक् (Kāśikā)
    upadesha in shitKrt

/** The kṛt affixes with श् as their it. */
val shitKrt = setOf("शध्यै", "शध्यैन्", "खश्", "श", "शतृँ", "शानच्", "शानन्", "चानश्")

/** The state when the णिच् of the root has gone by लुक्, with nothing left of what it does to the root: दार, जार. */
internal fun DerivationState.withoutNic() = copy(terms = terms.filterNot { it.matchesAffix(dev.panini.core.SanadiAffix.NIC) }, context = context.copy(requestedSanadi = context.requestedSanadi - "णिच्"))
