package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.ABHYASA_ORIGIN
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** The स् a ṣatva rule turns into ष्: the term and the index of the sound in it. */
internal data class SaSite(val termId: String, val index: Int)

private val kuVarnas: Set<Varna> = setOf(Vyanjana.KA, Vyanjana.KHA, Vyanjana.GA, Vyanjana.GHA, Vyanjana.NGA)

/**
 * 8.3.57 इण्कोः with 8.3.58 नुम्विसर्जनीयशर्व्यवायेऽपि: the last sound of [term] that can cause ṣatva is an इण् or a
 * कु sound, with a visarga, an anusvāra or a sibilant allowed between.
 */
internal fun inKuNimitta(term: DerivationTerm): Boolean {
    val sound = term.varnas.lastOrNull {
        it != Ayogavaha.VISARGA && it != Ayogavaha.ANUSVARA && it !in setOf(Vyanjana.SA, Vyanjana.SSA, Vyanjana.SHA)
    } ?: return false
    return Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IN, sound) || sound in kuVarnas
}

internal fun DerivationTerm.rootUpadesha(): String? = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }

internal fun DerivationState.isUpasarga(term: DerivationTerm) =
    samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA }

internal fun DerivationState.nextSoundedTerm(index: Int): DerivationTerm? =
    terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }

internal fun DerivationState.previousTerm(term: DerivationTerm): DerivationTerm? =
    terms.indexOfFirst { it.id == term.id }.takeIf { it > 0 }?.let { at -> terms.subList(0, at).lastOrNull { it.varnas.isNotEmpty() } }

/** How many leading sounds of [term] belong to its abhyāsa, as the derivation recorded them. */
internal fun DerivationTerm.abhyasaLength(): Int =
    if (completedPadaOrigins.size != varnas.size) 0 else completedPadaOrigins.takeWhile { ABHYASA_ORIGIN in it }.size

/** The sounds of this term from [from] on begin with the sounds of [text]. */
internal fun DerivationTerm.beginsWith(text: String, from: Int = 0): Boolean =
    text.toVarnas().let { varnas.drop(from).take(it.size) == it }

/** The text of [term] from sound [index] on. */
internal fun DerivationTerm.textFrom(index: Int): String = varnas.drop(index).toDevanagari()

/**
 * A word-initial स् after a prior word. [left] judges the prior word (the upasarga, or the pūrvapada of a compound),
 * [right] the following word's text. With [compound] a pūrvapada boundary counts, with [upasarga] an upasarga does.
 */
internal fun DerivationState.padadiSa(
    left: (DerivationTerm) -> Boolean, right: (String) -> Boolean,
    compound: Boolean = true, upasarga: Boolean = false,
): SaSite? = (0 until terms.lastIndex).firstNotNullOfOrNull { i ->
    val prior = terms[i].takeIf { it.varnas.isNotEmpty() } ?: return@firstNotNullOfOrNull null
    val next = nextSoundedTerm(i) ?: return@firstNotNullOfOrNull null
    val joined = (compound && DerivationalEnvironment.SAMASA_PURVAPADA in context.environments) ||
        (upasarga && isUpasarga(prior))
    if (!joined || next.varnas.first() != Vyanjana.SA) return@firstNotNullOfOrNull null
    if (!left(prior) || !right(next.surface)) return@firstNotNullOfOrNull null
    SaSite(next.id, 0)
}

/** The prior word is one of [names], as given or as it now stands. */
internal fun named(vararg names: String): (DerivationTerm) -> Boolean = { it.upadesha in names || it.surface in names }

internal fun startsWithAny(vararg starts: String): (String) -> Boolean = { text -> starts.any { text.startsWith(it) } }

/**
 * The स् of a root after an upasarga in [prefixes] (any इण्/कु-final upasarga when null). With [throughAt] the स् may
 * stand after the अट् augment. Returns the verb and the index of its स्.
 */
internal fun DerivationState.upasargaRootSa(
    roots: Set<String>, prefixes: Set<String>? = null, throughAt: Boolean = false,
): SaSite? = (0 until terms.lastIndex).firstNotNullOfOrNull { i ->
    val prefix = terms[i]
    val verb = terms[i + 1]
    if (!isUpasarga(prefix) || verb.rootUpadesha() !in roots) return@firstNotNullOfOrNull null
    if (prefixes != null && prefix.upadesha !in prefixes) return@firstNotNullOfOrNull null
    if (prefixes == null && !inKuNimitta(prefix)) return@firstNotNullOfOrNull null
    when {
        verb.varnas.firstOrNull() == Vyanjana.SA -> SaSite(verb.id, 0)
        throughAt && verb.varnas.take(2) == listOf(Svara.A, Vyanjana.SA) -> SaSite(verb.id, 1)
        else -> null
    }
}

/**
 * A ṣatva sūtra of 8.3.55–8.3.119: it turns the स् at [site] into ष्, with the other outcome kept when the sūtra
 * is optional. A स् that a prohibition of 8.3.110–8.3.118 holds for is left alone.
 */
internal abstract class ShatvaSutra(
    number: String, text: String, hindiExplanation: String, kramaValue: Int,
    vibhasha: Boolean = false, priority: dev.panini.sutra.SutraPriority = dev.panini.sutra.SutraPriority.NORMAL,
    blocks: Set<String> = emptySet(),
) : Sutra<DerivationState, DerivationChange>(
    number = number,
    text = text,
    hindiExplanation = hindiExplanation,
    type = if (vibhasha) SutraType.VIBHASHA else SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = kramaValue,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    priority = priority,
    blocks = blocks,
), DerivationSutra {
    abstract fun site(state: DerivationState): SaSite?

    override val hasAlternatives: Boolean get() = type == SutraType.VIBHASHA

    private fun open(state: DerivationState): SaSite? = site(state)?.takeIf { (id, index) ->
        val term = state.terms.firstOrNull { it.id == id } ?: return@takeIf false
        term.varnas.getOrNull(index) == Vyanjana.SA && number !in term.establishedBySutras &&
            !state.shatvaForbidden(term, index)
    }

    override fun matches(context: DerivationState) = open(context) != null
    override fun apply(context: DerivationState): DerivationChange = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (id, index) = requireNotNull(open(state))
        val shatva = DerivationChange(state.replaceTermVarna(id, index, listOf(Vyanjana.SSA), sutra),
            "$number: the स् becomes ष्.")
        if (type != SutraType.VIBHASHA) return listOf(shatva)
        return listOf(shatva, DerivationChange(state.retainTermVarna(id, index, Vyanjana.SA, sutra),
            "$number: the स् stays (the other option)."))
    }
}

/**
 * A prohibition of 8.3.110–8.3.118: where it [forbids] the ṣatva of a स् that stands after a ṣatva cause, the स्
 * is kept, and the derivation records which sūtra kept it.
 */
internal abstract class ShatvaPratishedhaSutra(
    number: String, text: String, hindiExplanation: String, kramaValue: Int,
) : Sutra<DerivationState, DerivationChange>(
    number = number,
    text = text,
    hindiExplanation = hindiExplanation,
    type = SutraType.NISHEDHA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = kramaValue,
    role = SutraRole.Vidhi,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    /** This prohibition holds for the स् at [index] of [term]. */
    abstract fun forbids(state: DerivationState, term: DerivationTerm, index: Int): Boolean

    private fun site(state: DerivationState): SaSite? = state.terms.firstNotNullOfOrNull { term ->
        if (number in term.establishedBySutras) return@firstNotNullOfOrNull null
        term.varnas.indices.firstOrNull { term.varnas[it] == Vyanjana.SA && forbids(state, term, it) }?.let { SaSite(term.id, it) }
    }

    override fun matches(context: DerivationState) = site(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(site(context))
        return DerivationChange(context.retainTermVarna(id, index, Vyanjana.SA, sutra), "$number: the स् does not become ष्.")
    }
}

internal val shatvaPratishedhas: List<ShatvaPratishedhaSutra> by lazy {
    listOf(StautinyorevaShanyabhyasatSutra, SahSvidisvadisahinamCaSutra, PariskandahPracyabharateshuSutra,
        NaRaparaSrpiSrjiSprshiSprhiSavanadinamSutra, SatPadadyohSutra, SicoYangiSutra, SedhaterGatauSutra,
        PratistabdhaNistabdhauCaSutra, SodhahSutra, StambhuSivuSahamCangiSutra, SunotehSyasanohSutra,
        SadishvanjohParasyaLitiSutra)
}

/** One of the prohibitions 8.3.110–8.3.118 holds for the स् at [index] of [term]. */
internal fun DerivationState.shatvaForbidden(term: DerivationTerm, index: Int): Boolean =
    shatvaPratishedhas.any { it.forbids(this, term, index) }

/** The verb [term] follows an upasarga, and its root is one of [roots]. */
internal fun DerivationState.upasargaVerb(term: DerivationTerm, roots: Set<String>, prefixes: Set<String>? = null): Boolean {
    if (term.rootUpadesha() !in roots) return false
    val prefix = previousTerm(term) ?: return false
    return isUpasarga(prefix) && (prefixes == null || prefix.upadesha in prefixes)
}
