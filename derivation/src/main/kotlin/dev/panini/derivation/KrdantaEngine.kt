package dev.panini.derivation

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
        val result = derive(
            KrdantaDerivationRequest(
                dhatu = dhatu,
                samjna = samjna,
                upasarga = inner,
                sanadiPratyayas = sanadiPratyayas,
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
        return KrdantaSourceStem.Productive(
            surface = upasargas.dropLast(1).foldRight(joinedPrefixes(listOfNotNull(inner), result.final, findDhatu(dhatu))) {
                outer, stem -> SandhiEngine().joinPrefix(upasargaSurface(outer), stem, findDhatu(dhatu))
            },
            supportsAStemDeclension = samjna in setOf(Samjna.KTA, Samjna.GHAN, Samjna.AP, Samjna.LYUT, Samjna.KHAL),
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
        val results = if (branching) engine.deriveAll(state, config).filter { result ->
            result.applications.none { it.sutra in phoneticOptions }
        } else listOf(engine.derive(state, config))
        return results.map { result ->
            val final = result.final.copy(stage = DerivationStage.FINAL).requireCompleteItProcessing()
            DerivationResult(initial, final, applications + result.applications, result.events, svaraResult = result.svaraResult)
        }.distinctBy { it.final.surface to it.applications.map(DerivationApplication::sutra) }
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
        Samjna.KVIP -> "3.2.178"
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
