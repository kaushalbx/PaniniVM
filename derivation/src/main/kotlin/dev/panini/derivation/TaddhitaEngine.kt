package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya5.pada2.SankhyayaAvayaveTayapSutra
import dev.panini.ashtadhyayi.adhyaya8.pada3.KharavasanayorVisarjaniyahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada3.VisarjaniyasyaSahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada3.Adhyaya8Pada3
import dev.panini.ashtadhyayi.adhyaya8.pada4.StunaShtuhSutra
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.adhyaya5.pada1.TasyaBhavasTvatalauSutra
import dev.panini.ashtadhyayi.adhyaya5.pada2.TadasyastyasminnitiMatupSutra
import dev.panini.ashtadhyayi.adhyaya5.pada3.TamabisthanauSutra
import dev.panini.ashtadhyayi.adhyaya5.pada3.TarabiyasunauSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.MatorVahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.vatvaSutras
import dev.panini.ashtadhyayi.adhyaya8.pada2.NaloPratipadikantasyaSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.CohKuhSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.NadGhasyaSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.VasransudhvasvanaduhamDahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.KhariCaSutra
import dev.panini.ashtadhyayi.adhyaya8.pada2.RvorUpadhayaDirghaIkahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.RasabhyamNoNahSutra
import dev.panini.ashtadhyayi.adhyaya8.pada4.AtkupvangnumvyavayePiSutra
import dev.panini.ashtadhyayi.adhyaya1.pada4.SvadisvAsarvanamasthaneSutra
import dev.panini.ashtadhyayi.adhyaya5.pada3.BhutapurveCaratSutra
import dev.panini.ashtadhyayi.adhyaya5.pada4.KrbhvastiyogeCvihSutra
import dev.panini.ashtadhyayi.adhyaya5.pada4.VibhashaSatiKartsnyeSutra
import dev.panini.ashtadhyayi.adhyaya7.pada4.AsyaCvauSutra
import dev.panini.ashtadhyayi.adhyaya6.pada3.MantreSomashvendriyaSutra
import dev.panini.ashtadhyayi.adhyaya6.pada3.MatauBahvacoSutra
import dev.panini.ashtadhyayi.adhyaya6.pada3.SharadinamCaSutra
import dev.panini.ashtadhyayi.adhyaya7.pada4.CvauCaSutra
import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Samjna

/** Main entry point for performing secondary nominal (Taddhita) derivations. */
class TaddhitaEngine(
    private val derivationEngine: DerivationEngine = DerivationEngine(Ashtadhyayi.executableSutras),
    private val subantaEngine: SubantaEngine = SubantaEngine(),
) {
    private val itProcessingEngine = DerivationEngine(Ashtadhyayi.executableSutrasAt(dev.panini.sutra.SutraStage.IT_PROCESSING))
    fun derive(request: TaddhitaDerivationRequest): DerivationResult =
        derivationEngine.derive(request.initialState())

    /** Every form the sūtras allow in the sense stated: ग्राम्य, ग्रामीण. The options of 8.4.46, 8.4.47, 8.4.57 and 8.4.65 are spelling variants and are left out. */
    fun deriveAll(request: TaddhitaDerivationRequest): List<DerivationResult> = derivationEngine.deriveAll(request.initialState())
        .filter { result -> result.applications.none { it.sutra in phoneticOptions } }.distinctBy { it.final.surface }
        .let { all -> all.filterNot { result -> all.any { it.final.surface == asBeforePause(result.final.surface) } } }

    private val phoneticOptions = setOf("8.4.46", "8.4.47", "8.4.57", "8.4.65")

    /** 8.4.56 वावसाने: the stem is cited as यावत्, not यावद्. */
    private fun asBeforePause(surface: String) = if (surface.endsWith("द्")) surface.dropLast(2) + "त्" else null

    /** 5.4.42, 5.4.43: the adverb in शस् as a word (बहुशः). It is an avyaya (1.1.38), so 2.4.82 takes its सुँ away and the Tripādī completes it. */
    fun deriveShas(pratipadika: String): DerivationResult {
        val stem = derive(pratipadika, Samjna.SHAS)
        val word = derivationEngine.derive(stem.final.copy(terms = stem.final.terms + dev.panini.core.SupAffix.SU.term(), stage = DerivationStage.PADA_FORMED))
        return word.copy(initial = stem.initial, applications = stem.applications + word.applications, events = stem.events + word.events)
    }

    fun derive(pratipadika: String, meaning: DerivationalMeaning): DerivationResult =
        derive(TaddhitaDerivationRequest(pratipadika, meaning))

    fun derivePatronymic(pratipadika: String, samjna: Samjna = Samjna.AN_PRATYAYA): DerivationResult {
        val (meaning, expectedAffix) = when (samjna) {
            Samjna.IN_PRATYAYA -> DerivationalMeaning.APATYA to "इञ्"
            Samjna.YAN_PRATYAYA -> DerivationalMeaning.GOTRA to "यञ्"
            Samjna.AN_PRATYAYA, Samjna.APATYA -> DerivationalMeaning.APATYA to "अण्"
            else -> error("Unsupported patronymic designation: $samjna")
        }
        val stemInitial = TaddhitaDerivationRequest(pratipadika, meaning).initialState()
        val stemResult = derivationEngine.derive(
            stemInitial,
            DerivationConfig(computeSvara = false),
        )
        val introduction = stemResult.applications.firstOrNull { application ->
            application.after.terms.any { it.kind == TermKind.PRATYAYA && it.upadesha == expectedAffix }
        }
        requireNotNull(introduction) {
            "Registered taddhita rules did not introduce $expectedAffix for $pratipadika."
        }

        val nominal = subantaEngine.derive(
            SubantaDerivationRequest(
                stemResult.final.surface,
                Vibhakti.PRATHAMA,
                Vacana.EKAVACANA,
                Linga.PUMS,
            ),
        )
        val applications = stemResult.applications + nominal.applications
        val finalState = nominal.final.copy(
            droppedTerms = stemResult.final.droppedTerms + nominal.final.droppedTerms,
            appliedSutras = stemResult.initial.appliedSutras + applications.map { it.sutra },
        )
        val events = stemResult.events.filterNot { it is DerivationEvent.Completed } +
            nominal.events.filterNot { it is DerivationEvent.Completed } +
            DerivationEvent.Completed(finalState, applications.size)
        return DerivationResult(
            initial = stemResult.initial,
            final = finalState,
            applications = applications,
            events = events,
            svaraResult = nominal.svaraResult,
        )
    }

    /**
     * [environments]: senses the speaker states, which the vatva sūtras 8.2.11–8.2.16 read. [sourceDhatuId] and
     * [sourceSuffixes]: where the stem comes from, when it is a kṛdanta (गिर् from गॄ + क्विप्); 8.2.76 reads them.
     */
    fun derive(pratipadika: String, samjna: Samjna, environments: Set<DerivationalEnvironment> = emptySet(),
        sourceDhatuId: String? = null, sourceSuffixes: Set<String> = emptySet()): DerivationResult {
        if (samjna in setOf(Samjna.AN_PRATYAYA, Samjna.IN_PRATYAYA, Samjna.YAN_PRATYAYA, Samjna.APATYA)) {
            return derivePatronymic(pratipadika, samjna)
        }

        val stemTerm = DerivationTerm("pratipadika", pratipadika, TermKind.PRATIPADIKA,
            sourceDhatuId = sourceDhatuId, sourceSuffixUpadeshas = sourceSuffixes)
        val state = DerivationState(
            terms = listOf(stemTerm),
            samjnas = setOf(
                SamjnaAssignment(stemTerm.id, Samjna.PRATIPADIKA),
                SamjnaAssignment(stemTerm.id, samjna),
            ),
            activeAdhikaras = setOf("4.1.76"),
            stage = DerivationStage.INITIAL,
            context = DerivationalContext(environments = environments),
        )

        return when (samjna) {
            Samjna.MATUP -> {
                val change1 = TadasyastyasminnitiMatupSutra.apply(state)
                // 6.3.119, 6.3.120, 6.3.131: in a name or a mantra the stem ends long before मतुप्.
                val processed = processIt(change1.state)
                val long = listOf(MatauBahvacoSutra, SharadinamCaSutra, MantreSomashvendriyaSutra).firstOrNull { it.matches(processed.final) }?.let { it to it.apply(processed.final) }
                val ready = long?.second?.state ?: processed.final
                val before = processed.applications + listOfNotNull(long?.let { (rule, change) -> app(rule, processed.final, change.state, change.explanation) })
                val vatva = vatvaSutras.firstOrNull { it.matches(ready) }
                if (vatva != null) {
                    val change2 = vatva.apply(ready)
                    // A stem before मतुप् is a pada (1.4.17): its final न् drops (8.2.7) and a dhātu's र्/व् lengthens the इक् before it (8.2.76), except where 8.2.12–8.2.14
                    // state the stem as it stands (राजन्वत्).
                    var current = change2.state
                    val later = (if (vatva.sutra in statedStems) emptyList()
                        else listOf(SvadisvAsarvanamasthaneSutra, NaloPratipadikantasyaSutra, RvorUpadhayaDirghaIkahSutra,
                        // नुट् begins the affix (परादि), so its न is not pada-final and takes ṇatva (Padamañjarī): अक्षण्वत्.
                        RasabhyamNoNahSutra, AtkupvangnumvyavayePiSutra)).mapNotNull { rule ->
                        if (!rule.matches(current)) null else rule.apply(current).let { change ->
                            app(rule, current, change.state, change.explanation).also { current = change.state }
                        }
                    }
                    buildResult(state, current, listOf(
                        app(TadasyastyasminnitiMatupSutra, state, change1.state, change1.explanation)
                    ) + before + app(vatva, ready, change2.state, change2.explanation) + later)
                } else {
                    buildResult(state, ready, listOf(
                        app(TadasyastyasminnitiMatupSutra, state, change1.state, change1.explanation)
                    ) + before)
                }
            }
            Samjna.TVA, Samjna.TAL -> {
                val change = TasyaBhavasTvatalauSutra.apply(state)
                val (final, later) = padaBeforeGha(change.state)
                buildResult(state, final, listOf(app(TasyaBhavasTvatalauSutra, state, change.state, change.explanation)) + later)
            }
            Samjna.TARAP -> {
                val change = TarabiyasunauSutra.apply(state)
                val processed = processIt(change.state)
                val (final, later) = padaBeforeGha(processed.final)
                buildResult(state, final, listOf(app(TarabiyasunauSutra, state, change.state, change.explanation)) + processed.applications + later)
            }
            Samjna.TAMAP -> {
                val change = TamabisthanauSutra.apply(state)
                val processed = processIt(change.state)
                val (final, later) = padaBeforeGha(processed.final)
                buildResult(state, final, listOf(app(TamabisthanauSutra, state, change.state, change.explanation)) + processed.applications + later)
            }
            // त्रितयः, पञ्चतयः, and चतुष्टयः by 8.3.15, 8.3.34, 8.3.101 and 8.4.41 (Kāśikā on 8.3.101).
            Samjna.AVAYAVA -> {
                val change = SankhyayaAvayaveTayapSutra.takeIf { it.matches(state) }?.apply(state)
                    ?: throw IllegalArgumentException("तयप् follows a number (5.2.42), and this stem is none.")
                val processed = processIt(change.state)
                val later = inOrder(processed.final, SvadisvAsarvanamasthaneSutra, NaloPratipadikantasyaSutra, KharavasanayorVisarjaniyahSutra,
                    VisarjaniyasyaSahSutra, hrasvatTadau, StunaShtuhSutra)
                buildResult(state, later.final, listOf(app(SankhyayaAvayaveTayapSutra, state, change.state, change.explanation)) +
                    processed.applications + later.applications)
            }
            // Before चरट्, साति and च्वि the stem is a pada (1.4.17), so its final न् drops (8.2.7): राजचरः, राजसात्, राजीकरोति.
            Samjna.CARAT -> inOrder(state, BhutapurveCaratSutra, SvadisvAsarvanamasthaneSutra, NaloPratipadikantasyaSutra)
            Samjna.SATI -> inOrder(state, VibhashaSatiKartsnyeSutra, SvadisvAsarvanamasthaneSutra, NaloPratipadikantasyaSutra)
            Samjna.CVI -> inOrder(state, dev.panini.ashtadhyayi.adhyaya5.pada4.ArurmanashcakshushSutra, KrbhvastiyogeCvihSutra, SvadisvAsarvanamasthaneSutra, NaloPratipadikantasyaSutra, AsyaCvauSutra, CvauCaSutra)
            else -> derivationEngine.derive(state)
        }
    }

    /** The rules that apply, one after another. */
    private fun inOrder(initial: DerivationState, vararg rules: DerivationSutra): DerivationResult {
        var current = initial
        val applications = mutableListOf<DerivationApplication>()
        rules.forEach { rule ->
            if (rule.matches(current)) rule.apply(current).let { change ->
                val after = change.state.copy(appliedSutras = change.state.appliedSutras + rule.sutra)
                applications += app(rule, current, after, change.explanation)
                current = after
            }
        }
        return buildResult(initial, current, applications)
    }

    /** 8.3.101 ह्रस्वात्तादौ तद्धिते, the only ṣatva rule needed here. */
    private val hrasvatTadau by lazy { Adhyaya8Pada3.sutras.first { it.number == "8.3.101" } as DerivationSutra }

    private val statedStems = setOf("8.2.12", "8.2.13", "8.2.14")

    /**
     * A stem before तरप्, तमप्, त्व and तल् is a pada (1.4.17): its final न् drops (8.2.7: राजतरः), a वसु stem ends in द् (8.2.72: विद्वत्तरः) and a dhātu's र्/व् lengthens the
     * इक् before it (8.2.76); in the Veda 8.2.17 gives the affix नुट् after such a stem (सुपथिन्तरः).
     */
    private fun padaBeforeGha(start: DerivationState): Pair<DerivationState, List<DerivationApplication>> {
        var current = start
        val apps = listOf(SvadisvAsarvanamasthaneSutra, NaloPratipadikantasyaSutra, NadGhasyaSutra, CohKuhSutra, VasransudhvasvanaduhamDahSutra, RvorUpadhayaDirghaIkahSutra, KhariCaSutra)
            .mapNotNull { rule ->
                if (!rule.matches(current)) null else rule.apply(current).let { change ->
                    app(rule, current, change.state, change.explanation).also { current = change.state }
                }
            }
        return current to apps
    }

    private fun buildResult(initial: DerivationState, final: DerivationState, apps: List<DerivationApplication>): DerivationResult {
        val cleanFinal = final.copy(
            stage = DerivationStage.FINAL,
            appliedSutras = initial.appliedSutras + apps.map { it.sutra },
        )
        return DerivationResult(initial, cleanFinal, apps, emptyList())
            .completeSvara(SvaraContext.from(final))
    }

    private fun processIt(state: DerivationState): DerivationResult = itProcessingEngine.derive(
        state,
        DerivationConfig(validateFinalItProcessing = false, computeSvara = false),
    )

    private fun app(sutra: DerivationSutra, before: DerivationState, after: DerivationState, explanation: String): DerivationApplication =
        DerivationApplication(
            sutra = sutra.sutra, role = sutra.role, action = sutra.action, scope = sutra.scope,
            trace = sutra.renderTrace(), before = before, after = after, explanation = explanation
        )

}
