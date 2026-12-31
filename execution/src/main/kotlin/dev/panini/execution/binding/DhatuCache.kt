package dev.panini.execution.binding

import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.vyakaranam.ast.DhatuPrakriti
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.lexicalGanaConstraint
import dev.panini.vyakaranam.ast.hasContradictorySanadiVikarana

/** Stable lexical identities for dhātus that carry language-level syntax. */
internal enum class CanonicalDhatuIdentity(val dhatupathaId: String) {
    AS("02.0060"),
    BHU("01.9904"),
    CHI("05.0005"),
    VRJ("02.0022"),
    MUDR("10.0510"),
    YUJ("07.0007"),
    GAN("10.0391"),
    BHAJ("01.1153"),
    DA("03.0010"),
    KRU("08.0010"),
    GRAH("09.0071"),
    HR("01.1046"),
    KSHIP("06.0005"),
    STHA("01.9901"),
    RAM("01.0989"),
    ;

    companion object {
        private val byDhatupathaId = entries.associateBy(CanonicalDhatuIdentity::dhatupathaId)

        internal fun from(dhatu: Dhatu?): CanonicalDhatuIdentity? =
            dhatu?.id?.let(byDhatupathaId::get)
    }
}

/**
 * Centralized dhātu lookup caches and surface/root resolution helpers.
 * Built lazily once from [DhatuPatha]; no hardcoded stem→root table needed.
 */
internal object DhatuCache {

    /** Maps upadesha → Dhatu for fast फल history lookups. */
    internal val upadeshaDhatuCache: Map<String, Dhatu> by lazy {
        DhatuPatha.all.associateBy { it.upadesha }
    }

    /**
     * Multi-keyed index: maps dhātu id, upadesha, sourceSurface, derivationalSurface,
     * all normalised variants, and all surfaceAliases → canonical Dhatu.
     * Only dhatus that carry at least one operation are indexed.
     */
    private val dhatuCacheMap: Map<String, Dhatu> by lazy {
        val map = mutableMapOf<String, Dhatu>()
        DhatuPatha.all.forEach { dhatu ->
            if (dhatu.operations.isNotEmpty()) {
                map[dhatu.id] = dhatu
                map[dhatu.upadesha] = dhatu
                map[dhatu.sourceSurface] = dhatu
                map[dhatu.derivationalSurface] = dhatu
                map[dhatu.upadesha.normalizeDhatuSurface()] = dhatu
                map[dhatu.sourceSurface.normalizeDhatuSurface()] = dhatu
                map[dhatu.derivationalSurface.normalizeDhatuSurface()] = dhatu
                dhatu.surfaceAliases.forEach { alias ->
                    map[alias] = dhatu
                    map[alias.normalizeDhatuSurface()] = dhatu
                }
            }
        }
        map
    }

    /** Source derivations accept roots, not inflected or nominal surface aliases. */
    private val sourceRootCache: Map<String, List<Dhatu>> by lazy {
        DhatuPatha.all.filter { it.operations.isNotEmpty() }.flatMap { dhatu ->
            listOf(dhatu.upadesha, dhatu.sourceSurface, dhatu.derivationalSurface)
                .flatMap { root -> listOf(root, root.normalizeDhatuSurface()) }
                .distinct().map { root -> root to dhatu }
        }.groupBy({ it.first }, { it.second })
    }

    /** Exact upadeśas can identify grammatical roots without VM operations. */
    private val lexicalUpadeshas: Map<String, List<Dhatu>> by lazy {
        DhatuPatha.all.groupBy { it.upadesha }.mapValues { (_, entries) -> entries.distinctBy { it.id } }
    }

    /**
     * Data-driven root index: maps every known dhātu surface form, alias, and
     * operation stem to the canonical root string used for फल resolution.
     * Built once from DhatuPatha; no hardcoded stem→root table needed.
     */
    private val stemToRootCache: Map<String, String> by lazy {
        val map = mutableMapOf<String, String>()
        DhatuPatha.all.forEach { dhatu ->
            val root = dhatu.upadesha.trimEnd('ँ', '्', 'ि', 'र', 'ञ')
            // Index all known surface representations
            sequenceOf(
                dhatu.upadesha,
                dhatu.sourceSurface,
                dhatu.derivationalSurface,
            ).plus(dhatu.surfaceAliases).forEach { surface ->
                if (surface.isNotEmpty()) {
                    map[surface] = root
                    map[surface.normalizeDhatuSurface()] = root
                    // Also index with common prefix/suffix stripped (mirrors getActionRoot cleaning)
                    val cleaned = ActionStemNormalizer.normalize(surface)
                    if (cleaned.isNotEmpty()) map[cleaned] = root
                }
            }
            // Index every operation name so kridanta-derived nouns resolve correctly
            dhatu.operations.forEach { op ->
                val opCleaned = ActionStemNormalizer.normalize(op.name)
                if (opCleaned.isNotEmpty()) {
                    map[op.name] = root
                    map[opCleaned] = root
                }
            }
        }
        map
    }

    /** Strips trailing halanta and chandrabindu anusvaras that appear in upadesha forms. */
    private fun String.normalizeDhatuSurface(): String = trimEnd('्', 'ँ')

    /** Returns the [Dhatu] for [key], or null if not found. */
    internal operator fun get(key: String): Dhatu? = dhatuCacheMap[key]

    /**
     * Resolves the dhātu referred to by [tinganta].
     * Tries exact match first, then a normalised surface match.
     */
    internal fun resolve(tinganta: TingantaPada): Dhatu? = lexical(tinganta) ?: dev.panini.execution.NamadhatuVerbs.root(tinganta.dhatu.mulaDhatu, tinganta.dhatu.sanadiPratyayas)

    private fun lexical(tinganta: TingantaPada): Dhatu? {
        dev.panini.dhatupatha.DhatuPathaRegistration.ensureRegistered()
        if (tinganta.hasContradictorySanadiVikarana()) return null
        // A stem with क्यङ् is a root by 3.1.32, not an entry of the Dhātupāṭha (§4.2).
        dev.panini.execution.DenominativeConversion.root(tinganta.dhatu.mulaDhatu, tinganta.dhatu.sanadiPratyayas)?.let { return it }
        dev.panini.execution.KandvadiVerbs.root(tinganta.dhatu.mulaDhatu, tinganta.dhatu.sanadiPratyayas)?.let { return it }
        // पुत्रीयति: क्यच् and its like follow a noun only (3.1.8–3.1.13), whatever root is spelled the same.
        if (tinganta.dhatu.sanadiPratyayas.singleOrNull() in nominal) return dev.panini.execution.NamadhatuVerbs.root(tinganta.dhatu.mulaDhatu, tinganta.dhatu.sanadiPratyayas)
        val text = tinganta.dhatu.mulaDhatu
        val requiredGana = tinganta.lexicalGanaConstraint()
        if (requiredGana != null) {
            // A written vikaraṇa is one the form keeps. शप् deleted by 2.4.72 (adādi) or replaced by ślu by 2.4.75
            // (juhotyādi) is not written, so a written शप् names bhvādi: सृ + शप् is अनुसरति, not juhotyādi ससर्ति.
            val candidates = DhatuPatha.writtenAs(text).filter { it.gana == requiredGana }
            // A gaṇapāṭha row and its executable specialization may share one
            // lexical identity. Explicit vikaraṇa resolves the gaṇa; execution
            // then prefers the single operation-bearing entry within that gaṇa.
            return candidates.filter { it.operations.isNotEmpty() }.singleOrNull()
                ?: candidates.singleOrNull()
        }
        // प्रेषयति: to send is to make go, so इष् with प्र and णिच् is the one गतौ (4.22) and not the one of wishing.
        // Written इषँ it is that root in any case, for the one of wishing is इषुँ.
        if ((text == "इष्" && "प्र" in tinganta.upasargas || text == "इषँ") && tinganta.dhatu.sanadiPratyayas == listOf("णिच्"))
            DhatuPatha.writtenAs(text).firstOrNull { it.id == "04.0022" }?.let { return it }
        // निषीदति: to sit, which both roots षदॢँ mean with नि; the one of the तुदादि list is the one listed as taking no object.
        if (text in setOf("षदॢँ", "सद्") && "नि" in tinganta.upasargas && tinganta.dhatu.sanadiPratyayas.isEmpty())
            DhatuPatha.writtenAs(text).firstOrNull { it.id == "06.0163" }?.let { return it }
        val source = resolveSource(text)
        // वेत्ति: the entry the machine works with (विदँ विचारणे) takes the other pada, so a homonym that takes the written one is meant.
        if (source != null && !tinganta.isKarmani && tinganta.upasargas.isEmpty() && tinganta.dhatu.sanadiPratyayas.isEmpty() && tinganta.priorAction == null &&
            source.pada != null && source.pada != dev.panini.core.PadaType.UBHAYAPADA && tinganta.ting.affix?.pada.let { it != null && it != source.pada })
            defaultVikaranaRoot(tinganta, text)?.let { return it }
        return source ?: tinganta.priorAction?.let { resolve(it.dhatu) } ?: defaultVikaranaRoot(tinganta, text)
    }

    /**
     * A homonym written with no vikaraṇa takes the general शप् of 3.1.68, so its bhvādi entry, among those
     * compatible with the written pada. It stays unresolved if that entry is absent or if the homonyms differ in
     * karmatva, because then the choice would change the analysis: दुह् is दोग्धि, not bhvādi दोहति.
     */
    private fun defaultVikaranaRoot(tinganta: TingantaPada, text: String): Dhatu? {
        val pada = tinganta.ting.affix?.pada
        val active = !tinganta.isKarmani && tinganta.dhatu.sanadiAffixes.isEmpty()
        val candidates = DhatuPatha.writtenAs(text)
            // A curādi root requires ṇic (3.1.25), so a form without it cannot be curādi.
            .filter { it.gana != dev.panini.core.DhatuGana.CURADI || tinganta.dhatu.sanadiAffixes.isNotEmpty() }
            // पराजयते: the upasarga may give the root another pada than its own (1.3.19).
            .filter { !active || pada == null || it.pada == dev.panini.core.PadaType.UBHAYAPADA || it.pada == pada ||
                dev.panini.analysis.UpasargaPadaNiyamas.of(tinganta.upasargaIdentities, it.upadesha).any { niyama -> niyama.pada == pada } }
        // शास्ति: the written pada leaves one adādi entry (ātmanepada आङः शासुँ इच्छायाम् drops out). 2.4.72 deletes its शप्,
        // so no vikaraṇa could be written and the form already names its gaṇa.
        candidates.singleOrNull()?.takeIf { it.gana == dev.panini.core.DhatuGana.ADADI }?.let { return it }
        // भनक्ति, आप्नोति: with the चुरादि homonym gone only one root is left, and no vikaraṇa is needed to tell it.
        candidates.singleOrNull()?.takeIf { tinganta.dhatu.sanadiAffixes.isEmpty() }?.let { return it }
        // क्षालयति, लालयति: the चुरादि root, or a causative of its akarmaka भ्वादि homonym. In both the nominative is the kartā and the
        // accusative the karman (1.4.52), so the root whose own णिच् it is stands for both.
        if (tinganta.dhatu.sanadiPratyayas == listOf("णिच्") && candidates.size == 2 && candidates.all { it.operations.isEmpty() }) {
            val own = candidates.singleOrNull { it.gana == dev.panini.core.DhatuGana.CURADI && it.karmatva == dev.panini.shiksha.Karmatva.SAKARMAKA }
            if (own != null && candidates.any { it.gana == dev.panini.core.DhatuGana.BHVADI && it.karmatva == dev.panini.shiksha.Karmatva.AKARMAKA }) return own
        }
        // वारयति: with णिच् and no भ्वादि homonym, the चुरादि root, whose णिच् is its own (3.1.25).
        if (tinganta.dhatu.sanadiPratyayas == listOf("णिच्") && candidates.none { it.gana == dev.panini.core.DhatuGana.BHVADI })
            candidates.singleOrNull { it.gana == dev.panini.core.DhatuGana.CURADI }?.let { return it }
        // मिमीते: माङ् माने of two gaṇas is one root as far as the sentence goes.
        if (candidates.isNotEmpty() && candidates.map { it.upadesha to it.karmatva }.distinct().size == 1) return candidates.minBy { it.id }
        // Repeated listings of one upadeśa in one gaṇa (जि) are one root for this choice.
        val oneRoot = candidates.all { it.gana == dev.panini.core.DhatuGana.BHVADI } && candidates.map { it.upadesha }.distinct().size == 1
        // कर्षति ploughs and draws, and as a two-object root it takes the object कृषति takes too; दुह् is the other way round.
        val covers = candidates.none { it.karmatva == dev.panini.shiksha.Karmatva.AKARMAKA } &&
            candidates.any { it.gana == dev.panini.core.DhatuGana.BHVADI && it.karmatva == dev.panini.shiksha.Karmatva.DVIKARMAKA } &&
            candidates.none { it.gana != dev.panini.core.DhatuGana.BHVADI && it.karmatva == dev.panini.shiksha.Karmatva.DVIKARMAKA }
        if (!oneRoot && !covers && candidates.map { it.karmatva }.distinct().size != 1) return null
        return candidates.filter { it.gana == dev.panini.core.DhatuGana.BHVADI }
            .minWithOrNull(compareBy({ it.karmatva == dev.panini.shiksha.Karmatva.AKARMAKA }, { it.krama }))
    }

    private val nominal = setOf("क्यच्", "काम्यच्", "क्यङ्", "क्यष्", "णिङ्", "क्विप्")

    /** Resolves a non-finite derivation through the same canonical lexicon. */
    internal fun resolve(prakriti: DhatuPrakriti): Dhatu? {
        dev.panini.dhatupatha.DhatuPathaRegistration.ensureRegistered()
        dev.panini.execution.KandvadiVerbs.root(prakriti.mulaDhatu, prakriti.sanadiPratyayas)?.let { return it }
        if (prakriti.sanadiPratyayas.singleOrNull() in nominal) return dev.panini.execution.NamadhatuVerbs.root(prakriti.mulaDhatu, prakriti.sanadiPratyayas)
        return resolveSource(prakriti.mulaDhatu) ?: DhatuPatha.writtenAs(prakriti.mulaDhatu)
            // कुपितवती, विकीर्य: as for a finite verb, no चुरादि root without णिच् (3.1.25), and homonyms that all take an object read alike.
            .filter { it.gana != dev.panini.core.DhatuGana.CURADI || prakriti.sanadiAffixes.isNotEmpty() }.let { found ->
                if (found.any { it.operations.isNotEmpty() }) null else found.singleOrNull()
                    ?: found.takeIf { it.isNotEmpty() && it.none { root -> root.karmatva == dev.panini.shiksha.Karmatva.AKARMAKA } }?.minBy { it.id }
            }
    }

    private fun resolveSource(text: String): Dhatu? {
        val executable = sourceCandidates(text)
        // Preserve collisions in the executable index. An exact non-executable
        // upadeśa is a lexical fallback, not an operation-selection tiebreaker.
        if (executable.isNotEmpty()) return executable.singleOrNull()
        lexicalUpadeshas[text]?.singleOrNull()?.let { return it }
        // गम् names गमॢँ when the Dhātupāṭha has one such root; homonyms stay unresolved.
        val written = DhatuPatha.writtenAs(text).filter { it.sourceSurface == text || it.derivationalSurface == text }.distinctBy { it.id }
        // जन् names जनीँ: the Dhātupāṭha marks which homonym a bare surface means.
        return written.singleOrNull() ?: written.singleOrNull { it.preferredForSourceDerivation }
    }

    private fun sourceCandidates(text: String): List<Dhatu> =
        (sourceRootCache[text] ?: sourceRootCache[text.normalizeDhatuSurface()]).orEmpty()
            .distinctBy { it.id }

    /**
     * Returns the canonical root string for an action [stem] (e.g. an operation name
     * or pratipadika base), suitable for matching against previous dhātu results.
     */
    internal fun getActionRoot(stem: String): String {
        val clean = ActionStemNormalizer.normalize(stem)
        return stemToRootCache[stem]
            ?: stemToRootCache[clean]
            ?: stemToRootCache[clean.normalizeDhatuSurface()]
            ?: clean
    }

    /**
     * Returns the canonical root string for a dhātu [upadesha],
     * stripping anubandhas before falling back to the cache.
     */
    internal fun getDhatuRoot(upadesha: String): String {
        val clean = upadesha.trimEnd('ँ', '्', 'ि', 'र', 'ञ')
        return stemToRootCache[upadesha]
            ?: stemToRootCache[clean]
            ?: clean
    }
}


internal fun TingantaPada.canonicalDhatuIdentity(): CanonicalDhatuIdentity? =
    CanonicalDhatuIdentity.from(DhatuCache.resolve(this))

internal fun DhatuPrakriti.canonicalDhatuIdentity(): CanonicalDhatuIdentity? =
    CanonicalDhatuIdentity.from(DhatuCache.resolve(this))

internal fun Dhatu.canonicalDhatuIdentity(): CanonicalDhatuIdentity? =
    CanonicalDhatuIdentity.from(this)
