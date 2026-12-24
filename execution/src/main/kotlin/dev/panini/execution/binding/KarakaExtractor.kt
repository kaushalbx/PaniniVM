package dev.panini.execution.binding

import dev.panini.core.Karaka
import dev.panini.core.Prayoga
import dev.panini.core.Vibhakti
import dev.panini.core.Vacana
import dev.panini.core.Upasarga
import dev.panini.execution.AmbiguousKarakaBinding
import dev.panini.execution.ExecutionExpression
import dev.panini.analysis.FrameKarakaResolution
import dev.panini.analysis.KarakaInference
import dev.panini.sankhya.SankhyaOperationMarkers
import dev.panini.shiksha.Karmatva
import dev.panini.vyakaranam.ast.AryabhatiyaPada
import dev.panini.vyakaranam.ast.BhutasamkhyaPada
import dev.panini.vyakaranam.ast.KatapayadiPada
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ParyantaRangePada
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SankhyaAbhyasaPada
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SankhyaPuranaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadikaIdentity
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.isRecognizedStriAffix

/**
 * Extracts kāraka bindings from a clause's pādas, delegating:
 * - फल reference resolution to [PhalaResolver]
 * - SubantaPada → ExecutionExpression conversion to [ExpressionBuilder]
 * - Numeric pada decoding and binding to [NumeralPadaBinder]
 *
 * Grammatical case-to-kāraka policy remains owned by the vyākaraṇa package;
 * this object is only responsible for mapping resolved kārakas to execution expressions.
 */
internal object KarakaExtractor {

    /**
     * Extracts kāraka bindings from [padas] within [ctx].
     *
     * Handles all pada varieties (subanta, sankhya, katapayadi, aryabhatiya,
     * bhutasamkhya, samuccita). फल reference resolution is fully delegated to
     * [PhalaResolver]; expression building is delegated to [ExpressionBuilder];
     * numeric pada decoding is delegated to [NumeralPadaBinder].
     */
    internal fun extractKarakas(
        sourcePadas: List<Pada>,
        ctx: BindingContext,
    ): ExtractedBindings {
        // Coordination does not hide its members from modifier/history analysis.
        // Keep source order and original identities for the frame's relations.
        val padas = sourcePadas.flatMap { if (it is SamuccitaSubanta) it.members else listOf(it) }
        val grouped = mutableMapOf<Karaka, MutableList<ExecutionExpression>>()
        val ambiguous = mutableListOf<AmbiguousKarakaBinding>()
        val trace = mutableListOf<String>()
        val historyParticipants = mutableListOf<dev.panini.execution.HistoryParticipant>()
        val nominalBindings = mutableMapOf<dev.panini.execution.NominalOperandRole, ExecutionExpression>()
        var parsedCopularPredicate: dev.panini.execution.CopularPredicate? = null
        val subantas = padas.filterIsInstance<SubantaPada>()
        // आदि or अन्त is a predicate only beside a genitive word and no comparison: elsewhere it is a name.
        fun boundaryPredicate(pada: SubantaPada): Boolean =
            ctx.dhatu.canonicalDhatuIdentity() == CanonicalDhatuIdentity.AS && pada.sup.text == "सुँ" &&
            (pada.pratipadika as? MulaPratipadika)?.lexicalIdentity in setOf(MulaPratipadikaIdentity.ADI, MulaPratipadikaIdentity.ANTA) &&
                subantas.any { it !== pada && it.sup.supports(Vibhakti.SASTHI) } &&
                subantas.none { (it.pratipadika as? MulaPratipadika)?.lexicalIdentity in
                    setOf(MulaPratipadikaIdentity.SAMA, MulaPratipadikaIdentity.NYUNA, MulaPratipadikaIdentity.ADHIKA) }
        val isCopularClause = padas.filterIsInstance<TingantaPada>().any {
            it.canonicalDhatuIdentity() == CanonicalDhatuIdentity.AS
        }
        val phalaPadas = subantas.filter(PhalaReference::isReference)

        // ---- फल resolution (delegated) ---------------------------------------------
        val phalaResolution = PhalaResolver.resolve(phalaPadas, padas, subantas, ctx)
        val karakaReferenceResolution = KarakaReferenceResolver.resolve(padas, subantas, ctx)

        // ---- kāraka inference helpers -----------------------------------------------

        fun inferKarakas(pada: dev.panini.vyakaranam.ast.SupBearingPada): Set<Karaka> {
            val relation = ctx.relationFor(pada)
            if (relation == null) {
                return emptySet()
            }
            relation.primaryOptionalDecision?.takeIf { !it.applied }?.let {
                trace += "Optional designation ${it.sutra} declined; the underlying canonical designation is retained."
            }
            trace += relation.evidence.map { "${it.sutra} ${it.text}: ${it.reason}" }
            if (relation.coexistingKarakas.size > 1 && relation.resolvedVibhakti == null) return emptySet()
            // A diagnosed semantic dependency cannot be repaired by choosing
            // an operation slot from the same written ending.
            if (relation.unresolvedObjectMediators.isNotEmpty()) return emptySet()
            return when (val resolution = relation.resolution) {
                is FrameKarakaResolution.Resolved -> {
                    // A 2.3.15 purpose noun stays non-kāraka in the grammar; it fills the declared result slot of the operation.
                    if (relation.evidence.lastOrNull()?.sutra == "2.3.15" &&
                        ctx.dhatu.operations.any { it.resultBindingKaraka == Karaka.SAMPRADANA }) return setOf(Karaka.SAMPRADANA)
                    // Operation compatibility cannot overturn an established grammatical relation.
                    setOf(resolution.karaka)
                }
                is FrameKarakaResolution.Ambiguous -> resolution.candidates
                is FrameKarakaResolution.Unassigned -> emptySet()
            }
        }

        fun addBinding(expression: ExecutionExpression, candidates: Set<Karaka>,
            sup: dev.panini.vyakaranam.ast.SupPratyaya? = null,
            source: dev.panini.vyakaranam.ast.SupBearingPada? = null) {
            if (candidates.isNotEmpty() && candidates != setOf(Karaka.ANIRDHARITA)) {
                val names = ctx.relationFor(source)?.coexistingKarakas.orEmpty()
                historyParticipants += dev.panini.execution.HistoryParticipant(expression, candidates.singleOrNull(), names,
                    ambiguousIndex = ambiguous.size.takeIf { candidates.size > 1 })
            }
            when (candidates.size) {
                0 -> grouped.getOrPut(Karaka.ANIRDHARITA) { mutableListOf() } += expression
                1 -> grouped.getOrPut(candidates.single()) { mutableListOf() } += expression
                else -> {
                    val prayoga = (ctx.ownerOf(source) ?: ctx.frame).prayoga.takeUnless { it == Prayoga.ANIRDHARITA } ?: Prayoga.KARTARI
                    val slots = candidates.mapNotNull { karaka ->
                        sup?.affixCandidates?.singleOrNull {
                            KarakaInference.infer(it.vibhakti, prayoga, ctx.dhatu.karmatva != Karmatva.AKARMAKA) == karaka
                        }?.let { karaka to it }
                    }.toMap()
                    ambiguous += AmbiguousKarakaBinding(expression, candidates, slots)
                }
            }
        }

        fun numericBinding(pada: dev.panini.vyakaranam.ast.SupBearingPada): (ExecutionExpression, Set<Karaka>) -> Unit =
            { expression, candidates -> addBinding(expression, candidates, pada.sup, pada) }

        fun add(subanta: SubantaPada, overridePhalaId: String? = null) {
            val phalaId = overridePhalaId ?: phalaResolution.phalaMap[subanta]
            val candidates = inferKarakas(subanta)
            val collectionMemberFrame = candidates == setOf(Karaka.KARMAN) &&
                ctx.dhatu.operations.any { it.name in setOf("सङ्ख्यायोजनम्", "सूच्युद्धरणम्") } &&
                subantas.any {
                    it.sup.supports(Vibhakti.SASTHI, Vacana.EKAVACANA) &&
                        it !in phalaResolution.resolvedGenitives &&
                        it !in karakaReferenceResolution.consumedGenitives
                }
            addBinding(
                ExpressionBuilder.build(subanta, ctx, phalaId, collectionMemberFrame,
                    resolvedKaraka = candidates.singleOrNull()),
                candidates,
                subanta.sup,
                subanta,
            )
        }

        val consumedPadaIndices = mutableSetOf<Int>()

        // उत्तरेषु न्यूनतमः (5.3.55, 2.3.41): the superlative is chosen from the locative group beside it.
        val superlative = subantas.singleOrNull { superlativeOrder(it) != null }
        fun inCase(pada: SubantaPada, case: Vibhakti) = pada.sup.affixCandidates.any { it.vibhakti == case }
        val locatives = if (superlative == null) emptyList() else subantas.filter { it !== superlative && inCase(it, Vibhakti.SAPTAMI) }
        val superlativeGroup = superlative?.let { chosen ->
            // उत्तरेषु, or a collective in the singular as सूच्याम्; the sixth case serves as well (षष्ठीसप्तम्यौ, 2.3.41): उत्तराणाम्.
            // Beside a second locative, the place something is put in, the group is the one said next to the superlative.
            val at = padas.indexOf(chosen)
            val beside = listOf(at - 1, at - 2, at + 1).mapNotNull { padas.getOrNull(it) as? SubantaPada }
            dev.panini.execution.requirePadaNotNull(locatives.singleOrNull() ?: beside.firstOrNull { it in locatives } ?:
                beside.firstOrNull { locatives.isEmpty() && inCase(it, Vibhakti.SASTHI) }, chosen, dev.panini.execution.PadaConstraintCode.MISSING_NIRDHARANA_GROUP) {
                "A superlative names the one group it is chosen from in the locative or genitive (2.3.41 यतश्च निर्धारणम्)."
            }
        }
        // मूल्येन अधिकतमः: an instrumental of a plain word right before the superlative names what it exceeds in, a key
        // every member holds: the instrumental of respect, as in प्रकृत्या चारुः (vārttika प्रकृत्यादिभ्य उपसङ्ख्यानम् on 2.3.18).
        val superlativeKey = superlative?.let { chosen ->
            padas.getOrNull(padas.indexOf(chosen) - 1)?.let { it as? SubantaPada }?.takeIf { before ->
                before.sup.affixCandidates.any { a -> a.vibhakti == Vibhakti.TRTIYA } && before.pratipadika is MulaPratipadika &&
                    (before.pratipadika as MulaPratipadika).vikaras.isEmpty()
            }
        }
        // That locative is a kāraka only when the action also takes it, as अन्विच्छ takes the place searched.
        val groupIsOnlyNirdharana = superlativeGroup != null && (locatives.size != 1 ||
            (ctx.relationFor(superlativeGroup)?.resolution as? FrameKarakaResolution.Resolved)?.karaka != Karaka.ADHIKARANA)

        // ---- main pada dispatch -----------------------------------------------------

        padas.forEachIndexed { index, pada ->
            if (index in consumedPadaIndices) return@forEachIndexed
            if (pada in phalaResolution.resolvedGenitives) return@forEachIndexed
            if (pada in phalaResolution.resolvedQualifiers) return@forEachIndexed
            if (pada in karakaReferenceResolution.consumedGenitives) return@forEachIndexed
            if (pada in karakaReferenceResolution.consumedQualifiers) return@forEachIndexed
            val owner = ctx.ownerOf(pada) ?: ctx.frame
            val nominalIndex = owner.nominalRelations?.nominalPadas?.indexOfFirst { it.pada === pada } ?: -1
            val comparison = owner.nominalCaseLinks?.established?.singleOrNull {
                it.dependent == nominalIndex && it.sutra in setOf("2.3.72", "2.3.42")
            }
            // वामात् दक्षिणात् अधिकः: a comparison takes one standard, so a second qualifying word is ambiguous.
            owner.nominalCaseLinks?.competingComparisonStandards?.takeIf { it.drop(1).contains(nominalIndex) }?.let {
                throw dev.panini.execution.PadaConstraintException(pada,
                    "The comparison has more than one standard: ${it.joinToString { index ->
                        owner.nominalRelations?.nominalPadas?.getOrNull(index)?.pada?.sourceText.orEmpty() }}.",
                    dev.panini.execution.PadaConstraintCode.AMBIGUOUS_COMPARISON_STANDARD)
            }
            val relation = ctx.relationFor(pada)
            if (comparison != null && relation?.evidence?.lastOrNull()?.sutra == comparison.sutra &&
                relation.resolvedVibhakti != null) {
                val expression = if (pada is SubantaPada) ExpressionBuilder.build(pada, ctx,
                    overridePhalaId = phalaResolution.phalaMap[pada],
                    resolvedVibhakti = relation.resolvedVibhakti) else {
                    val value = relation.participant.semanticValue ?: NumeralPadaBinder.resolveSemanticValue(pada)
                        ?: error("The comparison standard has no supported semantic value.")
                    ExecutionExpression.Pada(pada.sourceText, value.samjnas, value)
                }
                dev.panini.execution.requirePada(dev.panini.execution.NominalOperandRole.COMPARISON_STANDARD !in nominalBindings, pada, dev.panini.execution.PadaConstraintCode.AMBIGUOUS_COMPARISON_STANDARD) {
                    "The comparison standard is ambiguous."
                }
                nominalBindings[dev.panini.execution.NominalOperandRole.COMPARISON_STANDARD] = expression
                trace += relation.evidence.map { "${it.sutra} ${it.text}: ${it.reason}" }
                return@forEachIndexed
            }
            if (ctx.dhatu.canonicalDhatuIdentity() == CanonicalDhatuIdentity.HR &&
                padas.filterIsInstance<TingantaPada>().any { Upasarga.UD in it.upasargaIdentities } &&
                subantas.any { it.sup.supports(Vibhakti.SASTHI, Vacana.EKAVACANA) } &&
                (pada !is SubantaPada || !pada.sup.supports(Vibhakti.SASTHI, Vacana.EKAVACANA)) &&
                dev.panini.execution.PuranaPratyayaResolver.ordinalValue(pada) != null) {
                addBinding(requireNotNull(dev.panini.execution.CollectionMemberMorphology.ordinalExpression(pada)),
                    setOf(Karaka.KARMAN))
                return@forEachIndexed
            }
            when (pada) {
                is ParyantaRangePada -> {
                    fun boundaryExpression(
                        boundary: dev.panini.vyakaranam.ast.SankhyaBoundaryPada,
                    ): ExecutionExpression {
                        val value = dev.panini.execution.NaturalSemanticNormalizer.boundaryValue(boundary)
                        if (value != null) return ExecutionExpression.sankhya(value, boundary.sourceText)
                        val reference = boundary.stems.singleOrNull()?.takeIf(String::isNotBlank) ?: run {
                            // वाम + दक्षिण + ङसिँ: stems that are no numeral may be one bound compound name,
                            // which is written with its members joined (वाम-दक्षिण + ङसिँ).
                            val compound = boundary.stems.joinToString("-")
                            val span = (boundary as? dev.panini.vyakaranam.ast.SourceLocatedNode)?.sourceSpan
                            // A sequence of stems that is no numeral reads only as one compound name.
                            val corrections = listOfNotNull(span?.let {
                                dev.panini.vyakaranam.ast.SourceCorrection(it, "$compound + ${boundary.sup.text}",
                                    "Join the stems as the one compound name $compound.")
                            })
                            throw dev.panini.execution.PadaConstraintException(boundary,
                                "क्रमसीमायाः पूरणार्थः न ज्ञातः: ${boundary.sourceText}",
                                dev.panini.execution.PadaConstraintCode.UNKNOWN_RANGE_BOUNDARY, corrections)
                        }
                        return ExecutionExpression.Reference(reference)
                    }
                    val minimum = boundaryExpression(pada.lowerLimit)
                    val maximum = boundaryExpression(pada.upperLimit)
                    addBinding(
                        minimum,
                        setOf(Karaka.APADANA),
                    )
                    addBinding(
                        maximum,
                        setOf(Karaka.ADHIKARANA),
                    )
                    trace += "परि + अन्त + अम् licenses inclusive collection limits."
                }
                is SubantaPada -> {
                    if (pada === superlativeGroup && groupIsOnlyNirdharana) return@forEachIndexed
                    if (pada === superlativeKey) return@forEachIndexed
                    if (pada === superlative) {
                        val group = ExpressionBuilder.build(requireNotNull(superlativeGroup), ctx)
                        addBinding(ExecutionExpression.Superlative(group, requireNotNull(superlativeOrder(pada)),
                            superlativeKey?.let { (it.pratipadika as MulaPratipadika).text }),
                            inferKarakas(pada), pada.sup, pada)
                        trace += "5.3.55 अतिशायने तमबिष्ठनौ: " + pada.sourceText + " is the extreme member of " + superlativeGroup.sourceText + "."
                        return@forEachIndexed
                    }
                    val copularPredicate =
                        (ctx.dhatu.canonicalDhatuIdentity() == CanonicalDhatuIdentity.AS || isCopularClause) &&
                        pada.sup.supports(Vibhakti.PRATHAMA) &&
                        (pada.pratipadika as? MulaPratipadika)?.lexicalIdentity in setOf(
                            MulaPratipadikaIdentity.SAMA,
                            MulaPratipadikaIdentity.NYUNA,
                            MulaPratipadikaIdentity.ADHIKA,
                        ) || boundaryPredicate(pada)
                    if (copularPredicate) {
                        val nominal = pada.pratipadika as MulaPratipadika
                        dev.panini.execution.requirePada(nominal.vikaras.all { it.isRecognizedStriAffix }, pada, dev.panini.execution.PadaConstraintCode.DERIVED_COMPARISON_PREDICATE) {
                            "A derived nominal cannot silently act as a comparison predicate."
                        }
                        dev.panini.execution.requirePada(parsedCopularPredicate == null, pada, dev.panini.execution.PadaConstraintCode.AMBIGUOUS_COPULAR_PREDICATE) { "Ambiguous copular predicate." }
                        parsedCopularPredicate = dev.panini.execution.requirePadaNotNull(dev.panini.execution.CopularPredicate.from(
                            ExecutionExpression.Pada(nominal.text)), pada, dev.panini.execution.PadaConstraintCode.AMBIGUOUS_COPULAR_PREDICATE) { "Unknown comparison predicate." }
                        return@forEachIndexed
                    }
                    val rememberedParticipant = karakaReferenceResolution.expressions[pada]
                    if (rememberedParticipant != null) {
                        addBinding(rememberedParticipant, inferKarakas(pada))
                    } else {
                        add(pada, phalaResolution.phalaMap[pada])
                    }
                }
                is SankhyaPada -> {
                    // अभ्यास-कृत्वः forms are frequency metadata, not argument values.
                    if (FrequencyExtractor.isAbhyasa(pada.stems)) return@forEachIndexed
                    if (dev.panini.execution.PuranaPratyayaResolver.ordinalValue(pada) != null) {
                        NumeralPadaBinder.bindOrdinal(pada, ::inferKarakas, numericBinding(pada))
                        return@forEachIndexed
                    }
                    NumeralPadaBinder.largeValue(pada)?.let { large ->
                        numericBinding(pada)(ExecutionExpression.Pada(pada.sourceText, large.samjnas, large), inferKarakas(pada))
                        return@forEachIndexed
                    }
                    // Op-stems (गुणित, वर्ग, …) consume the following numeral pada as their operand.
                    var targetIdx = -1
                    var nextVal: Long? = null
                    if (SankhyaOperationMarkers.needsFollowingOperand(pada.stems)) {
                        for (j in (index + 1) until padas.size) {
                            val v = NumeralPadaBinder.extractNumeralValue(padas[j])
                            if (v != null) { targetIdx = j; nextVal = v; break }
                        }
                    }
                    val fullStems = if (
                        nextVal != null && SankhyaOperationMarkers.acceptsFollowingOperand(pada.stems)
                    ) {
                        val stemStr = nextVal.toString()
                        consumedPadaIndices.add(targetIdx)
                        if (SankhyaOperationMarkers.isBindingPrefix(pada.stems[0])) {
                            listOf(pada.stems[0]) +
                                (
                                    if (pada.stems.size >= 2 &&
                                        SankhyaOperationMarkers.isConstruction(pada.stems[1])
                                    ) {
                                        listOf(pada.stems[1])
                                    } else {
                                        emptyList()
                                    }
                                ) +
                                listOf(stemStr)
                        } else {
                            pada.stems + listOf(stemStr)
                        }
                    } else {
                        pada.stems
                    }
                    val value = NumeralPadaBinder.evaluateStems(fullStems).value
                    NumeralPadaBinder.bindDecoded(pada, value, ::inferKarakas, numericBinding(pada))
                }
                is SankhyaAbhyasaPada -> {
                    // अभ्यास-सङ्ख्या qualifies the action with a repetition count; it is
                    // metadata for execution, not one of the action's numeric arguments.
                    // धा and शस् instead say how a whole is divided (त्रिधा, द्विशः).
                    if (FrequencyExtractor.isPortion(pada)) {
                        val role = if (pada.stems.last() == "धा") dev.panini.execution.NominalOperandRole.PARTS
                            else dev.panini.execution.NominalOperandRole.GROUP_SIZE
                        dev.panini.execution.requirePada(role !in nominalBindings, pada,
                            dev.panini.execution.PadaConstraintCode.DIVISION_STATED_TWICE) {
                            "The division is stated more than once."
                        }
                        val count = FrequencyExtractor.portionCount(pada)
                        nominalBindings[role] = ExecutionExpression.sankhya(count, pada.stems.dropLast(1).joinToString(""))
                    }
                }
                is SankhyaPuranaPada -> NumeralPadaBinder.bind(pada, ::inferKarakas, numericBinding(pada))
                is KatapayadiPada    -> NumeralPadaBinder.bind(pada, ::inferKarakas, numericBinding(pada))
                is AryabhatiyaPada   -> NumeralPadaBinder.bind(pada, ::inferKarakas, numericBinding(pada))
                is BhutasamkhyaPada  -> NumeralPadaBinder.bind(pada, ::inferKarakas, numericBinding(pada))
                else -> Unit
            }
        }

        // ---- post-processing: collapse multiple bindings for the same kāraka --------

        val bindings = grouped.mapValues { (_, values) ->
            // SankhyaAbhyasaPada is excluded structurally in the dispatch above;
            // no spelling comparison is needed to distinguish frequency from karman.
            if (values.size == 1) values.single()
            else ExecutionExpression.Coordination(values)
        }
        trace += ctx.grammaticalFrames.flatMap { it.qualifications }.map { "Kriyā qualification ${it.kind}: ${it.value}" }
        return ExtractedBindings(bindings, ambiguous, trace.distinct(), nominalBindings, parsedCopularPredicate,
            historyParticipants.takeIf { records -> records.any { it.coexistingKarakas.isNotEmpty() } }.orEmpty())
    }
}

/** न्यूनतम, अधिकतम: न्यून or अधिक with तमप् selects one extreme member. */
internal fun superlativeOrder(pada: SubantaPada): dev.panini.execution.CopularPredicate? {
    val nominal = pada.pratipadika as? MulaPratipadika ?: return null
    if (nominal.vikaras.none { (it as? dev.panini.vyakaranam.ast.TaddhitaVikara)?.affix == dev.panini.core.TaddhitaAffix.TAMAP }) return null
    return when (nominal.lexicalIdentity) {
        MulaPratipadikaIdentity.NYUNA -> dev.panini.execution.CopularPredicate.LESS_THAN
        MulaPratipadikaIdentity.ADHIKA -> dev.panini.execution.CopularPredicate.GREATER_THAN
        else -> null
    }
}
