package dev.panini.derivation

import dev.panini.ganapatha.KandvadiRoots
import dev.panini.analysis.PadaRuleContext
import dev.panini.ashtadhyayi.adhyaya1.pada3.PadaNiyama
import dev.panini.ashtadhyayi.adhyaya3.pada1.*
import dev.panini.core.DhatuGana
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.core.Prayoga
import dev.panini.core.TingAffix
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.toVarnas

class TingantaEngine(
    private val engine: DerivationEngine = DerivationEngine(dev.panini.ashtadhyayi.Ashtadhyayi.executableSutras),
    private val config: DerivationConfig = DerivationConfig(),
) {

    fun supportsSanadi(dhatu: String, sanadiPratyayas: List<String>, pada: PadaType? = null): Boolean {
        val type = sanadiPratyayas.firstOrNull() ?: return false
        if (type !in setOf("णिच्", "सन्", "यङ्")) return false
        if (type == "सन्" || type == "यङ्") return reduplicable(dhatu, type)
        val entry = runCatching { findDhatu(dhatu, pada) }.getOrNull() ?: return false
        return true
    }

    fun derive(request: TingantaDerivationRequest): DerivationResult =
        vedicNipatana(request)?.first() ?: denominative(request)?.first() ?: deriveInternal(request, allowExplicitPlan = false)

    /**
     * A noun made a root by 3.1.8–3.1.21: the stem takes its affix and becomes a root by 3.1.32 (सङ्ख्याय, शब्दाय by 7.4.25), then that root is
     * conjugated like any root, in the pada its affix gives (1.3.12, 1.3.74): सङ्ख्यायताम्, श्येनायते, नमस्यति. The two phases keep their applications in order.
     */
    private fun denominative(asked: TingantaDerivationRequest): List<DerivationResult>? {
        // पुत्रीययति, शब्दाययति: the root made of the noun takes णिच् like any other (3.1.26).
        val causative = asked.sanadiPratyayas.size == 2 && asked.sanadiPratyayas.last() == "णिच्" && asked.sanadiPratyayas.first() in KrdantaEngine.nominalSanadi
        val request = if (causative) asked.copy(sanadiPratyayas = asked.sanadiPratyayas.take(1)) else asked
        // 3.1.8: a longing for something for oneself: पुत्रीयति.
        val kyac = request.nama == null && request.sanadiPratyayas in listOf(listOf("क्यच्"), listOf("क्यच्", "सन्")) // पुत्रीयति, पुपुत्रीयिषति
        val meaning = request.nama ?: DerivationalMeaning.ACARA.takeIf { request.sanadiPratyayas == listOf("क्यङ्") || request.sanadiPratyayas == listOf("क्विप्") }
            // 3.1.13: क्यष् is said of nothing but becoming: लोहितायते.
            ?: DerivationalMeaning.BHAVA.takeIf { request.sanadiPratyayas == listOf("क्यष्") }
        // 3.1.9: the same wish, with काम्यच्: पुत्रकाम्यति.
        val kamyac = request.nama == null && request.sanadiPratyayas == listOf("काम्यच्")
        // The vārttika on 3.1.11: अवगल्भते, अश्वति.
        val kvip = request.nama == null && request.sanadiPratyayas == listOf("क्विप्")
        // 3.1.27: असूयति, कण्डूयते.
        if (request.nama == null && request.sanadiPratyayas == listOf(KandvadiRoots.YAK)) {
            val listed = requireNotNull(KandvadiRoots.find(request.dhatu)) { "${request.dhatu} is no root of the कण्ड्वादि gaṇa (3.1.27)." }
            val pada = if (listed.takesBothPadas) PadaType.UBHAYAPADA else if (listed.isAtmanepadin) PadaType.ATMANEPADA else PadaType.PARASMAIPADA
            return conjugated(request, KrdantaEngine().denominative(listed.upadesha.removeSuffix("ञ्").removeSuffix("ङ्"), KandvadiRoots.YAK, request.environments), pada)
        }
        if (meaning == null && !kyac && !kamyac) return null
        val stemState = DerivationState(listOf(DerivationTerm("stem", request.dhatu, TermKind.PRATIPADIKA)),
            samjnas = if (kyac) setOf(SamjnaAssignment("stem", dev.panini.shiksha.Samjna.KYAC)) else emptySet(),
            context = DerivationalContext(requestedMeaning = meaning, requestedSanadi = if (kamyac) setOf("काम्यच्") else if (kvip) setOf("क्विप्") else emptySet(), environments = request.environments + (if (request.chandas) setOf(DerivationalEnvironment.CHANDAS) else emptySet())))
        // पयायते or पयस्यते: every stem that the options of the noun give.
        return engine.deriveAll(stemState, config).filter { result -> result.applications.none { it.sutra in phoneticOptions } }
            .distinctBy { it.final.surface }.flatMap { conjugated(request, it, if (kyac || kamyac) PadaType.PARASMAIPADA else if (kvip) dev.panini.ashtadhyayi.vartika.adhyaya3.pada1.AcareKvipVartika.pada(request.dhatu) else if ("3.1.25" in it.final.appliedSutras) PadaType.UBHAYAPADA else PadaType.ATMANEPADA, causative) }
    }

    /** The verb of [request] from the root that [stem] has become. */
    private fun conjugated(request: TingantaDerivationRequest, stem: DerivationResult, own: PadaType, causative: Boolean = false): List<DerivationResult> {
        val rule = namadhatus.firstOrNull { it.sutra in stem.final.appliedSutras }
        require(rule != null || request.nama == null || stem.final.appliedSutras.any { it in setOf("3.1.11", "3.1.12", "3.1.13", "3.1.18", "3.1.25") }) { "No sūtra of 3.1.8–3.1.21 makes a verb of ${request.dhatu} in this sense." }
        // The णि of a noun stands apart from the root, as after any root: मुण्ड्यते (6.4.51), अमुमुण्डत् (3.1.48), मुण्डयाञ्चकार (3.1.35).
        val ofNi = rule?.affix in setOf("णिच्", "णिङ्") || "3.1.25" in stem.final.appliedSutras
        val root = stem.final.terms.joinToString("") { it.surface }
        val pada = resolvePada(if (request.prayoga != Prayoga.KARTARI) PadaType.ATMANEPADA else if (causative) PadaType.UBHAYAPADA else rule?.pada(request.dhatu) ?: own, request.pada, request.isVedic)
        val verb = TingantaDerivationRequest(root, request.vacana, request.purusha, request.lakara, pada = pada, prayoga = request.prayoga, ashis = request.ashis,
            gana = dev.panini.core.DhatuGana.BHVADI, sanadiPratyayas = request.sanadiPratyayas.filter { it == "सन्" },
            environments = if ("सन्" in request.sanadiPratyayas) setOf(DerivationalEnvironment.NAMADHATU) else emptySet()).initialState().let { state ->
                // A root of more than one vowel is seṭ (7.2.10): पुत्रीयिष्यति, असूयिता.
                state.copy(terms = state.terms.flatMap { if (ofNi && it.kind == TermKind.DHATU) NamadhatuStems.terms(stem.final) else listOf(it) }.map { if (it.kind == TermKind.DHATU) it.copy(itStatus = dev.panini.shiksha.ItStatus.SET) else it }, samjnas = if (causative) state.samjnas + SamjnaAssignment(state.terms.first { it.kind == TermKind.DHATU }.id, dev.panini.shiksha.Samjna.NIC) else state.samjnas) }.copy(appliedSutras = stem.final.appliedSutras.filter { it < "8.2" }) // The new root is a new beginning: what the Tripādī did to the stem hides nothing now.
        val caused = if (causative) madeCausative(verb) else emptyList()
        return engine.deriveAll(caused.lastOrNull()?.after ?: verb, config).filter { result -> result.applications.none { it.sutra in phoneticOptions } }
            .flatMap { if (isAmanta(it)) periphrasticPerfects(it, request, pada) else listOf(it) }
            .map { DerivationResult(stem.initial, it.final.copy(appliedSutras = stem.final.appliedSutras + caused.map { rule -> rule.sutra } + it.applications.map { rule -> rule.sutra }), stem.applications + caused + it.applications, stem.events + it.events) }
    }

    /** पुत्रीय + णिच् → पुत्रीय् + इ, before the lakāra comes: the णिच् of 3.1.26 without its its (1.3.7, 1.3.3), and the अ lost before it (6.4.48). */
    private fun madeCausative(verb: DerivationState): List<DerivationApplication> {
        fun step(rule: DerivationSutra, from: DerivationState, to: (DerivationState) -> DerivationState) = rule.apply(from).let { change ->
            DerivationApplication(rule.sutra, rule.role, rule.action, rule.scope, rule.renderTrace(), from, to(change.state).copy(stage = verb.stage).recordAppliedSutra(rule.sutra, false), change.explanation) }
        val added = step(dev.panini.ashtadhyayi.adhyaya3.pada1.HetumatiCaSutra, verb) { state -> state.copy(terms = state.terms.map { if (it.upadesha != "णिच्") it else
            it.copy(id = "nic", surface = "इ", itMarkers = setOf(dev.panini.core.ItMarker.NIT, dev.panini.core.ItMarker.C), itProcessingPhase = ItProcessingPhase.PROCESSED) }, activeAdhikaras = state.activeAdhikaras + "6.4.1") }
        val lopa = dev.panini.ashtadhyayi.adhyaya6.pada4.AtoLopahSutra
        return listOf(added) + if (lopa.matches(added.after)) listOf(step(lopa, added.after) { it }) else emptyList()
    }

    private val namadhatus by lazy { dev.panini.ashtadhyayi.Ashtadhyayi.registry.sutras.filterIsInstance<dev.panini.ashtadhyayi.NamadhatuSutra>() }

    /** 7.4.65: the Vedic यङ्लुक् verb forms that are given ready-made (दाधर्ति, बोभूतु, तेतिक्ते, अलर्षि). */
    private fun vedicNipatana(request: TingantaDerivationRequest): List<DerivationResult>? {
        if (!request.chandas || !request.yangLuk || request.sanadiPratyayas != listOf("यङ्")) return null
        val rule = dev.panini.ashtadhyayi.adhyaya7.pada4.DadhartiDardhartiSutra
        val root = findDhatu(request.dhatu, gana = request.gana).upadesha
        val affixes = PadaType.entries.filter { request.pada == null || it == request.pada }
            .mapNotNull { TingAffix.select(request.purusha, request.vacana, it)?.upadesha }
        val stated = rule.words.firstOrNull { it.root == root && it.upasarga == null && it.lakara == request.lakara && it.affix in affixes } ?: return null
        val initial = rule.initial(stated)
        return rule.applyAll(initial).map { change ->
            DerivationResult(initial, change.state.recordAppliedSutra(rule.sutra, false), listOf(DerivationApplication(rule.sutra, rule.role,
                rule.action, rule.scope, rule.renderTrace(), initial, change.state, change.explanation)), emptyList())
        }
    }

    /** Executes a caller-selected sanādi plan without advertising it for automatic source-language routing. */
    fun deriveExplicitSanadi(request: TingantaDerivationRequest): DerivationResult {
        require(request.sanadiPratyayas.isNotEmpty()) { "An explicit sanādi derivation requires a sanādi affix." }
        return deriveInternal(request, allowExplicitPlan = true)
    }

    private data class Prepared(val initial: DerivationState, val plan: TingantaFormPlan, val pada: PadaType)

    private fun deriveInternal(request: TingantaDerivationRequest, allowExplicitPlan: Boolean): DerivationResult {
        val (initial, plan, targetPada) = prepare(request, allowExplicitPlan)
        val result = engine.derive(initial, config).apply {
            // 2.4.81 has taken away the लिट् of an āmanta word, with or without its tiṅ.
            if (!isAmanta(this)) verifyDerivation("3.4.78", plan.affix.upadesha, plan.requiredFor(this), plan.finalStage)
        }
        return if (isAmanta(result)) periphrasticPerfects(result, request, targetPada).first() else result
    }

    /**
     * Every form the grammar allows for [request], one per combination of optional rules (वा, विभाषा, अन्यतरस्याम्):
     * उवोढ and उवहिथ, ददाथ and ददिथ. The first is the form [derive] gives. The optional sound variants of the
     * tripādī, the doubling of 8.4.46–8.4.47 (चकर्त्थ) and the pausal nasal of 8.4.57 (भवतिँ), are left out unless
     * [phoneticVariants] asks for them; grammars do not list them as separate forms.
     */
    fun deriveAll(request: TingantaDerivationRequest, phoneticVariants: Boolean = false): List<DerivationResult> {
        vedicNipatana(request)?.let { return it }
        denominative(request)?.let { return it }
        val (initial, plan, targetPada) = prepare(request, allowExplicitPlan = false)
        // The first of the alternatives is the form [derive] gives; it is derived by itself only for a recorded derivation.
        val default = if (DerivationRecorder.isRecording) listOf(derive(request)) else emptyList()
        fun plain(result: DerivationResult) = phoneticVariants || result.applications.none { it.sutra in phoneticOptions }
        val alternatives = engine.deriveAll(initial, config).onEach {
            if (!isAmanta(it)) it.verifyDerivation("3.4.78", plan.affix.upadesha, plan.requiredFor(it), plan.finalStage)
        // The āmanta word is filtered before it is joined: the joined result records only the joining sandhi.
        }.filter(::plain).flatMap { if (!isAmanta(it)) listOf(it)
            // 3.1.40 कृञ्: the pratyāhāra कृञ् takes in भू and अस् as well as कृ.
            // 3.1.41 names कृ alone, in लोट्: विदाङ्कुर्वन्तु.
            else if (request.lakara != Lakara.LIT) periphrasticPerfects(it, request, targetPada)
            else listOf("कृ", "भू", "अस्").flatMap { auxiliary -> periphrasticPerfects(it, request, targetPada, auxiliary) } }
        // 3.1.86: beside the ārdhadhātuka blessing the Veda has one with अङ्: शकेयम्.
        val ang = if (request.chandas && request.ashis && LingyashishyangSutra.names(initial.terms.first().sourceDhatuId.orEmpty()))
            deriveAll(request.copy(ashis = false, environments = request.environments + DerivationalEnvironment.ASHIR_ANG), phoneticVariants) else emptyList()
        val withoutNic = ang + if (takesOptionalNic(request)) runCatching { deriveAll(request.copy(withoutSvarthaNic = true), phoneticVariants) }.getOrDefault(emptyList()) else emptyList()
        return (default + alternatives).filter(::plain).distinctBy { it.final.surface }.let { forms ->
            (forms + withoutNic).distinctBy { it.final.surface } }
    }

    /**
     * The gaṇasūtras of the चुरादि gaṇa, आस्वदः सकर्मकात् (after ग्रस्, 10.0279) and आधृषाद्वा (after युज्, 10.0338), let the
     * roots up to स्वद् (10.0337) — when transitive — and up to धृष् (10.0388) go without their svārthika णिच्.
     */
    private fun takesOptionalNic(request: TingantaDerivationRequest): Boolean {
        if (request.withoutSvarthaNic || request.sanadiPratyayas !in listOf(emptyList(), listOf("सन्")) || request.yangLuk) return false
        val root = runCatching { findDhatu(request.dhatu, request.pada, request.gana, sanadi = false) }.getOrNull() ?: return false
        if (root.gana != DhatuGana.CURADI || !root.id.startsWith("10.")) return false
        val n = root.id.substring(3).toIntOrNull() ?: return false
        val allowed = n in 279..337 && root.karmatva == dev.panini.shiksha.Karmatva.SAKARMAKA || n in 338..388
        return allowed && (request.prayoga != Prayoga.KARTARI || request.pada == null || request.pada == PadaType.PARASMAIPADA || plainPada(root) == PadaType.UBHAYAPADA)
    }

    /**
     * Without णिच् the root's own markers give its pada (1.3.12, 1.3.72): ञित् वृञ् and धूञ् take both, as do the
     * svaritet अर्द, वद and मृष of the Dhātupāṭha (its accent marks are not in this data); the rest take the parasmaipada.
     */
    private fun plainPada(root: dev.panini.dhatupatha.Dhatu): PadaType =
        if (root.upadesha.endsWith("ञ्") || root.id in setOf("10.0365", "10.0379", "10.0387")) PadaType.UBHAYAPADA else PadaType.PARASMAIPADA

    /** 3.1.70 gives some roots another vikaraṇa than their gaṇa's: त्रसति, त्रुट्यति. */
    private fun TingantaFormPlan.requiredFor(result: DerivationResult): Set<String> =
        if (result.final.appliedSutras.any { it == "3.1.70" || it == "3.1.71" || it == "3.1.82" }) requiredSutras - setOf("3.1.69", "3.1.77", "3.1.81")
        else if ("3.1.86" in result.final.appliedSutras) setOf("3.4.78")
        else if ("3.1.72" in result.final.appliedSutras || "3.4.117" in result.final.appliedSutras) setOf("3.4.78")
        // गा + शप् is गा, which does not end in अ: अगाताम्, अगात.
        else if (result.final.allEffectiveTerms.any { it.sourceDhatuId == "01.1101" } && result.final.effectiveContext.requestedSanadi.isEmpty()) requiredSutras - setOf("7.2.81", "7.1.3")
        // 3.4.97 and 3.4.98 are said with the वा of 3.4.96: भवाति beside भवात्.
        else if (result.final.effectiveContext.rupa.lakara == dev.panini.core.Lakara.LET) requiredSutras - setOf("3.4.97", "3.4.98")
        // 2.4.73, 2.4.76: in the Veda शप् stays or goes freely.
        else if (DerivationalEnvironment.CHANDAS in result.final.context.environments) requiredSutras - setOf("2.4.72", "2.4.75", "6.1.10", "6.1.4") else requiredSutras

    /** 2.4.81 आमः has deleted the लिट् after आम्; sandhi may already have joined आम् to the stem (बुभूषाम्). */
    private fun isAmanta(result: DerivationResult) = result.final.appliedSutras.any { it == "2.4.81" || it == "3.1.41" || it == "3.1.42" }

    private val phoneticOptions = setOf("8.4.46", "8.4.47", "8.4.57")

    /** The distinct surface forms of [deriveAll]. */
    fun forms(request: TingantaDerivationRequest, phoneticVariants: Boolean = false): List<String> =
        deriveAll(request, phoneticVariants).map { it.final.surface }

    private fun prepare(asked: TingantaDerivationRequest, allowExplicitPlan: Boolean): Prepared {
        val request = withSvarthaNicBeforeSan(withSvarthaNic(asked))
        if (request.prayoga in setOf(Prayoga.KARMANI, Prayoga.BHAVE)) return preparePassive(request)
        if (DerivationalEnvironment.KARMAKARTR in request.environments || DerivationalEnvironment.TAPAH_KARMAN in request.environments) reflexive(request)?.let { return it }
        requireYangSense(request)
        require(request.sanadiPratyayas.isEmpty() || supportsSanadi(request.dhatu, request.sanadiPratyayas, request.pada) ||
            (allowExplicitPlan && hasExplicitSanadiPlan(request))) {
            "No complete sanādi derivation plan exists for ${request.dhatu} + ${request.sanadiPratyayas.joinToString(" + ")}."
        }
        if (request.yangLuk) return prepareYangLuk(request)
        val hasYang = "यङ्" in request.sanadiPratyayas
        val dhatu = findDhatu(request.dhatu,
            // A causative takes both padas whatever its root has (1.3.74), so the pada asked for does not choose the root.
            request.pada.takeIf { !hasYang && !("णिच्" in request.sanadiPratyayas && request.gana == null) }, request.gana, sanadi = request.sanadiPratyayas.isNotEmpty())
        val targetPada = if (hasYang) {
            require(request.pada == null || request.pada == PadaType.ATMANEPADA) { "यङ् derives an Ātmanepada stem." }
            PadaType.ATMANEPADA
        } else {
            resolvePada(lakaraPada(dhatu, request), request.pada, request.isVedic)
        }
        // विच्छ् takes आय (3.1.28), and that stem has शप्, not the श of its gaṇa: विच्छायति.
        val effectiveGana = if (request.sanadiPratyayas.isEmpty() && dhatu.id != "06.0159" && !request.withoutSvarthaNic && DerivationalEnvironment.ASHIR_ANG !in request.environments) dhatu.gana else DhatuGana.BHVADI
        val plan = requireNotNull(TingantaFormPlans.find(request.purusha, request.vacana, targetPada, request.lakara, effectiveGana, request.ashis)) {
            "No complete downstream plan exists for ${TingAffix.select(request.purusha, request.vacana, targetPada)?.upadesha}."
        }
        // The resolved lexical pada is grammatical input to pada-conditioned
        // rules even when the caller did not need to disambiguate it explicitly.
        // 3.1.86 अङ् stands where शप् would, whatever the gaṇa.
        val state = request.copy(pada = targetPada).initialState(dhatu).let { if (DerivationalEnvironment.ASHIR_ANG in request.environments) it.copy(terms = it.terms.map { term -> term.copy(gana = effectiveGana) }) else it }
        return Prepared(state, plan, targetPada)
    }

    /** The सन् of a चुरादि root goes on its णिच् stem (3.1.25, 3.1.32): चुचोरयिषति. */
    private fun withSvarthaNicBeforeSan(request: TingantaDerivationRequest): TingantaDerivationRequest {
        if (request.sanadiPratyayas != listOf("सन्") || request.withoutSvarthaNic) return request
        val root = runCatching { findDhatu(request.dhatu, gana = request.gana) }.getOrNull() ?: return request
        return if (root.gana == DhatuGana.CURADI) request.copy(sanadiPratyayas = listOf("णिच्", "सन्"), gana = DhatuGana.CURADI) else request
    }

    /** 3.1.25: a चुरादि root takes णिच् of itself, and then आम् before लिट् (3.1.35): चोरयाञ्चकार, not चुचोर. */
    private fun withSvarthaNic(request: TingantaDerivationRequest): TingantaDerivationRequest {
        if (request.lakara != Lakara.LIT || request.sanadiPratyayas.isNotEmpty() || request.withoutSvarthaNic) return request
        val root = runCatching { findDhatu(request.dhatu, gana = request.gana) }.getOrNull() ?: return request
        return if (root.gana == DhatuGana.CURADI) request.copy(sanadiPratyayas = listOf("णिच्"), gana = DhatuGana.CURADI) else request
    }

    /**
     * यङ्लुक्: after 2.4.74 the stem is conjugated like an अदादि root (चर्करीतं च in that gaṇa) in parasmaipada (Kāśikā on
     * 7.4.65: अन्यत्र यङ्लुगन्तादात्मनेपदं न भवति). Before लिट् it takes आम्, as a root with an affix does (3.1.35; in mantra नोनाव):
     * लोलवाञ्चकार. In लुट्, लृट्, लृङ् and लुङ् only a seṭ root is taken: whether 7.2.10 still bars इट् after an aniṭ root, the Kāśikā does not say.
     */
    private fun prepareYangLuk(request: TingantaDerivationRequest): Prepared {
        require(request.sanadiPratyayas == listOf("यङ्") && request.lakara != Lakara.LET && request.pada != PadaType.ATMANEPADA) {
            "यङ्लुक् is derived from यङ् alone, in the parasmaipada."
        }
        val dhatu = findDhatu(request.dhatu, gana = request.gana)
        require(request.lakara !in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG, Lakara.LUNG) || dhatu.itStatus == dev.panini.shiksha.ItStatus.SET) {
            "यङ्लुक् before an affix that could take इट् is derived only for seṭ roots; ${request.dhatu} is not one."
        }
        require(request.lakara != Lakara.LUNG || dhatu.derivationalSurface != "भू") { "The लुङ् of बोभू is not settled by the Kāśikā." }
        val plan = requireNotNull(TingantaFormPlans.find(request.purusha, request.vacana, PadaType.PARASMAIPADA, request.lakara, DhatuGana.ADADI, request.ashis))
        val state = request.copy(pada = PadaType.PARASMAIPADA).initialState(dhatu)
        return Prepared(state.copy(terms = state.terms.map { it.copy(gana = DhatuGana.ADADI) },
            samjnas = state.samjnas + SamjnaAssignment(state.terms.first().id, dev.panini.shiksha.Samjna.YAN_LUK)), plan, PadaType.PARASMAIPADA)
    }

    /** 3.1.23 and 3.1.24: of verbs of going, and of लुप् and the others, यङ् is only for a crooked gait and for blame. */
    private fun requireYangSense(request: TingantaDerivationRequest) {
        if ("यङ्" !in request.sanadiPratyayas || DerivationalEnvironment.KRIYA_SAMABHIHARA !in request.environments) return
        val root = findDhatu(request.dhatu, gana = request.gana).derivationalSurface
        require(!NityamKautilyeGatauSutra.names(root) && !LupasadacarajapaSutra.names(root)) { "यङ् after $root does not say that the act is repeated (3.1.23, 3.1.24)." }
    }

    /**
     * 3.1.87: the object told as the agent has यक्, ātmanepada and चिण् as in the passive. दुह्, स्नु, नम् and a root with णिच् have only its ātmanepada (3.1.89), and the
     * eastern teachers give कुष् and रञ्ज् श्यन् with the parasmaipada (3.1.90).
     */
    private fun reflexive(request: TingantaDerivationRequest): Prepared? {
        val dhatu = findDhatu(request.dhatu, gana = request.gana)
        require(dhatu.id != "01.1140" || DerivationalEnvironment.TAPAH_KARMAN in request.environments) { "3.1.88: the agent of तप् is treated as the object only where the object is penance." }
        val sarvadhatuka = request.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG) || request.lakara == Lakara.LING && !request.ashis
        val eastern = request.pada == PadaType.PARASMAIPADA && sarvadhatuka && KushirajohPracamShyanSutra.names(dhatu.id)
        require(eastern || request.pada != PadaType.PARASMAIPADA) { "The agent that is treated as the object takes the ātmanepada (3.1.87)." }
        if (!eastern && !NaDuhasnunamamSutra.names(dhatu.id) && "णिच्" !in request.sanadiPratyayas) return preparePassive(request.copy(prayoga = Prayoga.KARMANI))
        val pada = if (eastern) PadaType.PARASMAIPADA else PadaType.ATMANEPADA
        val gana = if (eastern) DhatuGana.DIVADI else if (request.sanadiPratyayas.isEmpty()) dhatu.gana else DhatuGana.BHVADI
        val plan = requireNotNull(TingantaFormPlans.find(request.purusha, request.vacana, pada, request.lakara, gana, request.ashis))
        return Prepared(request.copy(pada = pada).initialState(dhatu), if (eastern) plan.copy(requiredSutras = setOf("3.4.78", "3.1.90")) else plan, pada)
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
        return Prepared(request.copy(pada = PadaType.ATMANEPADA).initialState(dhatu), plan, PadaType.ATMANEPADA)
    }

    /**
     * आम् + लिट्: 2.4.81 has deleted the लिट्, leaving the āmanta word (एधाम्). 3.1.40 कृञ्चानुप्रयुज्यते लिटि adds
     * कृ in लिट् with the requested person and number, and 1.3.63 आम्प्रत्ययवत्कृञोऽनुप्रयोगस्य gives it the pada of
     * the main root: एधाम् + चक्रे. The two words are then joined by sandhi (एधाञ्चक्रे). The full derivation of each word
     * stays in the joined result's pada sources.
     */
    private fun periphrasticPerfects(amanta: DerivationResult, request: TingantaDerivationRequest, pada: PadaType,
        auxiliary: String = "कृ"): List<DerivationResult> {
        // 1.3.63 carries the pada over to कृ only; भू and अस् stay parasmaipada (एधाम्बभूव, एधामास).
        // In the passive the लिट् is itself कर्मणि, so every auxiliary takes ātmanepada (1.3.13): कारयाम्बभूवे, कारयामासे.
        val karmani = request.prayoga != dev.panini.core.Prayoga.KARTARI
        val kr = findDhatu("कृ", gana = DhatuGana.TANADI)
        val auxiliaryPada = if (karmani) pada else if (auxiliary == "कृ") PadaNiyama.decide(PadaRuleContext(kr, lakara = Lakara.LIT, amPada = pada)).padas.let { it.singleOrNull() ?: pada }
            else PadaType.PARASMAIPADA
        // Its first person has both forms by 7.1.91: चोरयाञ्चकार, चोरयाञ्चकर.
        // The अस् it names is that of the अदादि, not असँ गतिदीप्त्यादानेषु.
        val anuprayogas = deriveAll(TingantaDerivationRequest(if (auxiliary == "अस्") "02.0060" else auxiliary, request.vacana, request.purusha, request.lakara,
            gana = DhatuGana.TANADI.takeIf { auxiliary == "कृ" }, pada = auxiliaryPada, prayoga = request.prayoga, ashis = request.ashis,
            // 3.1.42 अकः, अक्रन्: the सिच् of कृ goes by 2.4.80.
            environments = setOfNotNull(DerivationalEnvironment.ANUPRAYOGA, DerivationalEnvironment.MANTRA.takeIf { request.lakara == Lakara.LUNG })))
        val sandhi = SandhiEngine(engine)
        return anuprayogas.map { anuprayoga -> sandhi.join(sandhi.padaFromDerivation(amanta, "amanta"), sandhi.padaFromDerivation(anuprayoga, "anuprayoga"),
            // Each word already has its own accent; the joined phrase is not one word for svara.
            config.copy(computeSvara = false)) }
    }

    /**
     * A caller who names the sanādi affix may try it on any root: णिच् on भू, कृ, पच्, and सन् or यङ् on any root. The
     * result is still verified like any derivation; only automatic routing keeps to [supportsSanadi].
     */
    private fun hasExplicitSanadiPlan(request: TingantaDerivationRequest): Boolean =
        (request.sanadiPratyayas == listOf("णिच्") && request.dhatu in setOf("भू", "कृ", "पच्")) ||
            (request.sanadiPratyayas.size == 1 && reduplicable(request.dhatu, request.sanadiPratyayas.single()))

    /**
     * सन् and यङ् double the root by 6.1.9, which copies a consonant-initial root. A vowel-initial root doubles its
     * second syllable (6.1.2 अजादेर्द्वितीयस्य), which is modelled where that syllable is made with the सन्'s इट्: a seṭ root
     * (7.2.35, not barred by 7.2.12) or one of 7.2.74 (अटिटिषति, अरिरिषति, ओचिखिषति). Others are refused. यङ् also needs a
     * consonant-initial root of one vowel (3.1.22 धातोरेकाचो हलादेः).
     */
    private fun reduplicable(dhatu: String, affix: String): Boolean {
        val entry = runCatching { findDhatu(dhatu) }.getOrNull() ?: return false
        val varnas = entry.derivationalSurface.toVarnas()
        // अद् is घस् (2.4.37), and इण्, इक्, इङ् are गम् (2.4.47–2.4.48), before सन्: जिघत्सति, जिगमिषति, अधिजिगांसते.
        if (affix == "सन्" && entry.id in setOf("02.0001", "02.9901", "02.0040", "02.0041", "02.0042")) return true
        // आप् is ईप् before सन् (7.4.55); ऊर्णु doubles its नु; अट्, ऋ, अश् and ऊर्णु take यङ् by the vārttika on 3.1.22.
        if (affix == "सन्" && entry.id in setOf("05.0016", "02.0034") || affix == "यङ्" &&
            entry.id in dev.panini.ashtadhyayi.adhyaya3.pada1.DhatorEkayacoHaladerKriyasamabhihareYangSutra.ajadi) return true
        if (varnas.firstOrNull() !is dev.panini.shiksha.Vyanjana) return affix == "सन्" && sanItForVowelInitial(entry, varnas)
        return affix == "सन्" || affix == "यङ्" && varnas.count { it is dev.panini.shiksha.Svara } == 1
    }

    private fun sanItForVowelInitial(entry: dev.panini.dhatupatha.Dhatu, varnas: List<dev.panini.shiksha.Varna>): Boolean {
        if (entry.upadesha in setOf("ऋ", "अन्जूँ", "अशूँ")) return true // 7.2.74
        // उङ्, ईङ् (ऊषिषते, ईषिषते), अक्षूँ with इट् or without (अचिक्षिषति, अचिक्षति), and ऋक्षि (ऋचिक्षयिषति).
        if (entry.id in setOf("01.1102", "04.0038", "01.0742", "05.0038")) return true
        val uk = setOf(dev.panini.shiksha.Svara.U, dev.panini.shiksha.Svara.UU, dev.panini.shiksha.Svara.R,
            dev.panini.shiksha.Svara.RR, dev.panini.shiksha.Svara.L)
        return entry.itStatus == dev.panini.shiksha.ItStatus.SET && varnas.last() !in uk && varnas.last() is dev.panini.shiksha.Vyanjana
    }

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

    private fun findDhatu(dhatu: String, preferredPada: PadaType? = null, gana: DhatuGana? = null, sanadi: Boolean = true) =
        DhatuPatha.all
            .filter { (gana == null || it.gana == gana) &&
                // A Dhātupāṭha number names one root where the form is shared: 04.0122 प्लुष्, not 04.0009.
                (it.id == dhatu || it.upadesha == dhatu || it.derivationalSurface == dhatu || it.sourceSurface == dhatu) }
            .let(DhatuPatha::preferRoots)
            // With a sanādi affix and no gaṇa named, a चुरादि root, which has its own णिच्, comes last: घटयति is the causative of घट् of भ्वादि.
            .let { matches -> if (sanadi && gana == null) matches.sortedBy { it.gana == DhatuGana.CURADI } else matches }
            .let { matches ->
                // Two entries of one gaṇa may differ only in their pada (शुभँ, शासुँ); an entry of another gaṇa is another root.
                matches.firstOrNull { candidate -> (sanadi || candidate.gana == matches.first().gana) &&
                    (preferredPada == null || candidate.pada == preferredPada || candidate.pada == PadaType.UBHAYAPADA)
                } ?: matches.firstOrNull()
            }
            ?: throw IllegalArgumentException("Unknown dhatu: $dhatu")

    /**
     * The pada of [dhatu] with its upasargas, affixes, lakāra and stated senses, as the rules of 1.3.12–1.3.93 give it ([PadaNiyama]).
     * Where they allow both, the one asked for is taken, and without a request the one the root is marked with.
     */
    private fun lakaraPada(dhatu: dev.panini.dhatupatha.Dhatu, request: TingantaDerivationRequest): PadaType {
        val own = requireNotNull(dhatu.pada)
        val allowed = PadaNiyama.decide(PadaRuleContext(dhatu, request.upasargas.map(dev.panini.core.Upasarga::fromUpadesha), request.lakara,
            request.ashis, request.sanadiPratyayas, request.prayoga, request.environments, markedPada(dhatu, own, request))).padas
        return allowed.singleOrNull() ?: if (request.pada == null && own == PadaType.ATMANEPADA && "णिच्" !in request.sanadiPratyayas) own else PadaType.UBHAYAPADA
    }

    /** What the marks of the root say, or of what stands for it. */
    private fun markedPada(dhatu: dev.panini.dhatupatha.Dhatu, own: PadaType, request: TingantaDerivationRequest): PadaType {
        val ardhadhatuka = request.lakara in setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG)
        return when {
            request.withoutSvarthaNic -> plainPada(dhatu)
            // The Dhātupāṭha entry says both of ज्ञा because of 1.3.76; its marks give it the parasmaipada.
            dhatu.id == "09.0043" -> PadaType.PARASMAIPADA
            // 3.1.28: with आय the parasmaipada only (पनायति); without it पन् and पण् keep their ātmanepada.
            dhatu.id == "01.0508" && request.sanadiPratyayas.isEmpty() || dhatu.id == "01.0507" && DerivationalEnvironment.STUTI in request.environments ->
                if (!ardhadhatuka && request.lakara != Lakara.LUNG && !request.ashis) PadaType.PARASMAIPADA else PadaType.UBHAYAPADA
            // 2.4.54: ख्याञ् for चक्षिङ् has an इत् ञ् (आख्यास्यति, आख्यास्यते).
            dhatu.id == "02.0007" && (ardhadhatuka || request.lakara == Lakara.LUNG) -> PadaType.UBHAYAPADA
            // 7.4.74 ससूवेति निगमे teaches the parasmaipada with it.
            dhatu.id == "02.0025" && request.chandas && request.lakara == Lakara.LIT -> PadaType.UBHAYAPADA
            else -> own
        }
    }

    private val TingantaDerivationRequest.isVedic get() = chandas || DerivationalEnvironment.CHANDAS in environments

    private fun resolvePada(dhatuPada: PadaType, requestedPada: PadaType?, chandas: Boolean = false): PadaType {
        require(requestedPada != PadaType.UBHAYAPADA) { "A derivation must select a concrete pada." }
        // 3.1.85 व्यत्ययो बहुलम्: in the Veda the pada may change (उपग्रह): शमीध्वम्, प्रतीपमन्य ऊर्मिर्युध्यति.
        if (chandas && requestedPada != null) return requestedPada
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
