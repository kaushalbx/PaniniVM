package dev.panini.derivation

import dev.panini.core.Upasarga
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya6.pada1.SavarnaDirghaSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.JhalamJashonteSutra
import dev.panini.ashtadhyayi.adhyaya8.pada3.MonusvarahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.TorliSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.JhayoHonyatarasyamSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.KhariCaSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.StosShcunaShcuhSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.VaPadantasyaSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas
import dev.panini.shiksha.AbhyantaraPrayatna
import dev.panini.shiksha.Vyanjana

/** Applies the implemented external-sandhi rules to two fully formed padas. */
private val TU_VARGA = setOf(Vyanjana.TA, Vyanjana.THA, Vyanjana.DA, Vyanjana.DHA, Vyanjana.NA)

class SandhiEngine(
    private val engine: DerivationEngine = DerivationEngine(Ashtadhyayi.executableSutras)
) {

    /** Explicit completed-word input; spelling alone cannot identify a dual or a vocative. */
    data class Pada(val term: DerivationTerm, val rupa: Rupa = Rupa(), val samjnas: Set<Samjna> = emptySet(),
        val visargaSource: VisargaSource? = null,
        val sourceDerivation: DerivationResult? = null)

    /** A completed morphological word may still have several internal term carriers.
     * Compose their exact tokens at the input boundary and retain the complete source result. */
    fun padaFromDerivation(result: DerivationResult, id: String): Pada {
        require(id.isNotBlank())
        val state = result.final
        // A verb whose last rule was an aṅga rule (अकृत, अकुरुत) is finished too: its tiṅ stands (3.4.78) and nothing is pending.
        val finishedVerb = state.effectiveContext.rupa.lakara != null && state.stage == DerivationStage.IT_PROCESSED &&
            "3.4.78" in state.appliedSutras && state.terms.none { it.itProcessingPending }
        require(state.stage == DerivationStage.FINAL || finishedVerb) { "Sandhi requires a completed word derivation." }
        val rupa = state.effectiveContext.rupa
        val carriers = state.terms + state.droppedTerms
        val trace = result.applications.mapTo(mutableSetOf()) { it.sutra }
        val isDerivedAvyayaPada = carriers.any { it.sourceTaddhitaAffix != null || it.upadesha == "शस्" && it.id == "taddhita_shas" } &&
            // The शस् of 5.4.42 has its सुँ taken away (2.4.82), and by 1.1.62 is a pada still.
            "1.1.38" in trace && ("1.4.14" in trace || "2.4.82" in trace)
        require(rupa.vibhakti != null || rupa.lakara != null || isDerivedAvyayaPada) {
            "A morphological pada is required, not an arbitrary sandhi phrase; " +
                "carriers=${carriers.map { it.upadesha to it.sourceTaddhitaAffix }} trace=$trace"
        }
        state.requireCompleteItProcessing()
        val terms = state.terms
        val rootIndex = terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != ABHYASA_ORIGIN }
        val headIndex = if (rootIndex >= 0) rootIndex else terms.indexOfFirst { term ->
            term.kind == TermKind.PRATIPADIKA && state.samjnas.none {
                it.targetId == term.id && it.samjna == Samjna.UPASARGA
            }
        }
        require(headIndex >= 0) { "A morphological head carrier is required." }
        var carrier = terms[headIndex]
        for (prefix in terms.take(headIndex).asReversed()) carrier = carrier.insertDesignatedTerm(prefix, 0)
        for (suffix in terms.drop(headIndex + 1)) carrier = carrier.insertDesignatedTerm(suffix, carrier.varnas.size)
        // Internal root/prefix/affix classifications remain in sourceDerivation;
        // they must not classify the whole completed word as a fresh root or prefix.
        val samjnas = state.samjnas.filter { it.samjna in setOf(Samjna.PADA, Samjna.PRAGRHYA) }
            .map { it.samjna }.toSet()
        // A nominal word says where its stem ends (before the sup), for 8.4.11–8.4.13 when it is a later compound member.
        val supIndex = if (rootIndex >= 0) -1 else terms.indexOfLast { it.sourceSupAffix != null }
        val stem = if (supIndex > 0) terms.take(supIndex).flatMap { it.varnas } else null
        // 6.1.136 and 8.3.64 look past the abhyāsa, so its sounds keep their mark.
        val abhyasa = terms.firstOrNull()?.takeIf { it.id == ABHYASA_ORIGIN }?.varnas?.size ?: 0
        if (abhyasa > 0) carrier = carrier.copy(completedPadaOrigins = carrier.varnas.indices.map { i ->
            carrier.completedPadaOrigins.getOrElse(i) { emptySet() } + if (i < abhyasa) setOf(id, ABHYASA_ORIGIN) else setOf(id) })
        return Pada(carrier.copy(id = id, kind = TermKind.PRATIPADIKA, formedPadaRupa = rupa, completedStem = stem),
            rupa, samjnas, sourceDerivation = result)
    }

    fun join(left: Pada, right: Pada, config: DerivationConfig = DerivationConfig(),
        finalBoundary: SpeechBoundary = SpeechBoundary.CONTINUATION,
        environments: Set<DerivationalEnvironment> = emptySet()): DerivationResult =
        engine.derive(padaBoundaryState(left, right, finalBoundary, environments), config)

    fun joinAll(left: Pada, right: Pada, finalBoundary: SpeechBoundary = SpeechBoundary.CONTINUATION): List<DerivationResult> =
        engine.deriveAll(padaBoundaryState(left, right, finalBoundary))

    /** Joins a sentence of two or more padas in one derivation, so a rule may look past the next word (8.3.33). */
    fun joinAll(padas: List<Pada>, finalBoundary: SpeechBoundary = SpeechBoundary.CONTINUATION,
        environments: Set<DerivationalEnvironment> = emptySet()): List<DerivationResult> =
        engine.deriveAll(padaBoundaryState(padas, finalBoundary, environments))

    /** Completed padas with unspecified morphology still license external boundary rules. */
    fun joinAll(left: String, right: String, finalBoundary: SpeechBoundary = SpeechBoundary.CONTINUATION): List<DerivationResult> =
        joinAll(unspecifiedPada("sandhi_left", left), unspecifiedPada("sandhi_right", right), finalBoundary)

    private fun unspecifiedPada(id: String, surface: String): Pada {
        require(surface.isNotBlank()) { "Two words are required for sandhi." }
        return Pada(DerivationTerm(id, surface.trim(), TermKind.PRATIPADIKA, upadesha = surface.trim()))
    }

    /** Hiatus is rendered as a word boundary, not as an invented phonological sign. */
    fun render(result: DerivationResult): String = render(result.final)

    /** The same orthographic rendering applies to a completed step and the final result. */
    fun render(state: DerivationState): String {
        val apartBlocks = setOf("6.1.115", "6.1.116", "6.1.117", "6.1.118", "6.1.119", "6.1.120", "6.1.121", "6.1.125", "6.1.126", "6.1.127", "6.1.128", "8.3.19", "8.3.20", "8.3.21")
        // A boundary stays apart (written with a space) when one of these sūtras blocked its sandhi.
        val apart = state.boundaryRuleBlocks.filterValues { it in apartBlocks }.keys.map { it.leftId to it.rightId }.toSet()
        // A pluta still standing is written with ३ after its vowel (सुश्लोक३).
        // A target `id@k` marks the vowel at k (दे३वदत्त, 8.2.86); a bare id marks the ṭi.
        val plutaTargets = state.samjnas.filter { it.samjna == Samjna.Phono.PLUTA }.map { it.targetId }
        val pluta = plutaTargets.map { it.substringBefore('@') }.toSet()
        if (apart.isEmpty() && pluta.isEmpty()) return state.surface
        val words = state.terms.filter { it.surface.isNotEmpty() }
        // ३ follows the pluta vowel: the last vowel, or the आ of a pluta एच् split by 8.2.107 (अग्ना३यिन्द्रम्).
        fun plutaIndex(term: DerivationTerm): Int {
            plutaTargets.firstOrNull { it.startsWith(term.id + "@") }?.substringAfter('@')?.toIntOrNull()
                ?.let { if (it < 0) term.varnas.size + it else it }?.takeIf { it in term.varnas.indices }?.let { return it }
            val split = state.substitutions.any { it.targetId == term.id && it.sutra == "8.2.107" }
            return if (split) term.varnas.lastIndexOf(dev.panini.shiksha.Svara.AA)
            else term.varnas.indexOfLast { it is dev.panini.shiksha.Svara }
        }
        // Runs of terms are spelt from their sounds, so conjuncts form across terms; a space or ३ ends a run.
        val runs = mutableListOf(mutableListOf<DerivationTerm>())
        val seps = mutableListOf<String>()
        fun cut(sep: String) { seps += sep; runs += mutableListOf<DerivationTerm>() }
        words.forEachIndexed { index, term ->
            if (index > 0) {
                val prev = words[index - 1]
                // Only two vowels left side by side are a hiatus to write apart.
                if (prev.id to term.id in apart && prev.varnas.lastOrNull() is dev.panini.shiksha.Svara) cut(" ")
            }
            val at = if (term.id in pluta) plutaIndex(term) else -1
            if (at < 0) { runs.last() += term; return@forEachIndexed }
            runs.last() += term.copy(id = term.id + "#pluta", surface = term.varnas.take(at + 1).toDevanagari())
            cut("३")
            if (at < term.varnas.lastIndex) runs.last() += term.copy(id = term.id + "#rest", surface = term.varnas.drop(at + 1).toDevanagari())
        }
        return runs.mapIndexed { i, run -> (if (run.isEmpty()) "" else state.copy(terms = run).surface) + (seps.getOrNull(i) ?: "") }.joinToString("")
    }

    private fun padaBoundaryState(
        left: Pada, right: Pada, finalBoundary: SpeechBoundary,
        environments: Set<DerivationalEnvironment> = emptySet(),
    ): DerivationState = padaBoundaryState(listOf(left, right), finalBoundary, environments)

    private fun padaBoundaryState(
        padas: List<Pada>, finalBoundary: SpeechBoundary,
        environments: Set<DerivationalEnvironment> = emptySet(),
    ): DerivationState {
        require(padas.size >= 2) { "Two words are required for sandhi." }
        require(padas.map { it.term.id }.toSet().size == padas.size) { "External padas must have distinct term identities." }
        require(padas.all { it.term.surface.isNotBlank() })
        val state = DerivationState(
            terms = padas.map { it.term.copy(formedPadaRupa = it.rupa,
                completedPadaOrigins = it.term.completedPadaOrigins.ifEmpty { List(it.term.varnas.size) { _ -> setOf(it.term.id) } }) },
            samjnas = padas.flatMap { pada ->
                (pada.samjnas + Samjna.PADA).map { SamjnaAssignment(pada.term.id, it) }
            }.toSet(),
            stage = DerivationStage.PADA_FORMED,
            context = DerivationalContext(finalBoundary = finalBoundary, environments = environments),
        )
        // The left environment is known. Decode the right word only at an
        // explicit pause; continuation supplies no following sound for it.
        val active = if (finalBoundary == SpeechBoundary.AVASANA) padas else padas.dropLast(1)
        return active.fold(state) { prepared, pada ->
            val source = pada.visargaSource ?: VisargaSource.ESTABLISHED_RU.takeIf {
                pada.term.varnas.lastOrNull() is dev.panini.shiksha.Ayogavaha &&
                    pada.term.hasRutvaAt(pada.term.varnas.lastIndex)
            }
            source?.let { prepared.withCompletedPadaVisargaSource(pada.term.id, it) } ?: prepared
        }
    }
    /**
     * Joins an upasarga to the completed verbal form it is joined to (क्रियायोग); the form is
     * not derived again. Dissimilar vowels go through the sūtras with the prefix as उपसर्ग, so
     * 6.1.94 and 6.1.91 apply. 6.1.89 needs the root: pass [dhatu] (the dhātu the form was
     * derived from), otherwise उप + एति stays उपेति. "आ" is taken as the upasarga आङ्. [meanings] are senses the
     * speaker states (8.3.68 आलम्बन, 8.3.102 आसेवन); none is read from the form. [abhyasaLength] is the number of
     * sounds the form's abhyāsa takes at its start, from the form's own derivation (8.3.64: अभितष्ठौ).
     */
    fun joinPrefix(
        left: String, right: String, dhatu: dev.panini.dhatupatha.Dhatu? = null,
        meanings: Set<DerivationalEnvironment> = emptySet(),
        abhyasaLength: Int = 0,
    ): String {
        // निस् and दुस् take र् before a voiced sound (8.2.66, 8.3.15 does not apply): निर्हर, दुर्गम.
        // निस्, दुस्: the upasarga's final स् goes through the sūtras as any pada-final स् does
        // (8.2.66 रु; then र्, visarga, स्, or ष् by 8.3.41), so निर्गच्छ, निष्क्राम, नीरस, दुराचार.
        if (left.endsWith("स्") && Upasarga.fromUpadesha(left) != null) return join(
            Pada(DerivationTerm("sandhi_left", left, TermKind.PRATIPADIKA, upadesha = left), samjnas = setOf(Samjna.UPASARGA)),
            // The root goes along: 8.3.102 needs तप् (निष्टपति).
            Pada(DerivationTerm("sandhi_right", right.trim(), TermKind.PRATIPADIKA, upadesha = right.trim(), sourceDhatuId = dhatu?.id)), environments = meanings).final.surface
        var state = padaBoundaryState(left, right)
        val initialRight = state.terms.last().varnas.firstOrNull()
        val finalLeft = state.terms.first().varnas.lastOrNull()
        // With the root known, the whole join goes through the sūtras, so upasarga ṇatva (8.4.14) applies.
        // Only a vowel-final upasarga: सम्'s म् keeps the anusvāra handling below (संयोजय).
        // अन्तर् before हन् (8.4.24) also needs the sūtras.
        val antarHan = left == "अन्तर्" && dhatu?.upadesha == "हनँ"
        if (antarHan || (dhatu != null && finalLeft is dev.panini.shiksha.Svara && Upasarga.fromUpadesha(if (left == "आ") "आङ्" else left) != null) ||
            (finalLeft is dev.panini.shiksha.Svara && initialRight is dev.panini.shiksha.Svara && !SavarnaDirghaSutra.matches(state))) {
            // The sūtras decide: 6.1.94 (उप + एजते → उपेजते), 6.1.91 (प्र + ऋच्छति → प्रार्च्छति),
            // 6.1.89 when the root is known (उप + एति → उपैति), else yaṇ, guṇa, vṛddhi as across any words.
            val upadesha = if (left == "आ") "आङ्" else left
            val prefix = Pada(DerivationTerm("sandhi_left", left, TermKind.PRATIPADIKA, upadesha = upadesha),
                samjnas = if (Upasarga.fromUpadesha(upadesha) != null) setOf(Samjna.UPASARGA) else emptySet())
            val verbTerm = DerivationTerm("sandhi_right", right.trim(), TermKind.PRATIPADIKA,
                upadesha = right.trim(), sourceDhatuId = dhatu?.id)
            // The abhyāsa's sounds carry its mark among their origins, so 8.3.64 can find where the root begins.
            val verb = Pada(if (abhyasaLength == 0) verbTerm else verbTerm.copy(completedPadaOrigins =
                List(verbTerm.varnas.size) { i -> if (i < abhyasaLength) setOf("sandhi_right", ABHYASA_ORIGIN) else setOf("sandhi_right") }))
            return engine.derive(padaBoundaryState(prefix, verb, SpeechBoundary.CONTINUATION,
                setOf(DerivationalEnvironment.KRIYAYOGA) + meanings), DerivationConfig()).final.surface
        }
        if (SavarnaDirghaSutra.matches(state)) {
            state = SavarnaDirghaSutra.apply(state).state
        }
        if (MonusvarahSutra.matches(state)) state = MonusvarahSutra.apply(state).state
        // Select a written homorganic nasal before a varga consonant. Keep
        // anusvāra before semivowels; the general rule's fallback is not a
        // representation of their nasalized phonetic variants.
        if (initialRight is Vyanjana && initialRight.abhyantaraPrayatna == AbhyantaraPrayatna.SPRSTA &&
            VaPadantasyaSutra.matches(state)) {
            state = VaPadantasyaSutra.apply(state).state
        }
        if (JhayoHonyatarasyamSutra.matches(state)) {
            state = JhayoHonyatarasyamSutra.apply(state).state
        }
        // उद् before a consonant: उच्चरति (8.4.40), उड्डयते (8.4.41), उल्लिखति (8.4.60), उत्तपति, उत्कुरुते (8.4.55).
        if (finalLeft is Vyanjana && initialRight is Vyanjana) for (rule in listOf(StosShcunaShcuhSutra, dev.panini.ashtadhyayi.adhyaya8.pada4.StunaShtuhSutra, TorliSutra, KhariCaSutra))
            if (rule.matches(state)) state = rule.apply(state).state
        // The joined varṇas are written as one word: उद् + आहरण is उदाहरण, not उद्आहरण.
        return state.surface
    }

    /**
     * Joins two compound members. Unless [leftIsUttarapada], the left word is a pūrvapada not in an
     * uttarapada, which 8.3.45–8.3.47 need (सर्पिष्कुण्डिका, अयस्कुम्भः, अधस्पदम्).
     */
    fun joinSamasaMembers(left: String, right: String, leftIsUttarapada: Boolean = false,
        environments: Set<DerivationalEnvironment> = emptySet()): DerivationResult =
        engine.derive(padaBoundaryState(unspecifiedPada("sandhi_left", left), unspecifiedPada("sandhi_right", right),
            SpeechBoundary.CONTINUATION,
            environments + (if (leftIsUttarapada) emptySet() else setOf(DerivationalEnvironment.SAMASA_PURVAPADA))), DerivationConfig())

    /**
     * An upapada and its kṛt word (2.2.19). The root goes along for 8.3.46 (यशस्कर); the न् of the upapada is dropped by 8.2.7 (राजकृत्वन्).
     * Before य्, व् and ल् the anusvāra is kept (8.4.59 is optional): प्रियंवद.
     */
    /** [joined] with the optional 8.4.45 or 8.4.63 taken where its first [at] sounds, a pada, meet the rest: उद्नाय → उन्नाय, उच्श्राय → उच्छ्राय. */
    internal fun optionalSpelling(joined: String, at: Int): Pair<String, String>? {
        val sounds = joined.toVarnas()
        if (sounds.size <= at || sounds[at - 1] !is Vyanjana || sounds[at] !is Vyanjana) return null
        val state = padaBoundaryState(sounds.take(at).toDevanagari(), sounds.drop(at).toDevanagari())
        return listOf(dev.panini.ashtadhyayi.adhyaya8.pada4.YaroAnunasikeAnunasikoVaSutra, dev.panini.ashtadhyayi.adhyaya8.pada4.ShashChoAtiSutra)
            .firstOrNull { it.matches(state) }?.let { rule -> rule.sutra to rule.apply(state).state.terms.flatMap { it.varnas }.toDevanagari() }
    }

    internal fun joinUpapada(upapada: String, word: String, dhatu: dev.panini.dhatupatha.Dhatu, environments: Set<DerivationalEnvironment> = emptySet()): DerivationResult {
        val right = DerivationTerm("sandhi_right", word, TermKind.PRATIPADIKA, upadesha = word, sourceDhatuId = dhatu.id)
        val members = DerivationState(listOf(DerivationTerm("sandhi_left", upapada, TermKind.PRATIPADIKA, upadesha = upapada), right),
            samjnas = setOf(SamjnaAssignment("sandhi_left", Samjna.SAMASA), SamjnaAssignment(right.id, Samjna.SAMASA)))
        val nalopa = dev.panini.ashtadhyayi.adhyaya8.pada2.NaloPratipadikantasyaSutra
        val left = if (upapada.endsWith("न्") && nalopa.matches(members)) nalopa.apply(members).state.terms.first().surface else upapada
        val keepsAnusvara = right.varnas.first() in setOf(dev.panini.shiksha.Vyanjana.YA, dev.panini.shiksha.Vyanjana.VA, dev.panini.shiksha.Vyanjana.LA)
        return engine.derive(padaBoundaryState(unspecifiedPada("sandhi_left", left), Pada(right), SpeechBoundary.CONTINUATION,
            environments + DerivationalEnvironment.SAMASA_PURVAPADA), DerivationConfig(OptionalRulePolicy.CUSTOM, optionalRuleSelector = { it != "8.4.59" || !keepsAnusvara }))
    }

    fun join(
        left: String,
        right: String,
        config: DerivationConfig = DerivationConfig(),
        finalBoundary: SpeechBoundary = SpeechBoundary.CONTINUATION,
    ): DerivationResult {
        require(left.isNotBlank() && right.isNotBlank()) { "Two words are required for sandhi." }

        return join(unspecifiedPada("sandhi_left", left), unspecifiedPada("sandhi_right", right), config, finalBoundary)
    }

    /** Completed consonant-final compound members: apply only boundary phonology. */
    fun joinConsonantBoundary(left: String, right: String): DerivationResult {
        val initial = padaBoundaryState(left, right)
        var state = initial
        val applications = mutableListOf<DerivationApplication>()
        fun record(rule: dev.panini.sutra.Sutra<*, *>, after: DerivationState, explanation: String) {
            val recorded = after.copy(appliedSutras = state.appliedSutras + rule.number)
            applications.add(DerivationApplication(rule.number, rule.role, rule.action, rule.scope,
                rule.text, state, recorded, explanation))
            state = recorded
        }
        val isolated = singlePadaState(left)
        if (JhalamJashonteSutra.matches(isolated)) {
            val change = JhalamJashonteSutra.apply(isolated)
            val beforeTerm = state.terms.first()
            val afterTerm = change.state.terms.single()
            val after = state.substituteTermVarnas(beforeTerm.id, afterTerm.varnas,
                beforeTerm.varnas.last(), listOf(afterTerm.varnas.last()), JhalamJashonteSutra.sutra)
            record(JhalamJashonteSutra, after, change.explanation)
        }
        if (KhariCaSutra.matches(state)) {
            val change = KhariCaSutra.apply(state)
            record(KhariCaSutra, change.state, change.explanation)
        }
        return DerivationResult(initial, state, applications,
            applications.map { DerivationEvent.RuleApplied(it.sutra, it.before, it.after, it.explanation) } +
                DerivationEvent.Completed(state, applications.size))
    }

    /**
     * Applies external sandhi while retaining the pada boundary in the rendered text.
     * The ordinary [join] result concatenates its terms because that is useful for
     * derivational surfaces; sentence rendering instead needs the transformed padas.
     */
    fun joinPadas(left: String, right: String): String {
        var leftState = singlePadaState(left)
        var state = padaBoundaryState(left, right)
        // Readable sentence rendering currently licenses these two mandatory
        // external operations. Applying the whole derivational catalogue here
        // would reopen the already completed internal phonology of each pada.
        val follower = state.terms.last().varnas.firstOrNull()
        val jashEnvironment = follower != null &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.ASH, follower)
        if (leftState.terms.single().varnas.lastOrNull() == Vyanjana.TA &&
            jashEnvironment && JhalamJashonteSutra.matches(leftState)) {
            leftState = JhalamJashonteSutra.apply(leftState).state
        }
        state = state.replaceTerm(leftState.terms.single().id, leftState.terms.single())
        // 8.4.60 तोर्लि is as obligatory at the seam as 8.3.23: मूल्यकोशाद् लतायाम् is मूल्यकोशाल् लतायाम्.
        // Only the seam is assimilated; a ta-varga before ल inside the left pada was settled when it was derived.
        val seamVarnas = state.terms.flatMap { it.varnas }
        val leftLength = leftState.terms.single().varnas.size
        if (follower == Vyanjana.LA && TorliSutra.matches(state) &&
            seamVarnas.take(leftLength).zipWithNext().none { (a, b) -> b == Vyanjana.LA && a in TU_VARGA } &&
            leftState.terms.single().varnas.lastOrNull() in TU_VARGA) {
            state = TorliSutra.apply(state).state
        }
        if (MonusvarahSutra.matches(state)) state = MonusvarahSutra.apply(state).state
        return state.terms
            .map { it.surface }
            .filter { it.isNotBlank() }
            .joinToString(" ")
    }

    private fun singlePadaState(surface: String): DerivationState {
        val term = DerivationTerm("sandhi_left", surface.trim(), TermKind.PRATIPADIKA, upadesha = surface.trim())
        return DerivationState(
            terms = listOf(term),
            samjnas = setOf(SamjnaAssignment(term.id, Samjna.PADA)),
            stage = DerivationStage.PADA_FORMED,
        )
    }

    private fun padaBoundaryState(left: String, right: String): DerivationState {
        require(left.isNotBlank() && right.isNotBlank()) { "Two words are required for sandhi." }
        val leftTerm = DerivationTerm("sandhi_left", left.trim(), TermKind.PRATIPADIKA, upadesha = left.trim())
        val rightTerm = DerivationTerm("sandhi_right", right.trim(), TermKind.PRATIPADIKA, upadesha = right.trim())
        return DerivationState(
            terms = listOf(leftTerm, rightTerm),
            samjnas = setOf(
                SamjnaAssignment(leftTerm.id, Samjna.PADA),
                SamjnaAssignment(rightTerm.id, Samjna.PADA),
            ),
            stage = DerivationStage.PADA_FORMED,
            context = DerivationalContext(finalBoundary = SpeechBoundary.CONTINUATION),
        )
    }
}
