package dev.panini.derivation

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaResolution
import dev.panini.analysis.SamasaAlternative
import dev.panini.analysis.SamasaTransformationOperation
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.ashtadhyayi.vartika.adhyaya2.pada1.ArthenaNityasamasaVartika
import dev.panini.ashtadhyayi.vartika.adhyaya2.pada2.BhraturJyayasahVartika
import dev.panini.ashtadhyayi.vartika.adhyaya2.pada2.PraharanarthebhyashCaVartika
import dev.panini.ashtadhyayi.vartika.adhyaya2.pada2.RtunakshatranamAnupurvyenaVartika
import dev.panini.ashtadhyayi.adhyaya2.pada1.*
import dev.panini.ashtadhyayi.adhyaya2.pada2.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.ashtadhyayi.adhyaya1.pada2.GostriyorUpasarjanasyaSutra
import dev.panini.ashtadhyayi.adhyaya5.pada4.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.core.SamasantaAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.SubantaDerivationRequest
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.toVarnas
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.UniversalSamasaTransformation
import dev.panini.sutra.SamasaRulePhase
import dev.panini.sutra.Sutra

/**
 * Input request for compound derivation.
 *
 * Each [SamasaPada] carries the upadesha (base stem) of the member and its [Vibhakti]
 * — the grammatical case it bears in the laukika vigraha. This drives Sūtra selection
 * without any surface-string heuristics.
 *
 * Example — rājapuruṣaḥ (षष्ठी Tatpuruṣa):
 *   padas = [SamasaPada("राज", Vibhakti.SASTHI), SamasaPada("पुरुष", Vibhakti.PRATHAMA)]
 *   type  = SamasaType.TATPURUSA
 */
data class SamasaDerivationRequest(
    val padas: List<SamasaPada>,
    val type: SamasaType,
    val outputLinga: Linga? = null,
    val outputVacana: Vacana? = null,
    val semanticRelations: Set<SamasaSemanticRelation> = emptySet(),
    val strictSemantics: Boolean = false,
    val outputVibhakti: Vibhakti? = null,
)

/**
 * Concrete, rule-driven Nominal Compound (Samāsa) Derivation Engine.
 *
 * Pipeline:
 *   1. Build [SamasaRuleContext] from input [SamasaPada]s.
 *   2. Select the correct classification Sūtra by [Vibhakti] of the pūrvapada (no string heuristics).
 *   3. Apply the Sūtra → get [SamasaRuleResult.Formed] compound stem.
 *   4. Run Sandhi joining on the stem sequence via [SandhiEngine].
 *   5. Apply Sūtras 1.2.46 and 2.4.71 for Prātipadika assignment and Sup-lopa via [DerivationEngine].
 *   6. Decline the compound Prātipadika via [SubantaEngine] (Prathama Vibhakti pipeline).
 *   7. Build final [DerivationResult] with [SamasaResolution] metadata.
 */
class SamasaEngine(
    private val derivationEngine: DerivationEngine = DerivationEngine(Ashtadhyayi.executableSutras),
    private val sandhiEngine: SandhiEngine = SandhiEngine(derivationEngine),
    private val subantaEngine: SubantaEngine = SubantaEngine(derivationEngine),
    private val samasaSutras: List<SamasaSutra> = (Ashtadhyayi.cataloguedSutras + Ashtadhyayi.vartikas).filterIsInstance<SamasaSutra>(),
) {
    fun derive(request: SamasaDerivationRequest): DerivationResult =
        derive(request.padas, request.type, request.outputLinga, request.outputVacana,
            request.semanticRelations, request.strictSemantics, request.outputVibhakti)

    fun derive(
        padas: List<SamasaPada>,
        type: SamasaType,
        outputLinga: Linga? = null,
        outputVacana: Vacana? = null,
        semanticRelations: Set<SamasaSemanticRelation> = emptySet(),
        strictSemantics: Boolean = false,
        outputVibhakti: Vibhakti? = null,
    ): DerivationResult {
        require(padas.isNotEmpty()) { "At least one pada is required for Samāsa derivation." }
        // 2.2.32: a घि member comes first, whichever way the two were named.
        // The seasons, the stars, brothers and weapons have an order of their own (vārttikas on 2.2.34 and 2.2.36).
        val asked = SamasaRuleContext(padas, type, outputLinga, outputVacana, semanticRelations, strictSemantics)
        val own = if (!dev.panini.ashtadhyayi.vartika.VartikaSetting.on) null else RtunakshatranamAnupurvyenaVartika.ordered(asked) ?: BhraturJyayasahVartika.ordered(asked) ?: PraharanarthebhyashCaVartika.ordered(asked)
        (if (own != null) own.takeIf { it != padas } else if (type == SamasaType.DVANDVA) DvandveGhiSutra.ordered(asked) else null)
            ?.let { return derive(it, type, outputLinga, outputVacana, semanticRelations, strictSemantics, outputVibhakti) }

        // 1. Build SamasaRuleContext — the authentic input to all classification Sūtras
        val context = SamasaRuleContext(
            padas = padas,
            samasaType = type,
            outputLinga = outputLinga,
            outputVacana = outputVacana,
            semanticRelations = semanticRelations,
            strictSemantics = strictSemantics,
        )
        validateSemanticLicense(context)
        samasaSutras.firstOrNull { it.samasaPhase == SamasaRulePhase.CLASSIFICATION && (it as Sutra<*, *>).action == dev.panini.sutra.SutraAction.NISHEDHA && it.matches(context) }
            ?.let { it as Sutra<*, *> }?.let { error("${it.number} ${it.text}: ${padas.joinToString(" ") { pada -> pada.upadesha }} is not compounded.") }

        // 2. Select and apply the classification Sūtra driven by purvaPadaVibhakti
        val classificationSutra = selectClassificationSutra(context)
        val classificationResult = formed(classificationSutra, context)
            ?: error("Sūtra ${(classificationSutra as Sutra<*, *>).number} did not form a compound for context: $context")

        // 2.1.17: a ready-made word takes nothing more.
        val transformationSutras = if (classificationSutra === TishthadguprabhrtiniCaSutra) emptyList() else selectTransformationSutras(context, classificationSutra)
        val endingKept = classificationResult.keptCase != null || transformationSutras.any { formed(it, context)?.keptCase != null }
        val prohibitedSutras=matchingSamasantaProhibitions(context)
        var samasaResult = classificationResult
        val transformedMembers = padas.map { it.upadesha }.toMutableList()
        classificationResult.memberEdits.forEach { (index,replacement) -> transformedMembers[index]=replacement }
        var samasantaSuffix=classificationResult.samasantaSuffix.orEmpty()
        var samasantaAffix=classificationResult.samasantaAffix
        var wholeStem: String?=classificationResult.compoundStem.takeIf { classificationResult.wholeStemOverride }
        val transformationResults = transformationSutras.map { sutra ->
            val result = formed(sutra, context) ?: return@map sutra to null
            result.memberEdits.forEach { (index, replacement) ->
                require(index in transformedMembers.indices) { "${(sutra as Sutra<*, *>).number} edits absent samāsa member $index." }
                transformedMembers[index] = replacement
            }
            result.samasantaSuffix?.let { samasantaSuffix=it; samasantaAffix=result.samasantaAffix }
            val composedStem = when {
                result.wholeStemOverride -> result.compoundStem.also { wholeStem=it }
                result.memberEdits.isNotEmpty() -> transformedMembers.joinToString("")+samasantaSuffix
                result.samasantaSuffix!=null -> (wholeStem ?: transformedMembers.joinToString(""))+samasantaSuffix
                else -> result.compoundStem
            }
            samasaResult = result.copy(compoundStem = composedStem)
            sutra to samasaResult
        }

        val applications = mutableListOf<DerivationApplication>()

        // 3. Build initial DerivationState for Sūtras 1.2.46 and 2.4.71
        val initialTerms = padas.mapIndexed { idx, pada ->
            DerivationTerm("pada_$idx", pada.upadesha, TermKind.PRATIPADIKA, upadesha = pada.upadesha)
        }
        val initialState = DerivationState(
            terms = initialTerms,
            samjnas = initialTerms.flatMap {
                listOf(SamjnaAssignment(it.id, Samjna.SAMASA), SamjnaAssignment(it.id, Samjna.PRATIPADIKA))
            }.toSet(),
            stage = DerivationStage.INITIAL
        )
        var currentState = initialState

        // 4. Sūtra 1.2.46 (कृत्तद्धितसमासाश्च): Assign Prātipadika saṃjñā to compound structure
        val sutra1_2_46 = Ashtadhyayi.registry.require("1.2.46") as DerivationSutra
        currentState = executeDerivationSutra(sutra1_2_46, currentState, applications)

        // 5. Sūtra 2.4.71 (सुपो धातुप्रातिपदिकयोः): Sup-lopa — delete internal case affixes
        val sutra2_4_71 = Ashtadhyayi.registry.require("2.4.71") as DerivationSutra
        currentState = executeDerivationSutra(sutra2_4_71, currentState, applications)

        // 6. Record classification Sūtra application in the trace
        val classificationSutraObj = classificationSutra as Sutra<*, *>
        applications.add(
            DerivationApplication(
                sutra = classificationSutraObj.number,
                role = classificationSutraObj.role,
                action = classificationSutraObj.action,
                scope = classificationSutraObj.scope,
                trace = classificationSutraObj.text,
                before = currentState,
                after = currentState,
                explanation = classificationResult.explanation,
            )
        )

        transformationResults.forEach { (sutra, result) ->
            if (result == null) return@forEach
            val sutraObj = sutra as Sutra<*, *>
            val before = currentState
            currentState = applySamasaRuleResult(currentState, result, sutraObj.number)
            applications.add(
                DerivationApplication(
                    sutra = sutraObj.number,
                    role = sutraObj.role,
                    action = sutraObj.action,
                    scope = sutraObj.scope,
                    trace = sutraObj.text,
                    before = before,
                    after = currentState,
                    explanation = result.explanation,
                )
            )
        }

        // Rules following the primary samāsa designation can govern member
        // order (2.2.30 ff.) or the collective interpretation of a dvandva
        // (2.4.1 ff.).  They belong in the derivation trace, but must never
        // replace 2.2.29 as the classification rule.
        val postClassificationSutras = selectPostClassificationSutras(context, classificationSutra, transformationSutras)
        postClassificationSutras.forEach { sutra ->
                val sutraObj = sutra as Sutra<*, *>
                val result = formed(sutra, context)
                result?.memberEdits?.forEach { (index, replacement) -> transformedMembers[index] = replacement }
                val before = currentState
                if (result != null) currentState = applySamasaRuleResult(currentState, result, sutraObj.number)
                applications.add(
                    DerivationApplication(
                        sutra = sutraObj.number,
                        role = sutraObj.role,
                        action = sutraObj.action,
                        scope = sutraObj.scope,
                        trace = sutraObj.text,
                        before = before,
                        after = currentState,
                        explanation = result?.explanation ?: sutraObj.text,
                    )
                )
            }

        val rawStem = wholeStem?.plus(samasantaSuffix) ?: transformedMembers.joinToString(" ")+samasantaSuffix
        val hasPriorStemTransformation = transformationSutras.any { it.samasaPhase == SamasaRulePhase.STEM_TRANSFORMATION }
        if (type != SamasaType.ALUK_TATPURUSA) {
            val nLopa = Ashtadhyayi.registry.require("8.2.7") as DerivationSutra
            while (nLopa.matches(currentState)) {
                currentState = executeDerivationSutra(nLopa, currentState, applications)
            }
        }
        val effectiveMembers = currentState.terms
            .filter { it.id.startsWith("pada_") }
            .map { it.surface }

        val sandhiRes = materializeSamasaStem(rawStem, padas, type, hasPriorStemTransformation, applications, effectiveMembers,
            samasantaAffix == SamasantaAffix.KAP, endingKept, SamasaSemanticRelation.PROPER_NAME in semanticRelations)

        val joinedStem = normalizeCompoundPhonology(sandhiRes, currentState, applications)

        // 9. Decline the compound Prātipadika via SubantaEngine (Pāṇinian Subanta pipeline)
        val collectiveByRule = type == SamasaType.DVANDVA && SamasaSemanticRelation.COLLECTIVE in semanticRelations
        val readyMade = transformationResults.firstOrNull { (sutra, _) -> (sutra as Sutra<*, *>).number == "5.4.77" }?.second
        val (defaultVibhakti, vacana, linga) = subantaParams(
            type,
            padas,
            outputLinga,
            outputVacana,
            strictSemantics,
            semanticRelations,
            collectiveByRule,
        ).let { asGiven(it, postClassificationSutras, context) }.let { (vibhakti, vacana, inferred) ->
            // 2.4.29 रात्राह्नाहाः पुंसि and 2.4.30 अपथं नपुंसकम्; 5.4.77 gives its ready-made words their gender and number.
            val stated = when {
                type == SamasaType.DVANDVA && transformationSutras.any { it.number == "5.4.87" } && postClassificationSutras.none { it.number == "2.4.28" } -> Linga.PUMS
                transformationSutras.any { it.number == "5.4.72" } && ApathamNapumsakamSutra.matches(context) -> Linga.NAPUMSAKA
                readyMade?.linga != null -> readyMade.linga
                type == SamasaType.AVYAYIBHAVA -> Linga.NAPUMSAKA
                else -> null
            }
            if (stated != null) Triple(vibhakti, outputVacana ?: readyMade?.vacana ?: vacana, stated) else Triple(vibhakti, vacana, if (type != SamasaType.DVIGU || strictSemantics || outputLinga != null || padas.last().linga != null) inferred
                else if (RatrahnahahPumsiSutra.matches(context)) Linga.PUMS
                else if (SaNapumsakamSutra.isFeminine(context)) Linga.STRI else inferred)
        }
        val normalizedStem = inGender(joinedStem, linga, context, applications)
        // त्रिलोकी: ङीप् by 4.1.21; त्रिफला is in the अजादि list of 4.1.4.
        // A बहुव्रीहि of a feminine thing takes टाप् after अ (4.1.4): दक्षिणपूर्वा.
        val feminine = if ((type == SamasaType.BAHUVRIHI || ArthenaNityasamasaVartika.names(context)) && linga == Linga.STRI && normalizedStem.toVarnas().lastOrNull() == Svara.A)
            StriPratyayaEngine().derive(StriPratyayaRequest(normalizedStem, Samjna.TAP))
        else if (type == SamasaType.DVIGU && linga == Linga.STRI && padas.last().linga == null && normalizedStem.toVarnas().lastOrNull() == Svara.A)
            StriPratyayaEngine().derive(StriPratyayaRequest(normalizedStem, if (padas.last().upadesha == "फल") Samjna.TAP else Samjna.NIP, environments = setOf(DerivationalEnvironment.DVIGU))) else null
        feminine?.let { applications.addAll(it.applications) }
        val vibhakti = outputVibhakti ?: defaultVibhakti
        val subantaResult = subantaEngine.derive(
            SubantaDerivationRequest(
                feminine?.final?.surface ?: normalizedStem,
                vibhakti,
                vacana,
                linga,
                stemFormation = padas.last().stemFormation.takeIf { linga == padas.last().linga && type != SamasaType.BAHUVRIHI }
                    ?: NominalStemFormation.AP.takeIf { type != SamasaType.DVIGU && feminine != null } ?: NominalStemFormation.UNSPECIFIED,
                compoundHeadUpadesha = padas.last().upadesha,
                samasaType = type,
            )
        )
        applications.addAll(subantaResult.applications)

        // उत्तरपदभूतानां त्यदादीनामकृतसन्धीनामादेशाः (vārttika on 7.2.107): a pronoun at the end is declined first and joined after: परमाहम्, परमायम्, परमानेन.
        val finalSurface = if (type in setOf(SamasaType.KARMADHARAYA, SamasaType.TATPURUSA) && padas.last().upadesha in PRONOUNS)
            subantaEngine.derive(SubantaDerivationRequest(padas.last().upadesha, vibhakti, vacana, outputLinga ?: padas.last().linga ?: Linga.PUMS)).also { applications.addAll(it.applications) }.final.surface
                .let { word -> joinCompoundMembers(padas.dropLast(1).map { it.upadesha } + word, applications) }
        else subantaResult.final.surface
        val finalSubantaSvara = subantaResult
        val alternatives = optionalAlternatives(
            context=context,
            classificationResult=classificationResult,
            selected=transformationSutras + postClassificationSutras,
            type=type,
            padas=padas,
            vibhakti=vibhakti,
            vacana=vacana,
            linga=linga,
            primaryStem=normalizedStem,
            primarySurface=finalSurface,
        )
        val finalState = currentState.copy(
            terms = listOf(DerivationTerm("samasa-final", finalSurface, TermKind.PRATIPADIKA, upadesha = finalSurface)),
            stage = DerivationStage.FINAL,
            appliedSutras = initialState.appliedSutras + applications.map { it.sutra },
            svaraNimittas = finalSubantaSvara.final.svaraNimittas,
            svaraAssignments = finalSubantaSvara.final.svaraAssignments,
        )

        val resolution = SamasaResolution(
            type = type,
            laukikaVigraha = padas.joinToString(" ") { it.upadesha },
            alaukikaVigraha = padas.joinToString(" + ") { it.upadesha },
            purvaPada = padas.first().upadesha,
            uttaraPada = padas.getOrElse(1) { padas.last() }.upadesha,
            classificationSutra = classificationSutraObj.number,
            compoundStem = normalizedStem,
            transformationSutras = transformationSutras.map { (it as Sutra<*, *>).number },
            supLopaSutras = applications.map { it.sutra }.filter { it == "2.4.71" }.distinct(),
            sandhiSutras = applications.map { it.sutra }.filter { it.startsWith("6.1.") || it.startsWith("8.") }.distinct(),
            inflectionSutras = subantaResult.applications.map { it.sutra }.distinct(),
            alternatives = alternatives,
            operations = transformationResults.mapNotNull { (sutra,result) -> result?.let {
                SamasaTransformationOperation(
                    sutra=(sutra as Sutra<*,*>).number,
                    memberEdits=it.memberEdits,
                    samasantaSuffix=it.samasantaSuffix,
                    samasantaAffix=it.samasantaAffix,
                    wholeStemOverride=it.compoundStem.takeIf { _ -> it.wholeStemOverride },
                )
            } },
            prohibitedSutras=prohibitedSutras.map { it.number },
        )

        return DerivationResult(
            initial = initialState,
            final = finalState,
            applications = applications,
            events = emptyList(),
            svaraResult = finalSubantaSvara.svaraResult,
            samasaResolution = resolution,
        )
    }

    /**
     * Returns the (Vibhakti, Vacana, Linga) triple for the final Subanta declension of a compound.
     * These are API defaults, not a restriction to nominative compound usage.
     * An explicit output case is applied by the caller after these defaults.
     * - Avyayibhāva: invariable — Prathama Ekavacana Napumsaka (ends in म्)
     * - Tatpuruṣa / Bahuvrihi: Prathama Ekavacana Pumliṅga (ends in ः)
     * - Dvandva: Prathama Dvivacana for 2 members (ौ), Bahuvacana for 3+ (ाः)
     */
    private val PRONOUNS = setOf("अस्मद्", "युष्मद्", "इदम्", "अदस्", "तद्", "यद्", "एतद्", "त्यद्", "किम्")

    private fun subantaParams(
        type: SamasaType,
        padas: List<SamasaPada>,
        outputLinga: Linga?,
        outputVacana: Vacana?,
        strictSemantics: Boolean,
        semanticRelations: Set<SamasaSemanticRelation>,
        collectiveByRule: Boolean,
    ): Triple<Vibhakti, Vacana, Linga> {
        val count = padas.size
        val declaredLinga = outputLinga ?: padas.lastOrNull()?.linga
        val declaredVacana = outputVacana ?: padas.lastOrNull()?.vacana
        if (collectiveByRule) {
            return Triple(Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.NAPUMSAKA)
        }

        val inferred = when (type) {
            SamasaType.AVYAYIBHAVA, SamasaType.DVIGU ->
                Triple(Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.NAPUMSAKA)
            SamasaType.MAYURAVYAMSAKADI ->
                Triple(Vibhakti.PRATHAMA, Vacana.EKAVACANA, declaredLinga ?: Linga.PUMS)
            SamasaType.TATPURUSA, SamasaType.BAHUVRIHI, SamasaType.KARMADHARAYA, SamasaType.NAN_TATPURUSA, SamasaType.UPAPADA_TATPURUSA, SamasaType.ALUK_TATPURUSA ->
                Triple(Vibhakti.PRATHAMA, Vacana.EKAVACANA, declaredLinga ?: Linga.PUMS)
            SamasaType.DVANDVA ->
                if (count == 2 && SamasaSemanticRelation.MANY_OF_EACH !in semanticRelations) Triple(Vibhakti.PRATHAMA, Vacana.DVIVACANA, declaredLinga ?: Linga.PUMS)
                else Triple(Vibhakti.PRATHAMA, Vacana.BAHUVACANA, declaredLinga ?: Linga.PUMS)
        }
        if (strictSemantics) {
            val strictDefaults = when (type) {
                SamasaType.AVYAYIBHAVA, SamasaType.DVIGU ->
                    Triple(Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.NAPUMSAKA)
                SamasaType.DVANDVA -> if (SamasaSemanticRelation.COLLECTIVE in semanticRelations) {
                    Triple(Vibhakti.PRATHAMA, Vacana.EKAVACANA, Linga.NAPUMSAKA)
                } else {
                    Triple(Vibhakti.PRATHAMA, outputVacana ?: if (count == 2) Vacana.DVIVACANA else Vacana.BAHUVACANA, requireNotNull(outputLinga))
                }
                else -> Triple(Vibhakti.PRATHAMA, outputVacana ?: Vacana.EKAVACANA, requireNotNull(outputLinga))
            }
            return strictDefaults
        }
        return Triple(
            inferred.first,
            declaredVacana ?: inferred.second,
            declaredLinga ?: inferred.third,
        )
    }

    /** What the sūtra makes, with the ending the first member keeps (6.3.1). */
    private fun formed(sutra: Any, context: SamasaRuleContext): SamasaRuleResult.Formed? {
        val result = (sutra as Sutra<SamasaRuleContext, SamasaRuleResult>).apply(context) as? SamasaRuleResult.Formed ?: return null
        val case = result.keptCase ?: return result
        val first = context.purvaPada
        val word = subantaEngine.derive(SubantaDerivationRequest(first.upadesha, case, first.vacana ?: Vacana.EKAVACANA, first.linga ?: Linga.PUMS, stemFormation = first.stemFormation)).final.surface.toVarnas()
        // A final visarga is only what a pause makes of स् (8.3.15): वाचोयुक्ति.
        val kept = if (word.last() == Ayogavaha.VISARGA) word.dropLast(1) + Vyanjana.SA else word
        return result.copy(memberEdits = result.memberEdits + (0 to kept.toDevanagari()))
    }

    /** 1.2.47 before the endings come, so that they see the short vowel (ब्राह्मणसेनम्); and अश्ववडव, whose second member takes the gender of the first (2.4.27). */
    private fun inGender(stem: String, linga: Linga, context: SamasaRuleContext, applications: MutableList<DerivationApplication>): String {
        val last = stem.toVarnas().last()
        if (context.samasaType !in setOf(SamasaType.TATPURUSA, SamasaType.DVANDVA) || last !is Svara || context.padas.last().linga != Linga.STRI) return stem
        if (linga == Linga.PUMS && PurvavadAshvavadavauSutra.matches(context)) return (stem.toVarnas().dropLast(1) + Svara.A).toDevanagari()
        val state = DerivationState(listOf(DerivationTerm("samasa-stem", stem, TermKind.PRATIPADIKA, upadesha = stem)), context = DerivationalContext(rupa = Rupa(linga = linga)))
        val rule = dev.panini.ashtadhyayi.adhyaya1.pada2.HrasvoNapumsakePratipadikasyaSutra
        return if (rule.matches(state)) executeDerivationSutra(rule, state, applications).terms.single().surface else stem
    }

    /** Number and gender as the sūtras of 2.4 give them. */
    private fun asGiven(inferred: Triple<Vibhakti, Vacana, Linga>, rules: List<Any>, context: SamasaRuleContext): Triple<Vibhakti, Vacana, Linga> =
        rules.mapNotNull { formed(it, context) }.fold(inferred) { (vibhakti, vacana, linga), rule -> Triple(vibhakti, rule.vacana ?: vacana, rule.linga ?: linga) }

    /** The sounds at the end of a first member that 8.2.39 and 8.4.55 fit to the next: जगद्गुरु, सत्पुरुष. */
    private val padaFinalStops = setOf(Vyanjana.TA, Vyanjana.THA, Vyanjana.DA, Vyanjana.DHA, Vyanjana.KA, Vyanjana.GA, Vyanjana.TTA, Vyanjana.DDA, Vyanjana.PA, Vyanjana.BA, Vyanjana.BHA)

    /**
     * The first member is a pada, its lost ending notwithstanding (1.1.62), so its end is shaped as before भ्याम् (1.4.17): वाच् → वाग्, दिश् → दिग्, मधुलिह् → मधुलिड्.
     */
    private fun padaForm(member: String, hasNext: Boolean, applications: MutableList<DerivationApplication>): String {
        if (!hasNext || member.toVarnas().lastOrNull() !in setOf(Vyanjana.CA, Vyanjana.JA, Vyanjana.SHA, Vyanjana.HA)) return member
        val word = subantaEngine.derive(SubantaDerivationRequest(member, Vibhakti.TRTIYA, Vacana.DVIVACANA, Linga.PUMS))
        val varnas = word.final.surface.toVarnas()
        if (varnas.takeLast(4).toDevanagari() != "भ्याम्") return member
        applications += word.applications.filter { it.sutra.startsWith("8.2.") }
        return varnas.dropLast(4).toDevanagari()
    }

    private fun joinCompoundMembers(
        members: List<String>,
        applications: MutableList<DerivationApplication>,
        numeralBoundaries: Set<Int> = emptySet(),
        /** The first member stands with its ending: its स् is of an affix, and 8.3.41 leaves it alone (होतुःपुत्र). */
        endingKept: Boolean = false,
        /** The compound is a name, as 8.4.3 needs (खुरणस्). */
        isName: Boolean = false,
    ): String {
        val nonEmptyMembers=members.filter { it.isNotEmpty() }
        if(nonEmptyMembers.isEmpty()) return ""
        var result = padaForm(nonEmptyMembers.first(), nonEmptyMembers.size > 1, applications)
        var resultVarnas = result.toVarnas()
        for ((index, next) in nonEmptyMembers.drop(1).withIndex()) {
            val nextVarnas = next.toVarnas()
            val inName = if (isName && resultVarnas.lastOrNull() is Svara && nextVarnas.firstOrNull() is Vyanjana) sandhiEngine.joinSamasaMembers(result, next, leftIsUttarapada = index > 0,
                environments = setOf(DerivationalEnvironment.SAMJNA)).takeIf { made -> made.applications.any { it.sutra == "8.4.3" } } else null
            // Preserve vowel/s-final processing; expand consonant boundaries
            // only where the member's grammatical numeral designation licenses it.
            // A final र् has work to do only before खर् (8.3.15): चतुष्कपाल, but चतुर्युग.
            val visarga = resultVarnas.lastOrNull() == Vyanjana.SA || resultVarnas.lastOrNull() == Vyanjana.MA && nextVarnas.firstOrNull() is Vyanjana ||
                // 8.3.84 मातृपितृभ्यां स्वसा.
                result in setOf("मातृ", "पितृ") && next == "स्वसृ" || resultVarnas.lastOrNull() == Vyanjana.RA &&
                nextVarnas.firstOrNull()?.let { Ashtadhyayi.pratyaharaEngine.contains(dev.panini.pratyahara.Pratyahara.KHAR, it) } == true ||
                // 8.3.82: अग्नीषोमौ, अग्निष्टोमः.
                result in setOf("अग्नि", "अग्नी") && next in setOf("स्तुत्", "स्तोम", "सोम")
            if (nextVarnas.firstOrNull() is Svara || visarga || inName != null) {
                // After the first boundary the left member is the uttarapada of the members before it.
                val joined = inName ?: if (visarga && !(endingKept && index == 0))
                    sandhiEngine.joinSamasaMembers(result, next, leftIsUttarapada = index > 0)
                else sandhiEngine.join(result, next)
                result = joined.final.surface
                resultVarnas = joined.final.terms.flatMap { it.varnas }
                // The last member is a stem still: its own स् has not met a pause (दुर्मनस्).
                if (nextVarnas.lastOrNull() == Vyanjana.SA && resultVarnas.lastOrNull() != Vyanjana.SA) {
                    resultVarnas = resultVarnas.dropLast(1) + Vyanjana.SA
                    result = resultVarnas.toDevanagari()
                }
                applications.addAll(joined.applications)
            } else if (nextVarnas.firstOrNull() is Vyanjana && resultVarnas.lastOrNull().let { it is Vyanjana && (index in numeralBoundaries || it in padaFinalStops) }) {
                val joined = sandhiEngine.joinConsonantBoundary(result, nextVarnas.toDevanagari())
                result = joined.final.surface
                resultVarnas = joined.final.terms.flatMap { it.varnas }
                applications.addAll(joined.applications)
            } else {
                resultVarnas = resultVarnas + nextVarnas
                result = resultVarnas.toDevanagari()
            }
        }
        return result
    }

    private fun materializeSamasaStem(
        rawStem: String,
        padas: List<SamasaPada>,
        type: SamasaType,
        hasPriorStemTransformation: Boolean,
        applications: MutableList<DerivationApplication>,
        effectiveMembers: List<String>? = null,
        hasSamasantaKap: Boolean = false,
        endingKept: Boolean = false,
        isName: Boolean = false,
    ): String {
        val rawPadasConcat=padas.joinToString(""){it.upadesha}
        // A given numeral is सङ्ख्या without being named so: षट्कपालम्.
        /** अहन् as the first member: अहर्गण (8.2.69), but रुँ before रूप, रात्रि and रथन्तर (vārttika on 8.2.68). */
        fun ahanAsPada(index: Int, surface: String) = if (index < padas.lastIndex && type != SamasaType.ALUK_TATPURUSA && padas[index].upadesha == "अहन्" && surface in setOf("अह", "अहन्"))
            if (padas[index + 1].upadesha in setOf("रूप", "रात्रि", "रात्र", "रथन्तर")) "अहस्" else "अहर्"
            // पुंस् ends in a cluster, whose last goes at the end of a pada (8.2.23): पुंगवः, पुंस्कोकिलः.
            else if (index < padas.lastIndex && type != SamasaType.ALUK_TATPURUSA && surface in setOf("पुंस्", "पुम्स्")) "पुम्" else null
        val numerals=padas.indices.filter { Samjna.SANKHYA in padas[it].samjnas || dev.panini.sankhya.PrimitiveSankhya.fromPratipadika(padas[it].upadesha)!=null }.toSet()
        val members=(effectiveMembers ?: padas.map { it.upadesha }).mapIndexed { index,surface ->
            val varnas=surface.toVarnas()
            ahanAsPada(index, surface) ?: if(index<padas.lastIndex && type!=SamasaType.ALUK_TATPURUSA && varnas.lastOrNull()==Vyanjana.NA)
                varnas.dropLast(1).toDevanagari() else surface
        }
        return if(rawStem.contains(" ")) {
            val parts=rawStem.split(" ").mapIndexed { index, part ->
                val varnas=part.toVarnas()
                ahanAsPada(index, part) ?: if(index<padas.lastIndex && padas[index].upadesha == "नञ्") part
                // 8.3.39 इणः षः: प्रियसर्पिष्क.
                else if(index==padas.lastIndex && hasSamasantaKap && varnas.size > 4 && varnas[varnas.size-3]==Vyanjana.SA && varnas[varnas.size-4] in setOf(Svara.I,Svara.U)) (varnas.dropLast(3)+listOf(Vyanjana.SSA,Vyanjana.KA,Svara.A)).toDevanagari()
                else if(index<padas.lastIndex && type!=SamasaType.ALUK_TATPURUSA && varnas.lastOrNull()==Vyanjana.NA)
                    varnas.dropLast(1).toDevanagari() else part
            }
            // The नुट् of 6.3.74 belongs to the member after नञ्: अनन्त.
            if (parts.size > 1 && padas.first().upadesha == "नञ्" && parts[0] == "अन्")
                joinCompoundMembers(listOf((parts[0].toVarnas() + parts[1].toVarnas()).toDevanagari()) + parts.drop(2), applications)
            else joinCompoundMembers(parts,applications, numerals, endingKept, isName)
        } else if(hasSamasantaKap && hasPriorStemTransformation) rawStem
        else if(rawStem==rawPadasConcat || hasSamasantaKap){
            val res=joinCompoundMembers(members,applications, numerals)
            if(hasSamasantaKap){
                val varnas=res.toVarnas()
                (if(varnas.lastOrNull()==Ayogavaha.VISARGA)
                    varnas.dropLast(1)+listOf(Vyanjana.SA,Vyanjana.KA,Svara.A)
                // 8.3.39 इणः षः: प्रियसर्पिष्क.
                else if(varnas.lastOrNull()==Vyanjana.SA && varnas.getOrNull(varnas.size-2) in setOf(Svara.I,Svara.U)) varnas.dropLast(1)+listOf(Vyanjana.SSA,Vyanjana.KA,Svara.A)
                else varnas+listOf(Vyanjana.KA,Svara.A)).toDevanagari()
            }else res
        }
        else rawStem
    }

    /** Apply internal compound phonology through registered derivation rules. */
    private fun normalizeCompoundPhonology(
        stem: String,
        template: DerivationState,
        applications: MutableList<DerivationApplication>,
    ): String {
        var state = template.copy(
            terms = listOf(
                DerivationTerm(
                    id = "samasa-stem",
                    surface = stem,
                    kind = TermKind.PRATIPADIKA,
                    upadesha = stem,
                ),
            ),
            stage = DerivationStage.PADA_FORMED,
        )
        for (number in listOf("8.4.45", "8.4.58", "8.4.40", "8.4.60")) {
            val rule = Ashtadhyayi.registry.require(number) as DerivationSutra
            while (rule.matches(state)) {
                state = executeDerivationSutra(rule, state, applications)
            }
        }
        return state.terms.single().surface
    }

    private fun applySamasaRuleResult(
        state: DerivationState,
        result: SamasaRuleResult.Formed,
        sutra: String,
    ): DerivationState {
        var changed = state
        result.memberEdits.forEach { (index, replacement) ->
            val term = changed.terms.getOrNull(index) ?: return@forEach
            if (term.surface != replacement) {
                changed = changed.replaceWholeTermSurface(term.id, replacement, sutra)
            }
        }
        result.samasantaSuffix?.takeIf { it.isNotEmpty() }?.let { suffix ->
            val id = "samasanta-$sutra"
            if (changed.terms.none { it.id == id }) {
                changed = changed.addTerm(
                    result.samasantaAffix?.term(id)?.copy(createdBySutra = sutra)
                        ?: DerivationTerm(id, suffix, TermKind.PRATYAYA, upadesha = suffix, createdBySutra = sutra),
                )
            }
        }
        if (result.wholeStemOverride) {
            val first = changed.terms.first()
            changed = changed.replaceWholeTermSurface(first.id, result.compoundStem, sutra)
            val replacement = changed.terms.first().copy(upadesha = result.compoundStem)
            changed = changed.copy(terms = listOf(replacement))
        }
        return changed
    }

    private fun optionalAlternatives(
        context: SamasaRuleContext,
        classificationResult: SamasaRuleResult.Formed,
        selected: List<Sutra<SamasaRuleContext, SamasaRuleResult>>,
        type: SamasaType,
        padas: List<SamasaPada>,
        vibhakti: Vibhakti,
        vacana: Vacana,
        linga: Linga,
        primaryStem: String,
        primarySurface: String,
    ): List<SamasaAlternative> {
        val optional=selected.filter { it.optional }
        // Options not taken by default (2.4.25), and a second gender (2.4.31).
        val declined=samasaSutras.filter { !it.takenByDefault && (it.samasaType == type) && it.matches(context) }.map { it as Sutra<SamasaRuleContext,SamasaRuleResult> }
        val orLinga=selected.firstNotNullOfOrNull { formed(it, context)?.orLinga }
        val competitors=matchingOptionalCompetitors(context,selected)
        if(optional.isEmpty() && competitors.isEmpty() && declined.isEmpty() && orLinga==null) return emptyList()
        val kap=SesadVibhasaCanonicalSutra as Sutra<SamasaRuleContext, SamasaRuleResult>
        val shortening=GostriyorUpasarjanasyaSutra as Sutra<SamasaRuleContext, SamasaRuleResult>
        val omittedSelections=(1 until (1 shl optional.size)).map { omittedMask ->
            selected.filter { rule -> rule !in optional || omittedMask and (1 shl optional.indexOf(rule))==0 }
                // Without कप्, 7.4.14 no longer keeps the vowel long: बहुखट्वः.
                .let { kept -> if (kap in selected && kap !in kept && shortening !in kept && GostriyorUpasarjanasyaSutra.matchesWithoutKap(context)) kept + shortening else kept }
        }
        val competitorSelections=competitors.map { competitor ->
            selected.filter { it.samasaPhase!=competitor.samasaPhase }+competitor
        }
        val branches=((omittedSelections+competitorSelections+declined.map { selected + it }).distinctBy { rules -> rules.map { it.number } }.map { it to null as Linga? } + listOfNotNull(orLinga?.let { selected to it })).map { (retained, other) ->
            // A sūtra of 2.4 left out leaves the number and gender the members give.
            val (branchVacana, branchLinga) = if (other != null) vacana to other
                else if (retained.filter { it.samasaPhase == SamasaRulePhase.NUMBER_GENDER } == selected.filter { it.samasaPhase == SamasaRulePhase.NUMBER_GENDER }) vacana to linga
                else {
                    val rest = samasaSutras.filter { (it.samasaType == type || it is UniversalSamasaTransformation) && it.samasaPhase == SamasaRulePhase.NUMBER_GENDER && !(it as Sutra<*, *>).optional && it.matches(context) }
                        .maxByOrNull { it.samasaPriority }
                    asGiven(subantaParams(type, padas, context.outputLinga, context.outputVacana, context.strictSemantics, context.semanticRelations, false), listOfNotNull(rest) + retained, context).let { it.second to it.third }
                }
            var formed=classificationResult
            val branchMembers=padas.map { it.upadesha }.toMutableList()
            var branchSuffix=""
            var branchAffix: SamasantaAffix?=null
            var branchWhole: String?=null
            retained.forEach { rule ->
                val next=formed(rule, context) ?: return@forEach
                next.memberEdits.forEach { (index,replacement) -> branchMembers[index]=replacement }
                next.samasantaSuffix?.let { branchSuffix=it; branchAffix=next.samasantaAffix }
                val composed=when {
                    next.wholeStemOverride -> next.compoundStem.also { branchWhole=it }
                    next.memberEdits.isNotEmpty() -> branchMembers.joinToString("")+branchSuffix
                    next.samasantaSuffix!=null -> (branchWhole ?: branchMembers.joinToString(""))+branchSuffix
                    else -> next.compoundStem
                }
                formed=next.copy(compoundStem=composed)
            }
            val scratch=mutableListOf<DerivationApplication>()
            val rawBranch=branchWhole?.plus(branchSuffix) ?: branchMembers.joinToString(" ")+branchSuffix
            val materialized = materializeSamasaStem(
                rawBranch,
                padas,
                type,
                retained.any { it.samasaPhase == SamasaRulePhase.STEM_TRANSFORMATION },
                scratch,
                hasSamasantaKap = branchAffix == SamasantaAffix.KAP,
                endingKept = classificationResult.keptCase != null || retained.any { formed(it, context)?.keptCase != null },
                isName = SamasaSemanticRelation.PROPER_NAME in context.semanticRelations,
            )
            val stem = inGender(normalizeCompoundPhonology(
                materialized,
                DerivationState(listOf(DerivationTerm("samasa-alternative", materialized, TermKind.PRATIPADIKA))),
                scratch,
            ), branchLinga, context, scratch)
            val surface = subantaEngine.derive(
                SubantaDerivationRequest(
                    stem,
                    vibhakti,
                    branchVacana,
                    branchLinga,
                    stemFormation = padas.last().stemFormation.takeIf { branchLinga == padas.last().linga } ?: NominalStemFormation.UNSPECIFIED,
                    compoundHeadUpadesha = padas.last().upadesha,
                    samasaType = type,
                ),
            ).final.surface
            SamasaAlternative(stem,surface,retained.map { it.number })
        }
        return (listOf(SamasaAlternative(primaryStem,primarySurface,selected.map { it.number }))+branches)
            .distinctBy { Triple(it.compoundStem,it.surface,it.transformationSutras) }
    }

    private fun validateSemanticLicense(context: SamasaRuleContext) {
        if (!context.strictSemantics) return
        val required = buildSet {
            add(SamasaSemanticRelation.SAMARTHYA)
            add(
                when (context.samasaType) {
                    SamasaType.AVYAYIBHAVA -> SamasaSemanticRelation.INDECLINABLE_RELATION
                    SamasaType.KARMADHARAYA -> SamasaSemanticRelation.QUALIFIER_QUALIFIED
                    SamasaType.BAHUVRIHI -> SamasaSemanticRelation.EXTERNAL_REFERENT
                    SamasaType.DVANDVA -> SamasaSemanticRelation.COORDINATION
                    SamasaType.DVIGU -> SamasaSemanticRelation.NUMERAL_GROUP
                    SamasaType.UPAPADA_TATPURUSA -> SamasaSemanticRelation.UPAPADA_RELATION
                    else -> SamasaSemanticRelation.CASE_RELATION
                },
            )
        }
        val missing = required - context.semanticRelations
        require(missing.isEmpty()) {
            "Samāsa ${context.samasaType} is not semantically licensed; missing: ${missing.joinToString()}."
        }
        if (context.samasaType !in setOf(SamasaType.AVYAYIBHAVA, SamasaType.DVIGU) &&
            !(context.samasaType == SamasaType.DVANDVA && SamasaSemanticRelation.COLLECTIVE in context.semanticRelations)
        ) {
            requireNotNull(context.outputLinga) {
                "Strict samāsa derivation requires outputLinga for ${context.samasaType}; it cannot be inferred from a word list."
            }
        }
    }

    private companion object {
        /** Missing entries are general prohibitions; listed entries have explicit targets. */
        val samasantaProhibitionTargets = (155..159).associate { number ->
            "5.4.$number" to setOf("5.4.151", "5.4.152", "5.4.153", "5.4.154")
        } + ("5.4.89" to setOf("5.4.88")) + ("5.4.90" to setOf("5.4.88")) // they refuse अह्न, not the टच् of 5.4.91: द्व्यहः, पुण्याहः
    }

    /**
     * Selects the Samāsa classification Sūtra dynamically from registered Aṣṭādhyāyī Sūtras.
     */
    private fun selectClassificationSutra(
        context: SamasaRuleContext,
    ): Sutra<SamasaRuleContext, SamasaRuleResult> {
        val candidates = samasaSutras
            .filter {
                val sutra = it as Sutra<*, *>
                (it.samasaType == context.samasaType || (context.samasaType == SamasaType.KARMADHARAYA && it.samasaType == SamasaType.TATPURUSA)) &&
                (context.samasaType == SamasaType.ALUK_TATPURUSA || it.samasaPhase == SamasaRulePhase.CLASSIFICATION) &&
                sutra.action == dev.panini.sutra.SutraAction.VIDHI &&
                sutra.role != dev.panini.sutra.SutraRole.Niyama
            }
            .sortedWith(compareByDescending<SamasaSutra> { !it.isGeneralFallback }.thenByDescending { it.samasaPriority })
        val matched = candidates.firstOrNull { it.matches(context) }

        if (matched != null) return matched as Sutra<SamasaRuleContext, SamasaRuleResult>

        return when (context.samasaType) {
            SamasaType.AVYAYIBHAVA       -> AvyayamVibhaktiSutra
            SamasaType.TATPURUSA         -> selectTatpurusaFallback(context)
            SamasaType.NAN_TATPURUSA      -> NanjSutra
            SamasaType.UPAPADA_TATPURUSA    -> UpapadamAtingSutra
            SamasaType.ALUK_TATPURUSA       -> AlukUttarapadeSutra
            SamasaType.MAYURAVYAMSAKADI     -> MayuravyamsakadayascaSutra
            SamasaType.KARMADHARAYA      -> VisesanamVisesyenaBahulamSutra
            SamasaType.DVIGU             -> SankhyapurvoDviguhSutra
            SamasaType.BAHUVRIHI         -> AnekamAnyapadartheSutra
            SamasaType.DVANDVA           -> CartheDvandvahSutra
        }
    }

    private fun selectTransformationSutras(
        context: SamasaRuleContext,
        classificationSutra: Sutra<SamasaRuleContext, SamasaRuleResult>,
    ): List<Sutra<SamasaRuleContext, SamasaRuleResult>> {
        // 5.4.72 is prāpta-vibhāṣā: for nañ + pathin it restores the otherwise
        // prohibited samāsānta branch of 5.4.71.
        val samasantaRestored = PathoVibhasaSutra.matches(context)
        val matches = samasaSutras
        .asSequence()
        .filter {
            val sutra = it as Sutra<*, *>
            (it is UniversalSamasaTransformation || it.samasaType == context.samasaType || (context.samasaType == SamasaType.KARMADHARAYA && it.samasaType == SamasaType.TATPURUSA) ||
                // 2.1.23 द्विगुश्च: a द्विगु is a तत्पुरुष, so it takes the same samāsāntas (पञ्चगव, द्विरात्र).
                (DvigushCaSutra.matches(context) && it.samasaType == SamasaType.TATPURUSA && it.samasaPhase == SamasaRulePhase.SAMASANTA)) &&
                sutra.number != classificationSutra.number &&
                (it.samasaPhase in setOf(SamasaRulePhase.STEM_TRANSFORMATION, SamasaRulePhase.SAMASANTA) ||
                    (it.samasaPhase == SamasaRulePhase.CLASSIFICATION && sutra.role == dev.panini.sutra.SutraRole.Niyama)) &&
                sutra.role !is dev.panini.sutra.SutraRole.Adhikara &&
                sutra.action != dev.panini.sutra.SutraAction.NISHEDHA
                && (it.samasaPhase != SamasaRulePhase.SAMASANTA || !isSamasantaProhibited(it, context) || samasantaRestored)
        }
        .filter { it.matches(context) }
        .toList()
        return listOf(
            SamasaRulePhase.CLASSIFICATION,
            SamasaRulePhase.STEM_TRANSFORMATION,
            SamasaRulePhase.SAMASANTA,
        )
            .mapNotNull { phase ->
                matches.filter { it.samasaPhase == phase }
                    .maxWithOrNull(compareBy<SamasaSutra> { it.samasaPriority }.thenBy { (it as Sutra<*, *>).kramaValue })
                    ?.let { it as Sutra<SamasaRuleContext, SamasaRuleResult> }
            }.let { chosen ->
                // 1.2.48 shortens the last member along with what is done to the first: दर्शनीयभार्य.
                val shortening = dev.panini.ashtadhyayi.adhyaya1.pada2.GostriyorUpasarjanasyaSutra
                if (shortening in matches && shortening !in chosen && chosen.none { context.padas.lastIndex in formed(it, context)?.memberEdits.orEmpty() }) listOf(shortening) + chosen else chosen
            }
    }

    private fun matchingSamasantaProhibitions(context: SamasaRuleContext) = samasaSutras
        .map { it as Sutra<SamasaRuleContext,SamasaRuleResult> }
        .filter { it.action==dev.panini.sutra.SutraAction.NISHEDHA && (it as SamasaSutra).samasaPhase==SamasaRulePhase.SAMASANTA && it.matches(context) }

    private fun isSamasantaProhibited(candidate: SamasaSutra, context: SamasaRuleContext): Boolean =
        matchingSamasantaProhibitions(context).any { prohibition ->
            val targets = samasantaProhibitionTargets[prohibition.number]
            targets == null || (candidate as Sutra<*, *>).number in targets
        }

    private fun matchingOptionalCompetitors(
        context: SamasaRuleContext,
        selected: List<Sutra<SamasaRuleContext,SamasaRuleResult>>,
    ): List<Sutra<SamasaRuleContext,SamasaRuleResult>> {
        val selectedNumbers=selected.map { it.number }.toSet()
        val replaceablePhases=selected.filter { it.optional }.map { (it as SamasaSutra).samasaPhase }.toSet()
        if(replaceablePhases.isEmpty()) return emptyList()
        return samasaSutras.asSequence()
            .filter { candidate ->
                val sutra=candidate as Sutra<*,*>
                sutra.optional && candidate.takenByDefault && sutra.number !in selectedNumbers && candidate.samasaPhase in replaceablePhases &&
                    (candidate is UniversalSamasaTransformation || candidate.samasaType==context.samasaType || (context.samasaType==SamasaType.KARMADHARAYA && candidate.samasaType==SamasaType.TATPURUSA)) &&
                    (candidate.samasaPhase!=SamasaRulePhase.SAMASANTA || !isSamasantaProhibited(candidate, context) || PathoVibhasaSutra.matches(context)) && candidate.matches(context)
            }
            .map { it as Sutra<SamasaRuleContext,SamasaRuleResult> }
            .toList()
    }

    private fun selectPostClassificationSutras(
        context: SamasaRuleContext,
        classificationSutra: Sutra<SamasaRuleContext, SamasaRuleResult>,
        transformationSutras: List<Sutra<SamasaRuleContext, SamasaRuleResult>>,
    ): List<Sutra<SamasaRuleContext, SamasaRuleResult>> = samasaSutras
        .asSequence()
        .filter {
            val sutra = it as Sutra<*, *>
            (it.samasaType == context.samasaType || it is UniversalSamasaTransformation) && it.takenByDefault && sutra.role !is dev.panini.sutra.SutraRole.Adhikara &&
                sutra.number != classificationSutra.number &&
                transformationSutras.none { selected -> selected.number == sutra.number } &&
                it.samasaPhase in setOf(SamasaRulePhase.MEMBER_ORDERING, SamasaRulePhase.NUMBER_GENDER)
        }
        .filter { it.matches(context) }
        // Number alone (2.4.1) goes along with a sūtra for the gender.
        .groupBy { it.samasaPhase to (it === DvigurEkavacanamSutra) }
        .values
        .mapNotNull { candidates ->
            candidates.maxWithOrNull(
                compareBy<SamasaSutra> { it.samasaPriority }
                    .thenBy { (it as Sutra<*, *>).kramaValue },
            )
        }
        .sortedBy { (it as Sutra<*, *>).kramaValue }
        .map { it as Sutra<SamasaRuleContext, SamasaRuleResult> }

    private fun selectTatpurusaFallback(
        context: SamasaRuleContext,
    ): Sutra<SamasaRuleContext, SamasaRuleResult> = when (context.purvaPadaVibhakti) {
        Vibhakti.DVITIYA   -> DvitIyaSritatitapatitagatatyastapraptapannaihSutra // 2.1.24
        Vibhakti.TRTIYA    -> TrtiyaTatkrtarthenaGunavacanenaSutra // 2.1.30
        Vibhakti.CHATURTHI -> CaturthiTadarthartheSutra // 2.1.36
        Vibhakti.PANCHAMI  -> PancamiBhayenaSutra       // 2.1.37
        Vibhakti.SAPTAMI   -> SaptamiSaundaihSutra       // 2.1.40
        else               -> ShashthiSutra              // 2.2.8 (default — ṣaṣṭhī)
    }

    private fun executeDerivationSutra(
        sutra: DerivationSutra,
        state: DerivationState,
        applications: MutableList<DerivationApplication>,
    ): DerivationState {
        val change = sutra.apply(state)
        val sutraObj = sutra as Sutra<*, *>
        applications.add(
            DerivationApplication(
                sutra = sutraObj.number,
                role = sutraObj.role,
                action = sutraObj.action,
                scope = sutraObj.scope,
                trace = sutraObj.text,
                before = state,
                after = change.state,
                explanation = change.explanation,
            )
        )
        return change.state
    }
}
