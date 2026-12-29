package dev.panini.derivation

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
     * A nominal stem with क्यङ् (3.1.11 कर्तुः क्यङ्, "behaves as"): the stem takes क्यङ् and becomes a root by 3.1.32 (सङ्ख्याय, शब्दाय by
     * 7.4.25), then that root is conjugated like any root, in the ātmanepada by the ङ् of क्यङ् (1.3.12): सङ्ख्यायताम्, श्येनायते. The two
     * phases keep their applications in order.
     */
    private fun denominative(request: TingantaDerivationRequest): List<DerivationResult>? {
        if (request.sanadiPratyayas != listOf("क्यङ्")) return null
        val stemState = DerivationState(listOf(DerivationTerm("stem", request.dhatu, TermKind.PRATIPADIKA)),
            context = DerivationalContext(requestedMeaning = DerivationalMeaning.ACARA))
        val stem = engine.deriveAll(stemState, config).first { result -> result.applications.none { it.sutra in phoneticOptions } }
        val root = stem.final.terms.joinToString("") { it.surface }
        val verb = TingantaDerivationRequest(root, request.vacana, request.purusha, request.lakara, pada = dev.panini.core.PadaType.ATMANEPADA,
            gana = dev.panini.core.DhatuGana.BHVADI).initialState().copy(appliedSutras = stem.final.appliedSutras)
        return engine.deriveAll(verb, config).filter { result -> result.applications.none { it.sutra in phoneticOptions } }
            .map { DerivationResult(stem.initial, it.final, stem.applications + it.applications, stem.events + it.events) }
    }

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
            else if (request.lakara == Lakara.LOT) periphrasticPerfects(it, request, targetPada)
            else listOf("कृ", "भू", "अस्").flatMap { auxiliary -> periphrasticPerfects(it, request, targetPada, auxiliary) } }
        val withoutNic = if (takesOptionalNic(request)) runCatching { deriveAll(request.copy(withoutSvarthaNic = true), phoneticVariants) }.getOrDefault(emptyList()) else emptyList()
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
        // गा + शप् is गा, which does not end in अ: अगाताम्, अगात.
        else if (result.final.allEffectiveTerms.any { it.sourceDhatuId == "01.1101" } && result.final.effectiveContext.requestedSanadi.isEmpty()) requiredSutras - setOf("7.2.81", "7.1.3") else requiredSutras

    /** 2.4.81 आमः has deleted the लिट् after आम्; sandhi may already have joined आम् to the stem (बुभूषाम्). */
    private fun isAmanta(result: DerivationResult) = result.final.appliedSutras.any { it == "2.4.81" || it == "3.1.41" }

    private val phoneticOptions = setOf("8.4.46", "8.4.47", "8.4.57")

    /** The distinct surface forms of [deriveAll]. */
    fun forms(request: TingantaDerivationRequest, phoneticVariants: Boolean = false): List<String> =
        deriveAll(request, phoneticVariants).map { it.final.surface }

    private fun prepare(asked: TingantaDerivationRequest, allowExplicitPlan: Boolean): Prepared {
        val request = withSvarthaNicBeforeSan(withSvarthaNic(asked))
        if (request.prayoga in setOf(Prayoga.KARMANI, Prayoga.BHAVE)) return preparePassive(request)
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
            // 1.3.68 भीस्म्योर्हेतुभये: मुण्डो भीषयते.
            resolvePada(if ("णिच्" in request.sanadiPratyayas && DerivationalEnvironment.HETUBHAYA in request.environments && dhatu.id in setOf("03.0002", "01.1099")) PadaType.ATMANEPADA
                else if ("णिच्" in request.sanadiPratyayas) PadaType.UBHAYAPADA else lakaraPada(dhatu, request), request.pada)
        }
        // विच्छ् takes आय (3.1.28), and that stem has शप्, not the श of its gaṇa: विच्छायति.
        val effectiveGana = if (request.sanadiPratyayas.isEmpty() && dhatu.id != "06.0159" && !request.withoutSvarthaNic) dhatu.gana else DhatuGana.BHVADI
        val plan = requireNotNull(TingantaFormPlans.find(request.purusha, request.vacana, targetPada, request.lakara, effectiveGana, request.ashis)) {
            "No complete downstream plan exists for ${TingAffix.select(request.purusha, request.vacana, targetPada)?.upadesha}."
        }
        // The resolved lexical pada is grammatical input to pada-conditioned
        // rules even when the caller did not need to disambiguate it explicitly.
        return Prepared(request.copy(pada = targetPada).initialState(dhatu), plan, targetPada)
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
        val auxiliaryPada = if (auxiliary == "कृ" || karmani) pada else PadaType.PARASMAIPADA
        // Its first person has both forms by 7.1.91: चोरयाञ्चकार, चोरयाञ्चकर.
        // The अस् it names is that of the अदादि, not असँ गतिदीप्त्यादानेषु.
        val anuprayogas = deriveAll(TingantaDerivationRequest(if (auxiliary == "अस्") "02.0060" else auxiliary, request.vacana, request.purusha, request.lakara,
            gana = DhatuGana.TANADI.takeIf { auxiliary == "कृ" }, pada = auxiliaryPada, prayoga = request.prayoga, environments = setOf(DerivationalEnvironment.ANUPRAYOGA)))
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
     * The pada of [dhatu] in the lakāra asked for. 1.3.61 म्रियतेर्लुङ्लिङोश्च: मृङ् is ātmanepada only in लुङ्, लिङ् and before a
     * śit affix (ममार, मरिष्यति). ख्याञ् for चक्षिङ् (2.4.54) allows both padas (आख्यास्यति, आख्यास्यते).
     */
    private fun lakaraPada(dhatu: dev.panini.dhatupatha.Dhatu, request: TingantaDerivationRequest): PadaType {
        val ardhadhatuka = request.lakara in setOf(Lakara.LIT, Lakara.LUT, Lakara.LRT, Lakara.LRNG)
        val niyama = if (request.sanadiPratyayas.isEmpty() && request.upasargas.isNotEmpty())
            dev.panini.analysis.UpasargaPadaNiyamas.find(request.upasargas.map(dev.panini.core.Upasarga::fromUpadesha), dhatu.upadesha) else null
        return when {
            niyama != null -> {
                val own = dhatu.pada
                niyama.allowedPadas(if (own == null || own == PadaType.UBHAYAPADA) setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA) else setOf(own), hasKarman = null)
                    .singleOrNull() ?: PadaType.UBHAYAPADA
            }
            request.withoutSvarthaNic -> plainPada(dhatu)
            // 1.3.92 वृद्भ्यः स्यसनोः and 1.3.93 लुटि च कॢपः; 1.3.91 द्युद्भ्यो लुङि: the parasmaipada too (वर्त्स्यति, विवृत्सति, कल्प्ता, अद्युतत्).
            dhatu.id in vrtadi && ("सन्" in request.sanadiPratyayas || request.sanadiPratyayas.isEmpty() && (request.lakara == Lakara.LRT || request.lakara == Lakara.LRNG ||
                request.lakara == Lakara.LUT && dhatu.id == "01.0866")) || dhatu.id in dyutadi && request.lakara == Lakara.LUNG && request.sanadiPratyayas.isEmpty() ->
                if (request.pada == PadaType.PARASMAIPADA) PadaType.UBHAYAPADA else PadaType.ATMANEPADA
            // 1.3.57 ज्ञाश्रुस्मृदृशां सनः: जिज्ञासते, शुश्रूषते, सुस्मूर्षते, दिदृक्षते. (1.3.58–59, अनुजिज्ञासति, need the upasarga.)
            "सन्" in request.sanadiPratyayas && dhatu.id in setOf("09.0043", "01.1092", "01.0919", "01.1082", "05.0015", "01.1143") -> PadaType.ATMANEPADA
            // 1.3.62 पूर्ववत्सनः gives the root's own pada, but शद् and मृङ् are ātmanepada only before शित् (1.3.60, 1.3.61): शिशत्सति, मुमूर्षति.
            "सन्" in request.sanadiPratyayas && dhatu.id in setOf("01.0991", "06.0164", "06.0139") -> PadaType.PARASMAIPADA
            dhatu.id == "06.0139" && ardhadhatuka && request.sanadiPratyayas.isEmpty() -> PadaType.PARASMAIPADA
            // 3.1.28: with आय the parasmaipada only (पनायति); without it पन् and पण् keep their ātmanepada.
            dhatu.id == "01.0508" && request.sanadiPratyayas.isEmpty() || dhatu.id == "01.0507" && DerivationalEnvironment.STUTI in request.environments ->
                if (!ardhadhatuka && request.lakara != Lakara.LUNG && !request.ashis || request.pada == PadaType.PARASMAIPADA) PadaType.PARASMAIPADA else PadaType.ATMANEPADA
            dhatu.id == "02.0007" && (ardhadhatuka || request.lakara == Lakara.LUNG) -> when (request.pada) {
                PadaType.PARASMAIPADA -> PadaType.UBHAYAPADA
                else -> PadaType.ATMANEPADA
            }
            // 1.3.66 भुजोऽनवने: भुज् is ātmanepada when it does not mean protecting, so whoever asks for that pada means eating: भुङ्क्ते; भुनक्ति, protects.
            dhatu.id == "07.0017" && request.pada == PadaType.ATMANEPADA -> PadaType.ATMANEPADA
            else -> requireNotNull(dhatu.pada)
        }
    }

    /** वृतु, वृधु, शृधु, स्यन्दू, कृपू; and द्युत to कृपू. */
    private val vrtadi = (862..866).map { "01.0$it" }.toSet()
    private val dyutadi = (842..866).map { "01.0$it" }.toSet()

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
