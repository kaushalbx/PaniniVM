package dev.panini.execution

import dev.panini.execution.binding.NumeralPadaBinder
import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.NamaVakya
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.Pipeline
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.ProgramNodeTransformer
import dev.panini.vyakaranam.ast.Quotation
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SankhyaPuranaPada
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.WhileLoop
import dev.panini.vyakaranam.ast.semanticKey
import dev.panini.vyakaranam.ast.SourceLocatedNode
import dev.panini.vyakaranam.ast.grammaticalInvocations

/** Rebinds prakriyā placeholders in the already-parsed body AST. */
object PrakriyaAstArgumentBinder {
    private const val KEY_PREFIX = "__pvm_parameter_"

    fun referenceKey(index: Int): String = "$KEY_PREFIX$index"

    /** Canonical source parameter use discovered by the same binder used at execution time. */
    data class ParameterReference(
        val parameter: PrakriyaParameter,
        val pada: SubantaPada,
    )

    /** Source padas that execution will bind to declared parameters. */
    fun parameterReferences(
        body: List<PvmScriptStatement.Sentence>,
        parameters: List<PrakriyaParameter>,
        knownOperationStems: Set<String> = emptySet(),
    ): List<ParameterReference> {
        val declarationSpans = PrakriyaParameterDeclarations.resolve(parameters, body)
            .values
            .mapNotNullTo(mutableSetOf()) { (it as SourceLocatedNode).sourceSpan }
        return body.flatMap { sentence ->
        val program = sentence.program ?: return@flatMap emptyList()
        val originals = program.grammaticalInvocations()
            .flatMap { it.vakya.padas }
            .flatMap(::subantaLeaves)
            .mapNotNull { pada ->
                (pada as SourceLocatedNode).sourceSpan?.let { it to pada }
            }
            .toMap()
        bind(program, parameters, parameters.size, knownOperationStems)
            .grammaticalInvocations()
            .flatMap { it.vakya.padas }
            .flatMap(::subantaLeaves)
            .mapNotNull { bound ->
                val index = parameterReferenceIndex(bound) ?: return@mapNotNull null
                val parameter = parameters.getOrNull(index) ?: return@mapNotNull null
                val span = (bound as SourceLocatedNode).sourceSpan ?: return@mapNotNull null
                originals[span]
                    ?.takeUnless { original ->
                        (original as SourceLocatedNode).sourceSpan in declarationSpans
                    }
                    ?.let { ParameterReference(parameter, it) }
            }
        }.distinctBy { reference ->
            val span = (reference.pada as SourceLocatedNode).sourceSpan
            reference.parameter.nameStem to span
        }
    }

    private fun parameterReferenceIndex(pada: SubantaPada): Int? =
        pada.pratipadika.semanticKey()
            .takeIf { it.startsWith(KEY_PREFIX) }
            ?.removePrefix(KEY_PREFIX)
            ?.toIntOrNull()

    private fun subantaLeaves(pada: Pada): List<SubantaPada> = when (pada) {
        is SubantaPada -> listOf(pada)
        is SamuccitaSubanta -> pada.members.flatMap { subantaLeaves(it) }
        is dev.panini.vyakaranam.ast.ParyantaRangePada ->
            listOf(pada.lowerLimit, pada.upperLimit, pada.marker).flatMap(::subantaLeaves)
        else -> emptyList()
    }

    /** Nominals with an established member/history/call role are not positional placeholders. */
    fun protectedParameterPadas(padas: List<Pada>, knownOperationStems: Set<String> = emptySet()): Set<Pada> {
        val protected = java.util.Collections.newSetFromMap(java.util.IdentityHashMap<Pada, Boolean>())
        val referencePadas = padas.flatMap { if (it is SamuccitaSubanta) it.members else listOf(it) }
        protected.addAll(CollectionMemberMorphology.protectedPadas(referencePadas))
        // वामस्य प्रथमः सदस्यः is the list's first member, not the procedure's first input.
        referencePadas.windowed(3).forEach { (list, selector, head) ->
            val member = ((head as? SubantaPada)?.pratipadika as? dev.panini.vyakaranam.ast.MulaPratipadika)?.text == "सदस्य"
            if (member && (list as? dev.panini.vyakaranam.ast.SupBearingPada)?.sup?.supports(dev.panini.core.Vibhakti.SASTHI) == true &&
                PuranaPratyayaResolver.ordinalValue(selector) != null) protected += listOf(selector, head)
        }
        protected.addAll(dev.panini.execution.binding.KarakaReferenceResolver.protectedPadas(referencePadas))
        dev.panini.execution.binding.NamedActionResultReferenceResolver.resolve(referencePadas).forEach { reference ->
            protected.add(reference.result)
            protected.add(reference.modifier)
            if (reference.hasOrderingQualifier) protected.addAll(reference.orderingQualifiers)
        }
        val verb = padas.filterIsInstance<dev.panini.vyakaranam.ast.TingantaPada>().singleOrNull()
        if (verb != null && padas.filterIsInstance<dev.panini.vyakaranam.ast.SupBearingPada>().size == 2) {
            val text = padas.joinToString(" ") { it.sourceText }
            (ProcedureResultStatement.analyze(Invocation(AkhyataVakya(text, padas, verb)))
                as? ProcedureResultStatement.Analysis.Resolved)?.relation?.value
                ?.takeIf { it is SankhyaPuranaPada }?.let(protected::add)
        }
        if (verb != null && knownOperationStems.isNotEmpty()) {
            val text = padas.joinToString(" ") { it.sourceText }
            val ukti = dev.panini.vyakaranam.ast.Ukti(sourceText = text,
                body = Invocation(AkhyataVakya(text, padas, verb)))
            PrakriyaInvocationMatcher.match(ukti, knownOperationStems)?.let { call ->
                padas.filterTo(protected) { pada ->
                    val members = (pada as? SamuccitaSubanta)?.members ?: listOf(pada)
                    members.none { member -> call.writtenArgumentPadas.any { it === member } }
                }
            }
        }
        return protected
    }

    /** A bound pada in a bound sentence's source; its own source stays as written, which is what messages show. */
    private fun boundSource(pada: Pada): String = (pada as? SubantaPada)?.let(::parameterReferenceIndex)
        ?.let { "${referenceKey(it)} + ${pada.sup.text}" } ?: pada.sourceText

    fun bind(node: ProgramNode, parameters: List<PrakriyaParameter>, argumentCount: Int,
        knownOperationStems: Set<String> = emptySet()): ProgramNode {
        val names = parameters.mapIndexed { index, parameter -> parameter.nameStem to index }.toMap()
        val localNames = mutableSetOf<String>()
        fun ordinalIndex(pada: Pada): Int? = if (parameters.any { it.participantOrdinal != null }) null else
            (PuranaPratyayaResolver.ordinalValue(pada) ?: NumeralPadaBinder.extractOrdinalValue(pada))
                ?.takeIf { it in 1L..argumentCount.toLong() }?.let { (it - 1).toInt() }
        fun parameterIndex(pada: SubantaPada): Int? {
            val stem = pada.pratipadika.referenceKey()
            if (stem in localNames) return null
            val named = names[stem]
            return named ?: ordinalIndex(pada)
        }
        fun reference(pada: SubantaPada, index: Int): SubantaPada {
            val key = referenceKey(index)
            return pada.copy(
                sourceText = pada.sourceText,
                pratipadika = MulaPratipadika(key, key),
            ).inheritLocation(pada)
        }
        fun reference(pada: SankhyaPuranaPada, index: Int): SubantaPada {
            val key = referenceKey(index)
            return SubantaPada(
                sourceText = pada.sourceText,
                pratipadika = MulaPratipadika(key, key),
                sup = pada.sup,
            )
        }
        fun reference(pada: SankhyaPada, index: Int): SubantaPada {
            val key = referenceKey(index)
            return SubantaPada(
                sourceText = pada.sourceText,
                pratipadika = MulaPratipadika(key, key),
                sup = pada.sup,
            )
        }
        fun bindPada(pada: Pada): Pada = when (pada) {
            is SankhyaPada -> {
                val index = ordinalIndex(pada)
                index?.let { reference(pada, it) } ?: pada
            }
            is SankhyaPuranaPada -> {
                val index = ordinalIndex(pada)
                index?.let { reference(pada, it) } ?: pada
            }
            is SubantaPada -> {
                parameterIndex(pada)?.let { reference(pada, it) } ?: pada
            }
            is SamuccitaSubanta -> {
                val members = pada.members.map { member ->
                    bindPada(member) as dev.panini.vyakaranam.ast.SupBearingPada
                }
                pada.copy(sourceText = members.joinToString(" ", transform = ::boundSource), members = members)
            }
            else -> pada
        }
        fun bindPadas(originalPadas: List<Pada>): List<Pada> {
            if (parameters.any { it.participantOrdinal != null }) {
                val references = TypedParticipantAnalysis.references(originalPadas, knownOperationStems, localNames)
                val modifiers = references.mapTo(mutableSetOf()) { it.modifierIndex }
                val heads = references.associateBy { it.headIndex }
                return originalPadas.mapIndexedNotNull { index, pada ->
                    if (index in modifiers) null
                    else heads[index]?.let { candidate ->
                        val parameterIndex = parameters.indexOfFirst {
                            it.type == candidate.slot.type && it.participantOrdinal == candidate.slot.ordinal
                        }
                        require(parameterIndex >= 0) { "Typed participant has no declared input slot: ${candidate.slot}." }
                        reference(pada as SubantaPada, parameterIndex)
                    } ?: if (pada is SamuccitaSubanta) {
                        val conjuncts = pada.conjuncts().map { group -> bindPadas(group).map { it as dev.panini.vyakaranam.ast.SupBearingPada } }
                        val members = conjuncts.flatten()
                        val source = conjuncts.joinToString(" ") { group -> group.joinToString(" ", transform = ::boundSource) + " च" }
                        pada.copy(members = members, sourceText = source,
                            conjunctSizes = if (pada.conjunctSizes.isEmpty()) emptyList() else conjuncts.map { it.size })
                    } else pada
                }
            }
            // An ordinal modifying a named फल or kāraka selects discourse history, not
            // the corresponding procedure parameter. Preserve that whole relation.
            val protected = protectedParameterPadas(originalPadas, knownOperationStems)
            return originalPadas.map { if (it in protected) it else bindPada(it) }
        }
        fun bindInvocation(node: Invocation): Invocation {
            val padas = bindPadas(node.vakya.padas)
            val source = padas.joinToString(" ", transform = ::boundSource)
            val vakya = when (val original = node.vakya) {
                is AkhyataVakya -> original.copy(sourceText = source, padas = padas)
                is NamaVakya -> original.copy(sourceText = source, padas = padas)
            }
            return node.copy(vakya = vakya, implicitValuePada = node.implicitValuePada?.let(::bindPada))
        }
        return object : ProgramNodeTransformer() {
            override fun visitForEach(node: dev.panini.vyakaranam.ast.ForEach): ProgramNode {
                val collection = bindPada(node.collection) as SubantaPada
                val companions = node.companions.map { it.copy(collection = bindPada(it.collection) as SubantaPada) }
                val names = (listOfNotNull(node.member, node.index) + node.companions.map { it.member }).map { it.pratipadika.referenceKey() }
                val added = names.filter(localNames::add)
                return try { node.copy(collection = collection, companions = companions, body = transform(node.body)) }
                finally { added.forEach(localNames::remove) }
            }
            override fun visitCollectionRelativeAction(
                node: dev.panini.vyakaranam.ast.CollectionRelativeAction,
            ): ProgramNode = node.copy(
                collection = bindPada(node.collection) as SubantaPada,
                continuation = node.continuation?.let(::transform),
            )
            override fun visitQuantifiedCollectionPredicate(
                node: dev.panini.vyakaranam.ast.QuantifiedCollectionPredicate,
            ): ProgramNode {
                val collection = bindPada(node.collection) as SubantaPada
                val name = node.member.pratipadika.referenceKey()
                val added = localNames.add(name)
                return try {
                    node.copy(collection = collection, predicate = transform(node.predicate) as Invocation)
                } finally {
                    if (added) localNames.remove(name)
                }
            }
            override fun visitRelativeSelection(node: dev.panini.vyakaranam.ast.RelativeSelection): ProgramNode =
                node.copy(collection = bindPada(node.collection) as SubantaPada,
                    predicates = node.predicates.map { transform(it) as Invocation }, main = transform(node.main))
            override fun visitInvocation(node: Invocation): ProgramNode = bindInvocation(node)

            override fun visitQuotation(node: Quotation): ProgramNode = node.copy(
                quoted = bindInvocation(node.quoted),
                reporting = transform(node.reporting),
            )

            override fun visitConditional(node: Conditional): ProgramNode = node.copy(
                condition = transform(node.condition),
                conjuncts = node.conjuncts.map { transform(it) as Invocation },
                consequent = transform(node.consequent),
                alternate = node.alternate?.let(::transform),
                surfacePipelineTarget = node.surfacePipelineTarget?.let(::transform),
            )

            override fun visitWhileLoop(node: WhileLoop): ProgramNode = node.copy(
                condition = bindInvocation(node.condition),
                conjuncts = node.conjuncts.map(::bindInvocation),
                body = transform(node.body),
                exhausted = node.exhausted?.let(::transform),
                resultTarget = node.resultTarget?.let(::transform),
            )

            override fun visitPipeline(node: Pipeline): ProgramNode {
                val boundPadas = bindPadas(node.argumentPadas)
                return node.copy(
                    arguments = if (parameters.any { it.participantOrdinal != null }) boundPadas.map { pada ->
                        val originalIndex = node.argumentPadas.indexOfFirst { it === pada }
                        if (originalIndex >= 0) node.arguments[originalIndex]
                        else (pada as SubantaPada).pratipadika.semanticKey()
                    } else node.arguments.mapIndexed { index, argument ->
                        val original = node.argumentPadas.getOrNull(index)
                        val bound = boundPadas.getOrNull(index)
                        if (bound === original) argument
                        else (bound as? SubantaPada)?.pratipadika?.semanticKey() ?: argument
                    },
                    argumentPadas = boundPadas,
                    renderPadas = bindPadas(node.renderPadas),
                )
            }
        }.transform(node)
    }
}
