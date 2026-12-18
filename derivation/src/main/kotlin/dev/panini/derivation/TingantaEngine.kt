package dev.panini.derivation

import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.TingAffix
import dev.panini.dhatupatha.DhatuPatha

class TingantaEngine(
    private val engine: DerivationEngine = DerivationEngine(dev.panini.ashtadhyayi.Ashtadhyayi.executableSutras),
    private val config: DerivationConfig = DerivationConfig(),
) {

    fun supportsSanadi(dhatu: String, sanadiPratyayas: List<String>, pada: PadaType? = null): Boolean {
        val type = sanadiPratyayas.firstOrNull() ?: return false
        if (type !in setOf("णिच्", "सन्", "यङ्")) return false
        if (type == "सन्") return dhatu in setOf("भू", "पच्", "जि")
        if (type == "यङ्") return dhatu == "भू"
        val entry = runCatching { findDhatu(dhatu, pada) }.getOrNull() ?: return false
        return true
    }

    fun derive(request: TingantaDerivationRequest): DerivationResult = deriveInternal(request, allowExplicitPlan = false)

    /** Executes a caller-selected sanādi plan without advertising it for automatic source-language routing. */
    fun deriveExplicitSanadi(request: TingantaDerivationRequest): DerivationResult {
        require(request.sanadiPratyayas.isNotEmpty()) { "An explicit sanādi derivation requires a sanādi affix." }
        return deriveInternal(request, allowExplicitPlan = true)
    }

    private data class Prepared(val initial: DerivationState, val plan: TingantaFormPlan, val pada: PadaType)

    private fun deriveInternal(request: TingantaDerivationRequest, allowExplicitPlan: Boolean): DerivationResult {
        val (initial, plan, targetPada) = prepare(request, allowExplicitPlan)
        val result = engine.derive(initial, config).apply {
            verifyDerivation("3.4.78", plan.affix.upadesha, plan.requiredSutras, plan.finalStage)
        }
        return if (isAmanta(result)) periphrasticPerfect(result, request, targetPada) else result
    }

    /**
     * Every form the grammar allows for [request], one per combination of optional rules (वा, विभाषा, अन्यतरस्याम्):
     * उवोढ and उवहिथ, ददाथ and ददिथ. The first is the form [derive] gives. The optional sound variants of the
     * tripādī, the doubling of 8.4.46–8.4.47 (चकर्त्थ) and the pausal nasal of 8.4.57 (भवतिँ), are left out unless
     * [phoneticVariants] asks for them; grammars do not list them as separate forms.
     */
    fun deriveAll(request: TingantaDerivationRequest, phoneticVariants: Boolean = false): List<DerivationResult> {
        val (initial, plan, targetPada) = prepare(request, allowExplicitPlan = false)
        val default = derive(request)
        fun plain(result: DerivationResult) = phoneticVariants || result.applications.none { it.sutra in phoneticOptions }
        val alternatives = engine.deriveAll(initial, config).onEach {
            it.verifyDerivation("3.4.78", plan.affix.upadesha, plan.requiredSutras, plan.finalStage)
        // The āmanta word is filtered before it is joined: the joined result records only the joining sandhi.
        }.filter(::plain).flatMap { if (!isAmanta(it)) listOf(it)
            // 3.1.40 कृञ्: the pratyāhāra कृञ् takes in भू and अस् as well as कृ.
            else listOf("कृ", "भू", "अस्").map { auxiliary -> periphrasticPerfect(it, request, targetPada, auxiliary) } }
        return (listOf(default) + alternatives).filter(::plain).distinctBy { it.final.surface }
    }

    /** 2.4.81 आमः has deleted the लिट् after आम्; sandhi may already have joined आम् to the stem (बुभूषाम्). */
    private fun isAmanta(result: DerivationResult) = "2.4.81" in result.final.appliedSutras

    private val phoneticOptions = setOf("8.4.46", "8.4.47", "8.4.57")

    /** The distinct surface forms of [deriveAll]. */
    fun forms(request: TingantaDerivationRequest, phoneticVariants: Boolean = false): List<String> =
        deriveAll(request, phoneticVariants).map { it.final.surface }

    private fun prepare(request: TingantaDerivationRequest, allowExplicitPlan: Boolean): Prepared {
        if (request.prayoga in setOf(Prayoga.KARMANI, Prayoga.BHAVE)) return preparePassive(request)
        require(request.sanadiPratyayas.isEmpty() || supportsSanadi(request.dhatu, request.sanadiPratyayas, request.pada) ||
            (allowExplicitPlan && hasExplicitSanadiPlan(request))) {
            "No complete sanādi derivation plan exists for ${request.dhatu} + ${request.sanadiPratyayas.joinToString(" + ")}."
        }
        val hasYang = "यङ्" in request.sanadiPratyayas
        val dhatu = findDhatu(request.dhatu, request.pada.takeIf { request.sanadiPratyayas.isNotEmpty() && !hasYang }, request.gana)
        val targetPada = if (hasYang) {
            require(request.pada == null || request.pada == PadaType.ATMANEPADA) { "यङ् derives an Ātmanepada stem." }
            PadaType.ATMANEPADA
        } else {
            resolvePada(if ("णिच्" in request.sanadiPratyayas) PadaType.UBHAYAPADA else requireNotNull(dhatu.pada), request.pada)
        }
        val effectiveGana = if (request.sanadiPratyayas.isEmpty()) dhatu.gana else DhatuGana.BHVADI
        val plan = requireNotNull(TingantaFormPlans.find(request.purusha, request.vacana, targetPada, request.lakara, effectiveGana, request.ashis)) {
            "No complete downstream plan exists for ${TingAffix.select(request.purusha, request.vacana, targetPada)?.upadesha}."
        }
        // The resolved lexical pada is grammatical input to pada-conditioned
        // rules even when the caller did not need to disambiguate it explicitly.
        return Prepared(request.copy(pada = targetPada).initialState(dhatu), plan, targetPada)
    }

    /** 1.3.13 भावकर्मणोः: ātmanepada whatever the root's own pada, and यक् whatever its gaṇa. */
    private fun preparePassive(request: TingantaDerivationRequest): Prepared {
        // 3.4.116 लिङाशिषि: the benedictive is ārdhadhātuka, so it takes no यक् (दासीष्ट).
        val sarvadhatuka = request.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG) || request.lakara == Lakara.LING && !request.ashis
        require(request.sanadiPratyayas.all { it == "णिच्" }) { "No passive plan exists for ${request.sanadiPratyayas}." }
        val affix = requireNotNull(TingAffix.select(request.purusha, request.vacana, PadaType.ATMANEPADA))
        val plan = if (sarvadhatuka) TingantaFormPlan(affix, request.lakara, setOf("3.4.78", "3.1.67"),
            if (request.lakara == Lakara.LANG) DerivationStage.IT_PROCESSED else DerivationStage.FINAL)
            else requireNotNull(TingantaFormPlans.find(request.purusha, request.vacana, PadaType.ATMANEPADA, request.lakara,
                DhatuGana.BHVADI, request.ashis)) { "No passive plan exists for ${request.lakara}." }
        val dhatu = findDhatu(request.dhatu, gana = request.gana)
        // 3.1.66 gives a ṇyanta its चिण् form (अकारि); its other लुङ् forms need the चिण्वद्भाव of 6.4.62, which is taught only for plain vowel-final roots.
        require(request.lakara != Lakara.LUNG || affix == TingAffix.TA || request.sanadiPratyayas.isEmpty() && dhatu.gana != DhatuGana.CURADI) {
            "No passive plan exists for the लुङ् of a ṇyanta root outside the third person singular."
        }
        // 2.4.37 and 2.4.43 replace अद् and हन् in लुङ्.
        require(request.lakara != Lakara.LUNG || dhatu.upadesha !in setOf("अदँ", "हनँ")) { "No passive लुङ् plan exists for ${request.dhatu}." }
        return Prepared(request.copy(pada = PadaType.ATMANEPADA).initialState(dhatu), plan, PadaType.ATMANEPADA)
    }

    /**
     * आम् + लिट्: 2.4.81 has deleted the लिट्, leaving the āmanta word (एधाम्). 3.1.40 कृञ्चानुप्रयुज्यते लिटि adds
     * कृ in लिट् with the requested person and number, and 1.3.63 आम्प्रत्ययवत्कृञोऽनुप्रयोगस्य gives it the pada of
     * the main root: एधाम् + चक्रे. The two words are then joined by sandhi (एधाञ्चक्रे). The full derivation of each word
     * stays in the joined result's pada sources.
     */
    private fun periphrasticPerfect(amanta: DerivationResult, request: TingantaDerivationRequest, pada: PadaType,
        auxiliary: String = "कृ"): DerivationResult {
        // 1.3.63 carries the pada over to कृ only; भू and अस् stay parasmaipada (एधाम्बभूव, एधामास).
        // In the passive the लिट् is itself कर्मणि, so every auxiliary takes ātmanepada (1.3.13): कारयाम्बभूवे, कारयामासे.
        val karmani = request.prayoga != dev.panini.core.Prayoga.KARTARI
        val auxiliaryPada = if (auxiliary == "कृ" || karmani) pada else PadaType.PARASMAIPADA
        val anuprayoga = derive(TingantaDerivationRequest(auxiliary, request.vacana, request.purusha, Lakara.LIT,
            pada = auxiliaryPada, prayoga = request.prayoga))
        val sandhi = SandhiEngine(engine)
        return sandhi.join(sandhi.padaFromDerivation(amanta, "amanta"), sandhi.padaFromDerivation(anuprayoga, "anuprayoga"),
            // Each word already has its own accent; the joined phrase is not one word for svara.
            config.copy(computeSvara = false))
    }

    /**
     * A caller who names the sanādi affix may try it on any root: णिच् on भू, कृ, पच्, and सन् or यङ् on any root. The
     * result is still verified like any derivation; only automatic routing keeps to [supportsSanadi].
     */
    private fun hasExplicitSanadiPlan(request: TingantaDerivationRequest): Boolean =
        (request.sanadiPratyayas == listOf("णिच्") && request.dhatu in setOf("भू", "कृ", "पच्")) ||
            request.sanadiPratyayas == listOf("सन्") || request.sanadiPratyayas == listOf("यङ्")

    fun deriveSupportedParadigm(
        dhatu: String,
        pada: PadaType? = null,
        lakara: Lakara = Lakara.LAT,
    ): TingantaParadigm {
        val dhatuEntry = findDhatu(dhatu)
        val targetPada = resolvePada(requireNotNull(dhatuEntry.pada), pada)
        val matchingPlans = TingantaFormPlans.all().filter { plan ->
            val ganas = plan.supportedGanas
            plan.affix.pada == targetPada && plan.lakara == lakara &&
                (ganas == null || dhatuEntry.gana in ganas)
        }
        require(matchingPlans.isNotEmpty()) {
            "No complete $lakara paradigm plan exists for ${dhatuEntry.gana}."
        }
        return TingantaParadigm(
            dhatu = dhatu,
            pada = targetPada,
            forms = matchingPlans.associate { plan ->
                plan.affix to try {
                    derive(TingantaDerivationRequest(dhatu, plan.affix.vacana, plan.affix.purusha, lakara, pada = targetPada))
                } catch (exception: IllegalArgumentException) {
                    throw IllegalArgumentException("Failed to derive ${plan.affix}: ${exception.message}", exception)
                }
            }
        )
    }

    private fun findDhatu(dhatu: String, preferredPada: PadaType? = null, gana: DhatuGana? = null) =
        DhatuPatha.all
            .filter { (gana == null || it.gana == gana) &&
                (it.upadesha == dhatu || it.derivationalSurface == dhatu || it.sourceSurface == dhatu) }
            .let(DhatuPatha::preferRoots)
            .let { matches ->
                matches.firstOrNull { candidate ->
                    preferredPada == null || candidate.pada == preferredPada || candidate.pada == PadaType.UBHAYAPADA
                } ?: matches.firstOrNull()
            }
            ?: throw IllegalArgumentException("Unknown dhatu: $dhatu")

    private fun resolvePada(dhatuPada: PadaType, requestedPada: PadaType?): PadaType {
        require(requestedPada != PadaType.UBHAYAPADA) { "A derivation must select a concrete pada." }
        return when (dhatuPada) {
            PadaType.PARASMAIPADA -> {
                require(requestedPada == null || requestedPada == PadaType.PARASMAIPADA) { "This dhātu is Parasmaipada only." }
                PadaType.PARASMAIPADA
            }
            PadaType.ATMANEPADA -> {
                require(requestedPada == null || requestedPada == PadaType.ATMANEPADA) { "This dhātu is Ātmanepada only." }
                PadaType.ATMANEPADA
            }
            PadaType.UBHAYAPADA -> requestedPada ?: PadaType.PARASMAIPADA
        }
    }
}

/** The executable portion of a verbal paradigm, retaining its rule traces. */
data class TingantaParadigm(
    val dhatu: String,
    val pada: PadaType,
    val forms: Map<TingAffix, DerivationResult>,
) {
    val derivationSurfaces: Map<TingAffix, String>
        get() = forms.mapValues { (_, result) -> result.final.surface }

    val surfaces: Map<TingAffix, String>
        get() = derivationSurfaces

    val coverage: List<TingantaCoverageRow>
        get() = forms.map { (affix, result) ->
            val actual = result.final.surface
            TingantaCoverageRow(
                affix = affix,
                actualSurface = actual,
                appliedSutras = result.applications.map { it.sutra },
                note = "derived",
            )
        }
}

data class TingantaCoverageRow(
    val affix: TingAffix,
    val actualSurface: String,
    val appliedSutras: List<String>,
    val note: String,
)
