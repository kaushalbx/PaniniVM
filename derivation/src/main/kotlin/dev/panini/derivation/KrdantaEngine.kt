package dev.panini.derivation

import dev.panini.shiksha.toDevanagari
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.core.KrtAffix
import dev.panini.core.SanadiAffix
import dev.panini.shiksha.Samjna
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.toVarnas

data class KrdantaDerivationRequest(
    val dhatu: String,
    val samjna: Samjna,
    val upasarga: String? = null,
    val sanadiPratyayas: List<String> = emptyList(),
    /** A requested meaning that rules read (6.1.81 śakyārtha, 6.1.82 tadartha); never inferred. */
    val meaning: DerivationalMeaning? = null,
    /** Senses the speaker states (8.2.49 विजिगीषा, 8.2.58 भोग, and the like); never inferred. */
    val environments: Set<DerivationalEnvironment> = emptySet(),
)

sealed interface KrdantaSourceStem {
    val surface: String

    data class Productive(
        override val surface: String,
        val supportsAStemDeclension: Boolean,
        val derivation: DerivationResult,
    ) : KrdantaSourceStem

    data class Unresolved(
        override val surface: String,
        val reason: Reason,
    ) : KrdantaSourceStem {
        enum class Reason { UNKNOWN_DHATU, UNKNOWN_KRT_AFFIX, INVALID_AFFIX_CONTEXT, INCOMPLETE_DERIVATION }
    }
}

/**
 * Kṛdanta derivation runs every executable sūtra in one engine, as tiṅanta and subanta do: which rule applies is
 * decided by the rules themselves and by vipratiṣedha, not by a fixed sequence of phases. The affix the request
 * names is the one the speaker means (requestedKrt); no other affix of the third book is introduced.
 */
class KrdantaEngine(
    private val engine: DerivationEngine = DerivationEngine(Ashtadhyayi.executableSutras),
) {
    fun deriveSourceStem(
        dhatu: String,
        pratyaya: String,
        sanadiPratyayas: List<String> = emptyList(),
        upasargas: List<String> = emptyList(),
        /** A word before the root that is no upasarga: ईषत् for खल् (3.3.126, ईषत्कर), उखा for क्विप् (3.2.76, उखास्रस्). */
        upapada: String? = null,
        /** A stated sense, such as TACCHILYA for क्विप् (3.2.178, जगत्). */
        meaning: DerivationalMeaning? = null,
    ): KrdantaSourceStem {
        // ल्यप् is the contextual replacement of क्त्वा, not an independently
        // selected suffix. Use the existing 3.4.21 -> 7.1.37 derivation path.
        if (KrtAffix.fromUpadesha(pratyaya) == KrtAffix.LYAP && upasargas.isEmpty()) {
            return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.INVALID_AFFIX_CONTEXT)
        }
        val samjna = sourceAffixSamjna(pratyaya)
        val hasDhatu = DhatuPatha.find(dhatu) != null || DhatuPatha.all.any { it.matchesSurface(dhatu) }
        if (samjna == null) return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.UNKNOWN_KRT_AFFIX)
        if (!hasDhatu) return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.UNKNOWN_DHATU)

        // The upasarga next to the root goes through the derivation (ṇatva 8.4.14, 6.1.91 act there);
        // each outer one then joins the result as a prefix: उद् + आहरण → उदाहरण.
        val inner = upasargas.lastOrNull()
        // 3.3.126 looks at ईषत्, दुस्, सु wherever they stand before the root: सु + प्र + लभ् is सुप्रलम्भ.
        val khalUpapada = samjna == Samjna.KHAL && (upapada == "ईषत्" || upasargas.dropLast(1).any { it in setOf("सु", "दुस्", "दुर्") })
        val result = derive(
            KrdantaDerivationRequest(
                dhatu = dhatu,
                samjna = samjna,
                upasarga = inner,
                sanadiPratyayas = sanadiPratyayas,
                meaning = meaning,
                environments = when {
                    khalUpapada -> setOf(DerivationalEnvironment.KHAL_UPAPADA)
                    samjna == Samjna.KVIP && upapada in setOf("आयत", "कट") -> setOf(DerivationalEnvironment.KVIP_DIRGHA_UPAPADA)
                    else -> emptySet()
                },
            ),
        )
        if (result.final.terms.any { it.matchesAffix(KrtAffix.LYAP) } &&
            result.final.terms.any { it.matchesAffix(SanadiAffix.NIC) } &&
            result.applications.none { it.sutra == "6.4.56" }
        ) {
            // A णिच् neither deleted (6.4.51) nor replaced (6.4.56) is an underived form.
            // Do not advertise mechanical sandhi as a form.
            return KrdantaSourceStem.Unresolved(dhatu, KrdantaSourceStem.Unresolved.Reason.INCOMPLETE_DERIVATION)
        }
        if (samjna == Samjna.KVIP) return KrdantaSourceStem.Productive(
            surface = kvipJoined(upasargas + listOfNotNull(upapada).takeIf { upasargas.isEmpty() }.orEmpty(), result.final, findDhatu(dhatu)),
            supportsAStemDeclension = false, derivation = result)
        val prefixed = upasargas.dropLast(1).foldRight(joinedPrefixes(listOfNotNull(inner), result.final, findDhatu(dhatu))) {
            outer, stem -> SandhiEngine().joinPrefix(upasargaSurface(outer), stem, findDhatu(dhatu))
        }
        return KrdantaSourceStem.Productive(
            // ईषत् and the kṛt word make an upapada compound (2.2.19 उपपदमतिङ्): ईषल्लभ, by 8.4.60 तोर्लि.
            surface = upapada?.let { word -> SandhiEngine().let { it.render(it.joinSamasaMembers(word, prefixed)) } } ?: prefixed,
            supportsAStemDeclension = samjna in setOf(Samjna.KTA, Samjna.GHAN, Samjna.AP, Samjna.LYUT, Samjna.KHAL, Samjna.NANG_PRATYAYA, Samjna.NAN_PRATYAYA),
            derivation = result,
        )
    }

    /**
     * Where the prefix still stands apart from the stem, prefix sandhi applies here: उद् + हृत्य
     * gives उद्धृत्य. A prefix the derivation already merged (6.1.94, 6.1.91) is left as it is.
     */
    private fun joinedPrefixes(upasargas: List<String>, final: DerivationState, dhatu: Dhatu): String {
        val prefix = final.terms.firstOrNull()
        if (upasargas.size != 1 || prefix?.id != "upasarga_1" || final.terms.size < 2) return final.surface
        if (prefix.surface.isEmpty() || !final.surface.startsWith(prefix.surface)) return final.surface
        val rest = final.surface.removePrefix(prefix.surface)
        if (rest.isEmpty()) return final.surface
        return SandhiEngine().joinPrefix(prefix.surface, rest, dhatu)
    }

    /**
     * The words before a क्विप् stem joined to it. The stem is no pada, so it is joined as it stands before a vowel ending (विद्युतौ,
     * उखास्रसौ), and the ending is taken off. 6.3.116 नहिवृतिवृषिव्यधिरुचिसहितनिषु क्वौ lengthens the vowel before these roots: नीवृत्, परीतत्.
     */
    private fun kvipJoined(before: List<String>, final: DerivationState, dhatu: Dhatu): String {
        val stem = final.terms.filter { it.id != "upasarga_1" }.joinToString("") { it.surface }.let { it.toVarnas().toDevanagari() }
        val ending = dev.panini.shiksha.Svara.AU
        val consonantal = stem.toVarnas().last() is dev.panini.shiksha.Vyanjana
        val open = if (consonantal) (stem.toVarnas() + ending).toDevanagari() else stem
        val joined = before.withIndex().toList().foldRight(open) { (index, word), right ->
            val left = upasargaSurface(word)
            val plain = if (dev.panini.core.Upasarga.fromUpadesha(word) != null) SandhiEngine().joinPrefix(left, right, dhatu)
                else SandhiEngine().let { it.render(it.joinSamasaMembers(left, right)) }
            // The join keeps the word's sounds before a consonant, so its last vowel is still where it was: परि + नह् → परीणह्.
            val at = left.toVarnas().lastIndex
            val sounds = plain.toVarnas()
            val long = shortVowels[sounds.getOrNull(at)]
            if (index == before.lastIndex && long != null && dhatu.upadesha in dirghaBeforeKvi && left.toVarnas().last() == sounds[at])
                (sounds.take(at) + long + sounds.drop(at + 1)).toDevanagari() else plain
        }
        return if (consonantal) joined.toVarnas().dropLast(1).toDevanagari() else joined
    }

    private val shortVowels = mapOf<dev.panini.shiksha.Varna, dev.panini.shiksha.Varna>(dev.panini.shiksha.Svara.A to dev.panini.shiksha.Svara.AA, dev.panini.shiksha.Svara.I to dev.panini.shiksha.Svara.II,
        dev.panini.shiksha.Svara.U to dev.panini.shiksha.Svara.UU, dev.panini.shiksha.Svara.R to dev.panini.shiksha.Svara.RR)
    private val dirghaBeforeKvi = setOf("णहँ", "वृतुँ", "वृषुँ", "व्यधँ", "रुचँ", "षहँ", "तनुँ")

    /** आङ्'s ङ् is an it (1.3.3 हलन्त्यम्, 1.3.9 तस्य लोपः); the term keeps आङ् as its upadeśa, as 6.1.95 reads it. */
    private fun upasargaSurface(upadesha: String): String =
        if (dev.panini.core.Upasarga.fromUpadesha(upadesha) == dev.panini.core.Upasarga.ANG) "आ" else upadesha

    private fun sourceAffixSamjna(pratyaya: String): Samjna? = when (KrtAffix.fromUpadesha(pratyaya)) {
        KrtAffix.KTA -> Samjna.KTA
        KrtAffix.KTAVATU -> Samjna.KTAVATU
        KrtAffix.KTVA, KrtAffix.LYAP -> Samjna.KTVA
        KrtAffix.TUMUN -> Samjna.TUMUN
        KrtAffix.TAVYAT -> Samjna.TAVYA
        KrtAffix.ANIYAR -> Samjna.ANIYAR
        KrtAffix.NYAT -> Samjna.NYAT
        KrtAffix.YAT -> Samjna.YAT
        KrtAffix.NVUL -> Samjna.NVUL
        KrtAffix.TRC -> Samjna.TRC
        KrtAffix.GHAN -> Samjna.GHAN
        KrtAffix.AP -> Samjna.AP
        KrtAffix.KTIN -> Samjna.KTIN
        KrtAffix.LYUT -> Samjna.LYUT
        KrtAffix.IK -> Samjna.IK_PRATYAYA
        KrtAffix.KVIP -> Samjna.KVIP
        KrtAffix.KVASU -> Samjna.KVASU
        KrtAffix.KHAL -> Samjna.KHAL
        KrtAffix.NANG -> Samjna.NANG_PRATYAYA
        KrtAffix.NAN -> Samjna.NAN_PRATYAYA
        else -> null
    }

    /**
     * Every optional branch of the iṭ, aṅga and final-consonant stages (7.2.56, 6.4.18, 8.2.33): क्रमित्वा, क्रान्त्वा,
     * क्रन्त्वा; मूढ, मुग्ध.
     */
    fun deriveAll(request: KrdantaDerivationRequest): List<DerivationResult> =
        derive(request, branching = true)

    fun derive(request: KrdantaDerivationRequest): DerivationResult = derive(request, branching = false).single()

    private fun derive(request: KrdantaDerivationRequest, branching: Boolean): List<DerivationResult> {
        require(request.sanadiPratyayas.all { SanadiAffix.fromUpadesha(it) == SanadiAffix.NIC }) {
            "Unsupported sanādi pratyaya in kṛdanta derivation: ${request.sanadiPratyayas.joinToString()}"
        }
        require(request.sanadiPratyayas.distinct().size == request.sanadiPratyayas.size) {
            "A sanādi affix may be introduced only once in one kṛdanta request."
        }
        val entry = findDhatu(request.dhatu)
        val initial = buildInitialState(request, entry)
        val selection = canonicalSelectionSutra(request)
        require(selection.matches(initial)) {
            "Canonical sutra ${selection.sutra} cannot select ${request.samjna} for ${request.dhatu}."
        }
        val bootstrap = buildList {
            if (request.sanadiPratyayas.any { SanadiAffix.fromUpadesha(it) == SanadiAffix.NIC }) {
                add(canonicalSutra("3.1.26"))
                // स्थापयित्वा, ध्यापयित्वा: the root takes its augment before णिच् (6.1.45, 7.3.36, 7.3.37).
                add(canonicalSutra("6.1.45")); add(canonicalSutra("7.3.36")); add(canonicalSutra("7.3.37"))
            }
            add(selection)
            if (request.samjna == Samjna.KVIP) {
                add(canonicalSutra("vartika:3.2.178:dve")); add(canonicalSutra("vartika:3.2.178:dirgha"))
            }
            if (request.samjna == Samjna.KTA || request.samjna == Samjna.KTAVATU) {
                add(canonicalSutra("1.1.26"))
            }
            if (request.samjna == Samjna.KTVA && !request.upasarga.isNullOrBlank()) {
                add(canonicalSutra("7.1.37"))
                add(canonicalSutra("6.1.71"))
            }
        }
        return run(initial, bootstrap, branching)
    }

    /**
     * The requested affix is introduced by its own sūtra (with 1.1.26, 7.1.37 where they belong); the engine then runs
     * to a fixed point. Optional rules branch only when every form is asked for; the doubling and nasal options of
     * 8.4.46, 8.4.47 and 8.4.57 are spelling variants and are left out.
     */
    private fun run(initial: DerivationState, bootstrap: List<DerivationSutra>, branching: Boolean): List<DerivationResult> {
        var state = initial
        val applications = mutableListOf<DerivationApplication>()
        bootstrap.forEach { sutra ->
            if (!sutra.matches(state)) return@forEach
            val change = sutra.apply(state)
            require(change.applied && change.state != state) { "Bootstrap sūtra ${sutra.sutra} did not perform an operation." }
            applications += DerivationApplication(sutra.sutra, sutra.role, sutra.action, sutra.scope, sutra.renderTrace(),
                state, change.state, change.explanation)
            state = change.state.recordAppliedSutra(sutra.sutra, sutra.advancesTripadiFrontier && change.advancesTripadiFrontier)
        }
        val meant = applications.flatMap { it.delta.addedTerms }.filter { it.kind == TermKind.PRATYAYA }.map { it.upadesha }.toSet()
        state = state.copy(context = state.context.copy(requestedKrt = meant))
        val config = DerivationConfig(validateFinalItProcessing = false)
        val kvip = initial.samjnas.any { it.samjna == Samjna.KVIP }
        val results = if (branching) engine.deriveAll(state, config).filter { result ->
            result.applications.none { it.sutra in phoneticOptions }
        } else listOf(engine.derive(state, config))
        return results.map { if (kvip) beforeTripadi(it) else it }.map { result ->
            val final = result.final.copy(stage = DerivationStage.FINAL).requireCompleteItProcessing()
            DerivationResult(initial, final, applications + result.applications, result.events, svaraResult = result.svaraResult)
        }.distinctBy { it.final.surface to it.applications.map(DerivationApplication::sutra) }
    }

    /**
     * A क्विप् stem is no pada yet, and nothing stands after it: युज्, विश्, प्राश्, as युजौ and विशौ show. The word-final changes of the
     * tripādī (युक्, विट्) come only with its सुप्, so the stem is taken before them.
     */
    private fun beforeTripadi(result: DerivationResult): DerivationResult {
        val at = result.applications.indexOfFirst { application -> listOf("8.2.", "8.3.", "8.4.").any(application.sutra::startsWith) }
        return if (at < 0) result else result.copy(final = result.applications[at].before, applications = result.applications.take(at))
    }

    private val phoneticOptions = setOf("8.4.46", "8.4.47", "8.4.57")

    private fun canonicalSelectionSutra(request: KrdantaDerivationRequest): DerivationSutra = canonicalSutra(when (request.samjna) {
        Samjna.KTVA -> "3.4.21"
        Samjna.TUMUN -> "3.3.158"
        Samjna.TAVYA, Samjna.ANIYAR -> "3.1.96"
        Samjna.NYAT -> "3.1.124"
        Samjna.YAT -> "3.1.97"
        Samjna.KTA, Samjna.KTAVATU -> "3.2.102"
        Samjna.NVUL, Samjna.TRC -> "3.1.133"
        Samjna.GHAN -> "3.3.18"
        // अप्: 3.3.58 for the roots it names (ग्रह → ग्रह), otherwise 3.3.57 for ॠ- and उवर्ण-final roots (भू → भव).
        Samjna.AP -> if (canonicalSutra("3.3.58").matches(buildInitialState(request, findDhatu(request.dhatu)))) "3.3.58" else "3.3.57"
        Samjna.KTIN -> "3.3.94"
        Samjna.LYUT -> "3.3.115"
        Samjna.KA -> "3.1.135"
        Samjna.NAMUL -> "3.4.22"
        Samjna.KHAL -> "3.3.126"
        Samjna.IK_PRATYAYA -> "vartika:3.3.108:ik-shtipau"
        // 3.2.178 is for a stated habit; otherwise any root takes क्विप् by 3.2.76.
        Samjna.KVIP -> if (request.meaning == DerivationalMeaning.TACCHILYA) "3.2.178" else "3.2.76"
        Samjna.NANG_PRATYAYA -> "3.3.90"
        Samjna.NAN_PRATYAYA -> "3.3.91"
        Samjna.KVASU -> "3.2.107"
        else -> error("Unsupported Kṛdanta request: ${request.samjna}")
    })

    private fun canonicalSutra(number: String) = Ashtadhyayi.requireExecutable(number)

    /** A Dhātupāṭha id such as 04.0067 names one root exactly; a surface may name several. */
    private fun findDhatu(dhatu: String): Dhatu {
        DhatuPatha.find(dhatu)?.let { return it }
        val candidates = DhatuPatha.preferRoots(DhatuPatha.all.filter { it.matchesSurface(dhatu) })
        return candidates.firstOrNull { it.preferredForSourceDerivation }
            ?: candidates.firstOrNull { it.derivationalSurface.removeSuffix("्") == dhatu.removeSuffix("्") }
            ?: candidates.firstOrNull()
            ?: throw IllegalArgumentException("Unknown dhātu in kṛdanta derivation: $dhatu")
    }

    private fun Dhatu.matchesSurface(value: String): Boolean {
        val normalized = value.removeSuffix("्")
        return sequenceOf(upadesha, derivationalSurface, sourceSurface).any {
            it == value || it.removeSuffix("्") == normalized
        }
    }

    private fun buildInitialState(request: KrdantaDerivationRequest, entry: Dhatu): DerivationState {
        val terms = mutableListOf<DerivationTerm>()
        val samjnas = mutableSetOf<SamjnaAssignment>()
        request.upasarga?.takeIf(String::isNotBlank)?.let { value ->
            val term = DerivationTerm("upasarga_1", upasargaSurface(value), TermKind.PRATIPADIKA, upadesha = value)
            terms += term
            samjnas += SamjnaAssignment(term.id, Samjna.UPASARGA)
        }
        // The selected lexicon entry supplies the marker-free derivational root;
        // source upadeśas such as चिञ् must not retain their it letters here.
        val lexicalSurface = entry.derivationalSurface
        // An adanta curādi upadeśa (कथ, गण) keeps its final अ, which 6.4.48 deletes before णिच्.
        val adanta = entry.gana == dev.panini.core.DhatuGana.CURADI &&
            entry.upadesha.toVarnas().lastOrNull() == dev.panini.shiksha.Svara.A
        val surface = if (!adanta && lexicalSurface.lastOrNull()?.let(Varnamala::isConsonant) == true) "$lexicalSurface्" else lexicalSurface
        val dhatu = DerivationTerm("dhatu_1", surface, TermKind.DHATU, upadesha = surface, itStatus = entry.itStatus, gana = entry.gana, blocksNicGuna = entry.blocksNicGuna,
            sourceDhatuId = entry.id, sourceDhatuKrama = entry.krama)
        terms += dhatu
        samjnas += SamjnaAssignment(dhatu.id, Samjna.DHATU)
        samjnas += SamjnaAssignment(dhatu.id, request.samjna)
        if (request.sanadiPratyayas.any { SanadiAffix.fromUpadesha(it) == SanadiAffix.NIC }) {
            samjnas += SamjnaAssignment(dhatu.id, Samjna.NIC)
        }
        return DerivationState(
            terms = terms,
            samjnas = samjnas,
            activeAdhikaras = setOf("3.1.91", "6.4.1"),
            stage = DerivationStage.INITIAL,
            context = DerivationalContext(environments = setOf(DerivationalEnvironment.ARDHADHATUKA) + request.environments, requestedMeaning = request.meaning,
                // क्वसु stands for लिट् (3.2.107), so the root is doubled as before लिट् (6.1.8).
                rupa = if (request.samjna == Samjna.KVASU) dev.panini.derivation.Rupa(lakara = dev.panini.core.Lakara.LIT) else dev.panini.derivation.Rupa()),
        )
    }
}
