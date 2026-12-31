package dev.panini.vyakaranam.ast

import dev.panini.core.Lakara
import dev.panini.core.KrtAffix
import dev.panini.core.SupLopa
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.core.SanadiAffix
import dev.panini.core.Vibhakti
import dev.panini.core.Vacana
import dev.panini.core.Upasarga
import dev.panini.core.StriAffix
import dev.panini.core.TaddhitaAffix
import dev.panini.execution.SanskritValue

sealed interface VyakaranamNode {
    val sourceText: String
}

/** Native source-order document; declaration processing must not reorder its items. */
data class ProgramDocument(
    override val sourceText: String,
    val items: List<VyakaranamNode>,
    val itemSpans: List<DocumentSourceSpan> = emptyList(),
    val prakriyaHeaderSpans: Map<Int, DocumentSourceSpan> = emptyMap(),
    val prakriyaBodySpans: Map<Int, List<DocumentSourceSpan>> = emptyMap(),
    val prakriyaNameSpans: Map<Int, DocumentSourceSpan> = emptyMap(),
    val scopeDomainSpans: Map<Int, DocumentSourceSpan> = emptyMap(),
) : VyakaranamNode

/** Half-open character offsets into the original document, including terminators. */
data class DocumentSourceSpan(val start: Int, val endExclusive: Int) {
    init { require(start >= 0 && endExclusive >= start) }
}

/** A canonical, analyzer-produced edit; IDE clients render it without re-deriving grammar. */
data class SourceCorrection(
    val span: DocumentSourceSpan,
    val replacement: String,
    val description: String,
)

/** Common shape for semantic failures produced at any analysis phase. */
interface SemanticDiagnostic<out C> {
    val code: C
    val message: String
    val span: DocumentSourceSpan?
    val offendingText: String
    val corrections: List<SourceCorrection> get() = emptyList()
}

/** Orthographic provenance kept separate from grammatical equality. */
interface SourceLocatedNode {
    val sourceSpan: DocumentSourceSpan?
}

/** A named सीमा declaration retains its morphological bounds, not evaluated numbers. */
data class RangeDeclaration(
    override val sourceText: String,
    val boundary: ParyantaRangePada,
    val marker: SubantaPada,
) : VyakaranamNode

data class Ukti(
    override val sourceText: String,
    val sambodhana: Sambodhana? = null,
    val body: ProgramNode,
) : VyakaranamNode {
    /** Explicit grammatical query; execution order must be read from [body]. */
    fun grammaticalVakyas(): List<Vakya> = body.grammaticalInvocations().map(Invocation::vakya)
}

/**
 * Uniform, recursive representation of executable structure.
 *
 * Grammatical nodes such as [Vakya] remain leaves. Control-flow consumers must
 * inspect this tree instead of deriving structure from clause positions or text.
 */
sealed interface ProgramNode : VyakaranamNode

data class Invocation(
    val vakya: Vakya,
    /** Source-level nominal result; [vakya] retains the zero-copula nominal sentence. */
    val implicitValue: String? = null,
    /** Parsed source nominal retained so renderers need not reconstruct it from text. */
    val implicitValuePada: Pada? = null,
    /** Written with a kṛtya (तव्यत्, अनीयर्): runs when a later sentence first names the place it fills (3.4.70). */
    val deferred: Boolean = false,
    /** Written in लृङ् (3.3.139 क्रियातिपत्ति): run on a copy of the state; only its result, फल, is kept. */
    val trial: Boolean = false,
    /** With यङ् on कृ (3.1.22 क्रियासमभिहारे): after this call, [repeatUntilUnchanged] runs on फल until फल stops changing. */
    val repeatUntilUnchanged: Invocation? = null,
    /** With सन् in लट् (3.1.7 इच्छायाम्): the action is wished for, not done, so the sentence runs nothing. */
    val intent: Boolean = false,
) : ProgramNode {
    override val sourceText: String = vakya.sourceText
}

data class Sequence(
    override val sourceText: String,
    val statements: List<ProgramNode>,
    val connectors: List<String> = emptyList(),
    /** Execute coordinated clauses independently without piping or reparsing them as one sentence. */
    val independentActions: Boolean = false,
    /** अथ … इति: whole sentences grouped as one. */
    val isBlock: Boolean = false,
    /** A deferred procedure call (कर्तव्य): the place its result fills; see Deferral. */
    val deferredPlace: String? = null,
    /** Checks of standing prohibitions (मा … भूत्) and rules (यदा यदा), run after the stage of each index. They are no part of the sentence itself. */
    val stageChecks: Map<Int, List<ProgramNode>> = emptyMap(),
) : ProgramNode {
    val connectorKinds: List<SequenceConnector> = connectors.map(SequenceConnector::fromSurface)
    /** Typed statement boundaries; consumers must not reinterpret connector text themselves. */
    val boundaries: List<SequenceBoundary> = connectorKinds.mapIndexed { index, connector ->
        SequenceBoundary(index, index + 1, connector, connector.resultFlow)
    }

    init {
        require(statements.isNotEmpty()) { "A sequence must contain at least one statement." }
        require(connectors.size <= statements.size - 1) {
            "A sequence cannot have more connectors than statement boundaries."
        }
    }
}

enum class SequenceResultFlow {
    NONE,
    /** The preceding successful value is available to an implicit target operand. */
    PREVIOUS_RESULT,
}

data class SequenceBoundary(
    val sourceStatementIndex: Int,
    val targetStatementIndex: Int,
    val connector: SequenceConnector,
    val resultFlow: SequenceResultFlow,
)

/** Typed discourse relation between adjacent executable clauses. */
enum class SequenceConnector(
    val surface: String,
    val resultFlow: SequenceResultFlow = SequenceResultFlow.NONE,
) {
    SAMUCCAYA("च"),
    /** मेघाः गर्जन्ति किन्तु न वर्षन्ति: both sentences hold, the second against what the first leads one to expect. */
    VIRODHA("किन्तु"),
    /** चन्द्रः क्रुध्यति यतः शशकाः हताः: the second sentence gives the reason of the first. */
    HETU("यतः"),
    /** यद्यपि ... तथापि: the second clause holds against the expectation raised by the first. Written तथा + अपि. */
    VYABHICARA("तथा+अपि"),
    /** A following independent sentence in the same selected branch. */
    VAKYANTARA("अथ"),
    /** A new sentence guarded by the nearest preceding conditional. */
    TADANIM("तदा"),
    ANANTARYA("ततः", SequenceResultFlow.PREVIOUS_RESULT),
    /** Ordering supplied by prior-action morphology, not a source connector word. */
    PURVAKALA(""),
    /** यः … सः, यत्र … तत्र: the pronouns alone relate the two clauses. Said of things in general, so no program runs it. */
    YATTAD("यत्तद्"),
    ;

    companion object {
        fun fromSurface(surface: String): SequenceConnector = entries.singleOrNull {
            it.surface == surface.trim().replace(" ", "")
        } ?: error("Unsupported executable sequence connector: '$surface'.")
    }
}

data class Conditional(
    override val sourceText: String,
    val condition: ProgramNode,
    val consequent: ProgramNode,
    val alternate: ProgramNode? = null,
    /** One source-written pipeline target lowered into both branches for execution. */
    val surfacePipelineTarget: ProgramNode? = null,
    val relation: ConditionalRelation = ConditionalRelation.HYPOTHETICAL,
    /** Further clauses joined to [condition] by च after its finite verb; all must hold, read left to right. */
    val conjuncts: List<Invocation> = emptyList(),
    /** For [ConditionalRelation.FALLBACK]: the cause, in the ablative, that the alternate alone handles (2.3.25). */
    val cause: String? = null,
    /** The clauses are joined by वा: one of them must hold, read left to right. */
    val disjunctive: Boolean = false,
    /** A standing यदा यदा rule: judged only when one of its names has changed. */
    val watch: StandingWatch? = null,
) : ProgramNode

/** The names a यदा यदा rule watches. [declares] marks the rule's own sentence, which only notes what they are now. */
data class StandingWatch(val id: String, val names: List<String>, val declares: Boolean,
    /** Set when the watch only keeps what its names were and what changed them (चरट्, कुतः). */
    val note: ChangeNote? = null)

/** What is kept about names: the [sentence] just done, or, when it [begins], what they are at the start. [inside] a procedure it is the call's own. */
data class ChangeNote(val sentence: String, val begins: Boolean, val inside: Boolean)

/** This sentence with other words, and its finite verb changed when [verb] is given. */
fun Invocation.withPadas(padas: List<Pada>, verb: TingantaPada? = null): Invocation = copy(vakya = when (val sentence = vakya) {
    is AkhyataVakya -> sentence.copy(padas = padas, tinganta = verb ?: sentence.tinganta)
    is NamaVakya -> sentence.copy(padas = padas)
})

enum class ConditionalRelation {
    /** यदि … तर्हि — a decision based on a proposition. */
    HYPOTHETICAL,
    /** यदा … तदा — an action selected when an event/state obtains now. */
    TEMPORAL,
    /** यदा यदा … तदा तदा — the action each time the state comes about (वीप्सा, 8.1.4). */
    WHENEVER,
    /** A … अन्यथा B: the action A, and B in its place only if A fails. The failure is read in B as दोष. */
    FALLBACK,
}

/** A command mentioned with इति and supplied as data to a reporting command. */
data class Quotation(
    override val sourceText: String,
    val quoted: Invocation,
    val reporting: ProgramNode,
) : ProgramNode

data class Repeat(
    override val sourceText: String,
    val count: Int,
    val body: ProgramNode,
) : ProgramNode {
    init {
        require(count >= 0) { "A repetition count must be nonnegative." }
    }
}

/** पुनः — execute this action again, licensed by a compatible earlier action. */
data class Recurrence(
    override val sourceText: String,
    val body: ProgramNode,
) : ProgramNode

/** A condition-controlled loop, optionally bounded by a Sanskrit repetition count. */
data class WhileLoop(
    override val sourceText: String,
    val condition: Invocation,
    val body: ProgramNode,
    val maximumIterationStems: List<String> = emptyList(),
    val maximumBoundaryPadas: List<Pada> = emptyList(),
    val maximumFrequency: Pada? = null,
    val exhausted: ProgramNode? = null,
    val resultTarget: ProgramNode? = null,
    /** Further clauses joined to [condition] by च after its finite verb; all must hold, read left to right. */
    val conjuncts: List<Invocation> = emptyList(),
    /** The clauses are joined by वा: one of them must hold. */
    val disjunctive: Boolean = false,
) : ProgramNode

/** A distributive प्रति clause; the member referent is scoped to its body. */
data class ForEach(
    override val sourceText: String,
    val collection: SubantaPada,
    val member: SubantaPada,
    val index: SubantaPada? = null,
    val body: ProgramNode,
    /** Anaphoric relations are retained so rendering preserves the author's gender and number. */
    val indexRelation: SubantaPada? = null,
    /** Retains agreement morphology such as feminine प्रत्येकाम्. */
    val quantifier: SubantaPada? = null,
    /** Typed collection operations; their meaning does not depend on the binding's variable name. */
    val relativeSelections: List<CollectionRelativeSelection> = emptyList(),
    /** क्रमशः makes each step read members from the collection state produced by earlier steps. */
    val sequential: Boolean = false,
    /** आरभ्य reduction threads each body result into this scoped accumulator. */
    val reduction: CollectionReduction? = null,
    /** Further lists visited with this one, यथासङ्ख्यम्: each with the name of its own member. */
    val companions: List<CollectionCompanion> = emptyList(),
) : ProgramNode

data class CollectionCompanion(val collection: SubantaPada, val member: SubantaPada)

data class CollectionReduction(
    val initial: SubantaPada,
    val accumulator: SubantaPada,
)

enum class CollectionRelativeDirection { PREVIOUS, NEXT }
enum class CollectionRelativeCardinality { ITEM, ITEMS }

data class CollectionRelativeSelection(
    val direction: CollectionRelativeDirection,
    val cardinality: CollectionRelativeCardinality,
    val binding: SubantaPada,
    val relation: SubantaPada,
)

/** A grammatical relative operand, independent of any fabricated binding name. */
data class CollectionRelativeOperand(
    val relative: SubantaPada,
    /** Resolved member type; inferred from the current member when omitted in source. */
    val memberType: SubantaPada,
    val memberTypeWritten: Boolean,
    val direction: CollectionRelativeDirection,
    val cardinality: CollectionRelativeCardinality,
)

/** Apply one existing action between each member and its selected relative members. */
data class CollectionRelativeAction(
    override val sourceText: String,
    val collection: SubantaPada,
    val quantifier: SubantaPada,
    val member: SubantaPada,
    val operand: CollectionRelativeOperand,
    val action: TingantaPada,
    val continuation: ProgramNode? = null,
) : ProgramNode {
    /** The written finite action, projected as a grammatical clause for analysis. */
    fun actionInvocation(): Invocation = Invocation(
        AkhyataVakya(
            sourceText = action.sourceText,
            // The two operands are supplied by collection-relative semantics at execution time;
            // the member-type nouns describe them but are not additional runtime arguments.
            padas = listOf(action),
            tinganta = action,
        ),
    )
}

enum class CollectionQuantifier { ANY, ALL }

/** A truth-valued predicate evaluated over a scoped member of a collection. */
data class QuantifiedCollectionPredicate(
    override val sourceText: String,
    val collection: SubantaPada,
    val quantifier: CollectionQuantifier,
    val member: SubantaPada,
    val predicate: Invocation,
) : ProgramNode

/**
 * यद् … तद्: the members of [collection] for which [predicates] hold, taken up by तद् in [main].
 *
 * [tests] keeps the written words of the यद् clause; [predicates] states them of one member, whose name
 * is यद् itself. A plural यद् selects a list, a dual the two members and a singular the one member that fit.
 */
data class RelativeSelection(
    override val sourceText: String,
    val collection: SubantaPada,
    val relative: SubantaPada,
    /** The written words of each test, its copula last. */
    val tests: List<List<Pada>>,
    /** Each test said of one member; all must hold, read left to right. */
    val predicates: List<Invocation>,
    val main: ProgramNode,
    /** यः यः … तं तम् (8.1.4 नित्यवीप्सयोः): [main] is done for each member that fits, in turn. It holds each तद् once. */
    val distributive: Boolean = false,
    /** यस्य मूल्यं …: for each test, the key under which a member's value is tested, or null to test the member itself. */
    val keys: List<String?> = emptyList(),
    /** जिज्ञासा (सन्, 3.1.7): the first member that fits, not the only one. */
    val first: Boolean = false,
    /** The tests are joined by वा: a member fits when one of them holds. */
    val disjunctive: Boolean = false,
) : ProgramNode {
    val member: SubantaPada get() = predicates.first().vakya.padas.first() as SubantaPada
    val number: dev.panini.core.Vacana get() = (relative.sup.affixCandidates.firstOrNull { it.vibhakti == dev.panini.core.Vibhakti.PRATHAMA }
        ?: relative.sup.affixCandidates.first { it.vibhakti == dev.panini.core.Vibhakti.SASTHI }).vacana

    /** [main] with each तद् naming what यद् selected (यत्तदोर्नित्यसम्बन्धः). */
    fun boundMain(): ProgramNode = withPadas(main) { padas ->
        fun bind(pada: Pada): Pada = when {
            pada is SubantaPada && pada.isCorrelative() -> pada.copy(sourceText = "$RELATIVE + ${pada.sup.text}",
                pratipadika = MulaPratipadika(RELATIVE, RELATIVE)).inheritLocation(pada)
            pada is SamuccitaSubanta -> pada.copy(members = pada.members.map { bind(it) as SupBearingPada })
            else -> pada
        }
        padas.map(::bind)
    }

    /** [main] as it is written: a distributive तद् twice. */
    fun writtenMain(): ProgramNode = if (!distributive) main else withPadas(main) { padas ->
        fun twice(pada: Pada): List<Pada> = when {
            pada is SubantaPada && pada.isCorrelative() -> listOf(pada, pada)
            pada is SamuccitaSubanta -> listOf(pada.copy(members = pada.members.flatMap { twice(it) }.map { it as SupBearingPada }))
            else -> listOf(pada)
        }
        padas.flatMap(::twice)
    }

    companion object {
        const val RELATIVE: String = "यद्"

        private fun withPadas(main: ProgramNode, change: (List<Pada>) -> List<Pada>): ProgramNode =
            object : ProgramNodeTransformer() {
                override fun visitInvocation(node: Invocation): ProgramNode {
                    val padas = change(node.vakya.padas)
                    return node.copy(vakya = when (val vakya = node.vakya) {
                        is AkhyataVakya -> vakya.copy(padas = padas)
                        is NamaVakya -> vakya.copy(padas = padas)
                    })
                }
            }.transform(main)

        /** [main] with each doubled तद् (तं तम्) written once, and how many were doubled. */
        fun undoubled(main: ProgramNode): Pair<ProgramNode, Int> {
            var doubled = 0
            fun <T : Pada> once(padas: List<T>): List<T> = padas.filterIndexed { index, pada ->
                val before = padas.getOrNull(index - 1)
                val repeats = pada is SubantaPada && pada.isCorrelative() && before is SubantaPada && before.isCorrelative() &&
                    pada.sup == before.sup && pada.pratipadika == before.pratipadika
                if (repeats) doubled++
                !repeats
            }
            val result = withPadas(main) { padas ->
                once(padas.map { if (it is SamuccitaSubanta) it.copy(members = once(it.members)) else it })
            }
            return result to doubled
        }

        fun SubantaPada.isCorrelative(): Boolean = (pratipadika as? MulaPratipadika)?.text == "तद्"
    }
}

data class PipelineStage(
    override val sourceText: String,
    val domainStem: String?,
    val operationStem: String,
) : VyakaranamNode

data class Pipeline(
    override val sourceText: String,
    /** Compatibility projection; new consumers should use [argumentPadas]. */
    val arguments: List<String>,
    val stages: List<PipelineStage>,
    /** Parsed arguments retain nominal identity independently of their case endings. */
    val argumentPadas: List<Pada> = emptyList(),
    val renderPadas: List<Pada> = emptyList(),
) : ProgramNode

enum class PrakriyaVisibility { PUBLIC, INTERNAL }

enum class PrakriyaPrecedence { DEFAULT, NITYA, ANTARANGA, APAVADA }

data class PrakriyaModifiers(
    val visibility: PrakriyaVisibility = PrakriyaVisibility.PUBLIC,
    val precedence: PrakriyaPrecedence = PrakriyaPrecedence.DEFAULT,
)

data class Prakriya(
    override val sourceText: String,
    val name: String,
    val domain: String? = null,
    val body: List<ProgramNode>,
    /** Case-independent operation identity built from the parsed header. */
    val nameIdentity: String = name,
    /** Case-independent governing domain identity, when explicitly declared. */
    val domainIdentity: String? = domain,
    val modifiers: PrakriyaModifiers = PrakriyaModifiers(),
    /** Accusative product of a result-producing declaration predicate. */
    val declaredResult: SubantaPada? = null,
    val resultPredicate: TingantaPada? = null,
) : ProgramNode

data class Scope(
    override val sourceText: String,
    /** Segmented declared nominal, retained for morphology such as taddhita inheritance. */
    val domain: String,
    /** Case-independent referent identity rebuilt from the parsed prātipadika. */
    val domainIdentity: String = domain,
    val body: List<ProgramNode> = emptyList(),
) : ProgramNode

fun ProgramNode.invocations(): List<Invocation> =
    depthFirst().filterIsInstance<Invocation>().toList()

/** All grammatical clauses, including loop tests that orchestration evaluates separately. */
fun ProgramNode.grammaticalInvocations(): List<Invocation> =
    depthFirst(includeLoopConditions = true).filterIsInstance<Invocation>().toList()

/** Invocations in execution order, including copies introduced by [Repeat]. */
fun ProgramNode.expandedInvocations(): List<Invocation> =
    depthFirst(expandRepeats = true).filterIsInstance<Invocation>().toList()

data class Sambodhana(
    override val sourceText: String,
    val suchaka: String?,
    val subanta: SubantaPada,
    /** हे गणित विपरीत च: the others addressed with it, in written order. */
    val others: List<SubantaPada> = emptyList(),
) : VyakaranamNode

sealed interface Vakya : VyakaranamNode {
    val padas: List<Pada>
}

data class AkhyataVakya(
    override val sourceText: String,
    override val padas: List<Pada>,
    val tinganta: TingantaPada,
) : Vakya

data class NamaVakya(
    override val sourceText: String,
    override val padas: List<Pada>,
) : Vakya

sealed interface Pada : VyakaranamNode

/** A pada whose written morphology includes a sup ending, irrespective of value encoding. */
sealed interface SupBearingPada : Pada {
    val sup: SupPratyaya
}

data class SubantaPada(
    override val sourceText: String,
    val pratipadika: Pratipadika,
    override val sup: SupPratyaya,
) : SupBearingPada, SourceLocatedNode {
    /** Provenance is deliberately excluded from grammatical equality. */
    override var sourceSpan: DocumentSourceSpan? = null
        private set

    /** एव, or the च that joins this clause to the one before, written after the word. It asks nothing of a program, so like the place it is no part of the word itself. */
    var particle: String? = null
        private set

    fun locatedAt(span: DocumentSourceSpan?): SubantaPada = apply { sourceSpan = span }
    fun withParticle(said: String?): SubantaPada = apply { particle = said }
    fun inheritLocation(source: SubantaPada): SubantaPada = locatedAt(source.sourceSpan).withParticle(source.particle)
}

data class TingantaPada(
    override val sourceText: String,
    val upasargas: List<String>,
    val dhatu: DhatuPrakriti,
    val lakara: Lakara,
    val ting: TingPratyaya,
    /** Explicit gaṇa-vikaraṇa when the upadeśa alone is lexically ambiguous. */
    val vikarana: Vikarana? = null,
    /** Nonfinite source retained when this head is an execution-binding projection. */
    val priorAction: AvyayaKridantaDerivation? = null,
    /** Constraint retained by internal collection-declaration lowering. */
    val listMemberType: dev.panini.execution.ListMemberType? = null,
    /** कर्मणि without यक्: लिट् and लुङ् are ārdhadhātuka (3.4.115), so a passive there is only its ātmanepada ending (1.3.13). */
    val karmani: Boolean = false,
) : Pada, SourceLocatedNode {
    override var sourceSpan: DocumentSourceSpan? = null
        private set

    fun locatedAt(span: DocumentSourceSpan?): TingantaPada = apply { sourceSpan = span }
    fun inheritLocation(source: TingantaPada): TingantaPada = locatedAt(source.sourceSpan)

    val upasargaIdentities: List<Upasarga?> get() = upasargas.map(Upasarga::fromUpadesha)

    /** Passive (3.4.69 लः कर्मणि): written with यक्, or marked [karmani] where यक् is not taught. */
    val isKarmani: Boolean get() = vikarana == Vikarana.YAK || karmani
}

/** Where the word, or each word of a group, is written. Equal words may be written in different places. */
fun Pada.spans(): List<DocumentSourceSpan> = when (this) {
    is SourceLocatedNode -> listOfNotNull(sourceSpan)
    is SamuccitaSubanta -> members.flatMap { (it as Pada).spans() }
    is ParyantaRangePada -> lowerLimit.spans() + upperLimit.spans() + marker.spans()
    else -> emptyList()
}

/** Smallest source interval covering the written semantic relation. */
fun Invocation.relationSpan(): DocumentSourceSpan? {
    val spans = vakya.padas.flatMap(Pada::spans)
    return if (spans.isEmpty()) null else DocumentSourceSpan(
        spans.minOf(DocumentSourceSpan::start),
        spans.maxOf(DocumentSourceSpan::endExclusive),
    )
}

data class AvyayaPada(
    override val sourceText: String,
    val form: String,
    val derivation: AvyayaDerivation? = null,
) : Pada, SourceLocatedNode {
    override var sourceSpan: DocumentSourceSpan? = null
        private set
    fun locatedAt(span: DocumentSourceSpan?): AvyayaPada = apply { sourceSpan = span }
    /** As in [SubantaPada.particle]. */
    var particle: String? = null
        private set
    fun withParticle(said: String?): AvyayaPada = apply { particle = said }
    val function: AvyayaFunction? = AvyayaFunction.fromForm(form)
}

enum class AvyayaFunction {
    NISHEDHA,
    QUOTATIVE,
    NAMING,
    REPETITION,
    ;

    companion object {
        fun fromForm(form: String): AvyayaFunction? = when (form.trim()) {
            "न", "मा" -> NISHEDHA
            "इति" -> QUOTATIVE
            "नाम" -> NAMING
            "पुनः", "पुनर्" -> REPETITION
            else -> null
        }
    }
}

data class SamuccitaSubanta(
    override val sourceText: String,
    val members: List<SupBearingPada>,
    /** Explicit च-delimited conjunct sizes; empty means a single final connective. */
    val conjunctSizes: List<Int> = emptyList(),
) : Pada {
    init {
        require(conjunctSizes.isEmpty() || conjunctSizes.all { it > 0 } &&
            conjunctSizes.sumOf { it.toLong() } == members.size.toLong()) {
            "Explicit coordination boundaries must cover every nominal occurrence."
        }
    }

    fun conjuncts(): List<List<SupBearingPada>> {
        if (conjunctSizes.isEmpty()) return listOf(members)
        var start = 0
        return conjunctSizes.map { size -> members.subList(start, start + size).also { start += size } }
    }
}

/** The inclusive सीमा licensed by an ablative source and segmented पर्यन्तम्. */
data class ParyantaRangePada(
    override val sourceText: String,
    val lowerLimit: SankhyaBoundaryPada,
    val upperLimit: SankhyaBoundaryPada,
    val marker: SubantaPada,
) : Pada

sealed interface Pratipadika : VyakaranamNode

/** Case-independent semantic identity retained from parsed nominal morphology. */
fun Pratipadika.semanticKey(): String = when (this) {
    is SankhyaPratipadika -> sourceText
    is MulaPratipadika -> text
    is KridantaPratipadika -> buildList {
        addAll(upasargas)
        add(dhatu.mulaDhatu)
        addAll(dhatu.sanadiPratyayas)
        add(krtPratyaya)
    }.joinToString("+")
    is UnadyantaPratipadika -> sourceText
    is SamasaPratipadika -> angas.joinToString("-") { it.pratipadika.semanticKey() }
}

/** Canonical segmented morphology rebuilt from parsed fields, never [sourceText]. */
fun Pratipadika.morphologicalKey(includeTaddhita: Boolean = true): String {
    fun List<PratipadikaVikara>.suffixes(): List<String> = mapNotNull { vikara ->
        when (vikara) {
            is TaddhitaVikara -> vikara.pratyaya.takeIf { includeTaddhita }
            is StriVikara -> vikara.pratyaya
        }
    }
    fun List<String>.segmented(): String = joinToString(" + ")

    return when (this) {
        is MulaPratipadika -> (listOf(text) + vikaras.suffixes()).segmented()
        is KridantaPratipadika -> (
            upasargas + dhatu.mulaDhatu + dhatu.sanadiPratyayas +
                krtPratyaya + vikaras.suffixes()
            ).segmented()
        is UnadyantaPratipadika -> (
            upasargas + dhatu.mulaDhatu + dhatu.sanadiPratyayas +
                unadiPratyaya + vikaras.suffixes()
            ).segmented()
        is SamasaPratipadika -> {
            val base = angas.joinToString("-") { it.pratipadika.morphologicalKey(includeTaddhita) }
            (listOf(base) + vikaras.suffixes()).segmented()
        }
        is SankhyaPratipadika -> (listOf(semanticValue.word) + vikaras.suffixes()).segmented()
    }
}

data class MulaPratipadika(
    override val sourceText: String,
    val text: String,
    val vikaras: List<PratipadikaVikara> = emptyList(),
) : Pratipadika {
    val lexicalIdentity: MulaPratipadikaIdentity? = MulaPratipadikaIdentity.fromText(text)
    /** Gender formation preserves ordinal rank; other derivation needs its own semantics. */
    val lexicalOrdinalValue: Long?
        get() = lexicalIdentity?.ordinalValue?.takeIf { vikaras.all { it.isRecognizedStriAffix } }
}

enum class MulaPratipadikaIdentity {
    ADHIKARA,
    ANTARANGA,
    ANTA,
    ANTIMA,
    APAVADA,
    ADHIKA,
    /** आदि, the beginning of a word: a copular predicate (§7.12.3). */
    ADI,
    ASATYA,
    GUPTA,
    KSHETRA,
    MANA,
    MULYA,
    NITYA,
    NYUNA,
    PHALA,
    PARINAMA,
    PURVA,
    /** पूरण, the ordinal sense of 5.2.48 तस्य पूरणे डट्: a declared ordinal value. */
    PURANA,
    ORDINAL_FIRST,
    ORDINAL_SECOND,
    ORDINAL_THIRD,
    PRAKRIYA,
    PRAYATNA,
    SAMJNA,
    SAMA,
    SAMAVAYA,
    SAMAPTA,
    SATYA,
    SANKHYA,
    SHABDA,
    SIMA,
    SUCHI,
    VIJAYA,
    ;

    companion object {
        fun fromText(text: String): MulaPratipadikaIdentity? = when (normalize(text)) {
            "अधिकार" -> ADHIKARA
            "अन्तरङ्ग", "अन्तरङ्गा", "अन्तर् + अङ्ग" -> ANTARANGA
            "अन्त" -> ANTA
            "अन्तिम" -> ANTIMA
            "अपवाद" -> APAVADA
            "अधिक" -> ADHIKA
            "आदि" -> ADI
            "असत्य" -> ASATYA
            "गुप्त" -> GUPTA
            "क्षेत्र" -> KSHETRA
            "मान" -> MANA
            "मूल्य" -> MULYA
            "नित्य", "नि + त्य" -> NITYA
            "न्यून" -> NYUNA
            "फल" -> PHALA
            "परिणाम" -> PARINAMA
            "पूर्व" -> PURVA
            "पूरण" -> PURANA
            "प्रथम", "प्रथमा" -> ORDINAL_FIRST
            "द्वितीय", "द्वितीया" -> ORDINAL_SECOND
            "तृतीय", "तृतीया" -> ORDINAL_THIRD
            "प्रक्रिया" -> PRAKRIYA
            "प्रयत्न" -> PRAYATNA
            "संज्ञा" -> SAMJNA
            "सम" -> SAMA
            "समवाय" -> SAMAVAYA
            "समाप्त" -> SAMAPTA
            "सत्य" -> SATYA
            "सङ्ख्या" -> SANKHYA
            "शब्द" -> SHABDA
            "सीमा" -> SIMA
            "सूची" -> SUCHI
            "विजय" -> VIJAYA
            else -> null
        }

        private fun normalize(text: String): String =
            text.split('+').joinToString(" + ") { it.trim() }.trim()
    }

    val ordinalValue: Long?
        get() = when (this) {
            ORDINAL_FIRST -> 1L
            ORDINAL_SECOND -> 2L
            ORDINAL_THIRD -> 3L
            else -> null
        }
}

data class KridantaPratipadika(
    override val sourceText: String,
    val upasargas: List<String>,
    val dhatu: DhatuPrakriti,
    val krtPratyaya: String,
    val vikaras: List<PratipadikaVikara> = emptyList(),
    val derivationEvidence: KrtDerivationEvidence? = null,
    /** Written with लृट्: a future participle under 3.3.14. */
    val future: Boolean = false,
) : Pratipadika {
    /** Shared grammatical identity, independent of the derived stem's ending. */
    val krtAffix: KrtAffix? = KrtAffix.fromUpadesha(krtPratyaya)
    /** Compatibility view of the same identity, not a second restricted affix catalog. */
    val krtPratyayaIdentity: KrtAffix? get() = krtAffix
    val upasargaIdentities: List<Upasarga?> get() = upasargas.map(Upasarga::fromUpadesha)
    val lexicalIdentity: KridantaLexicalIdentity? = if (dhatu.sanadiAffixes.isNotEmpty()) null else KridantaLexicalIdentity.fromStructure(
        upasargas = upasargas,
        mulaDhatu = dhatu.mulaDhatu,
        krtPratyaya = krtPratyayaIdentity,
    )
}

enum class KridantaLexicalIdentity {
    ADHIKARA,
    APAVADA,
    ;

    companion object {
        fun fromStructure(
            upasargas: List<String>,
            mulaDhatu: String,
            krtPratyaya: KrtAffix?,
        ): KridantaLexicalIdentity? = when {
            upasargas.map(Upasarga::fromUpadesha) == listOf(Upasarga.ADHI) &&
                mulaDhatu == "कृ" &&
                krtPratyaya == KrtAffix.GHAN -> ADHIKARA
            upasargas.map(Upasarga::fromUpadesha) == listOf(Upasarga.APA) &&
                mulaDhatu == "वद्" &&
                krtPratyaya == KrtAffix.GHAN -> APAVADA
            else -> null
        }
    }
}

/** Source compatibility; [KrtAffix] is the single grammatical affix identity. */
typealias KrtPratyayaIdentity = KrtAffix

data class UnadyantaPratipadika(
    override val sourceText: String,
    val upasargas: List<String>,
    val dhatu: DhatuPrakriti,
    val unadiPratyaya: String,
    val vikaras: List<PratipadikaVikara> = emptyList(),
) : Pratipadika

data class SamasaPratipadika(
    override val sourceText: String,
    val angas: List<SamasaAnga>,
    val vikaras: List<PratipadikaVikara> = emptyList(),
) : Pratipadika

data class SankhyaPratipadika(
    override val sourceText: String,
    val semanticValue: SanskritValue.Sankhya,
    val vikaras: List<PratipadikaVikara> = emptyList(),
) : Pratipadika {
    /** Numeric identity retained independently of the source-written surface. */
    val value: Long get() = semanticValue.value

    /** Compatibility constructor for callers that have not yet produced a typed value. */
    constructor(
        sourceText: String,
        value: Long,
        vikaras: List<PratipadikaVikara> = emptyList(),
    ) : this(
        sourceText = sourceText,
        semanticValue = SanskritValue.Sankhya(value, sourceText),
        vikaras = vikaras,
    )
}

sealed interface SankhyaBoundaryPada : SupBearingPada {
    val stems: List<String>
    val value: Long?
    override val sup: SupPratyaya
}

data class SankhyaPada(
    override val sourceText: String,
    override val stems: List<String>,
    override val value: Long? = null,
    override val sup: SupPratyaya,
) : SankhyaBoundaryPada, SourceLocatedNode {
    /** Provenance is deliberately excluded from grammatical equality. */
    override var sourceSpan: DocumentSourceSpan? = null
        private set

    fun locatedAt(span: DocumentSourceSpan?): SankhyaPada = apply { sourceSpan = span }
}

data class SankhyaPuranaPada(
    override val sourceText: String,
    override val stems: List<String>,
    override val value: Long? = null,
    override val sup: SupPratyaya,
    val striAffix: StriAffix? = null,
) : SankhyaBoundaryPada, SourceLocatedNode {
    /** Provenance is excluded from grammatical equality. */
    override var sourceSpan: DocumentSourceSpan? = null
        private set

    fun locatedAt(span: DocumentSourceSpan?): SankhyaPuranaPada = apply { sourceSpan = span }
}

data class SankhyaAbhyasaPada(
    override val sourceText: String,
    val stems: List<String>,
    val value: Long? = null,
) : Pada, SourceLocatedNode {
    override var sourceSpan: DocumentSourceSpan? = null
        private set

    fun locatedAt(span: DocumentSourceSpan?): SankhyaAbhyasaPada = apply { sourceSpan = span }
}

data class KatapayadiPada(
    override val sourceText: String,
    val word: String,
    val value: Long? = null,
    override val sup: SupPratyaya,
) : SupBearingPada

data class AryabhatiyaPada(
    override val sourceText: String,
    val word: String,
    val value: Long? = null,
    override val sup: SupPratyaya,
) : SupBearingPada

data class BhutasamkhyaPada(
    override val sourceText: String,
    val terms: List<String>,
    val value: Long? = null,
    override val sup: SupPratyaya,
) : SupBearingPada

data class SamasaAnga(
    override val sourceText: String,
    val pratipadika: Pratipadika,
    val sup: SupPratyaya? = null,
    val supLopa: SupLopa? = null,
) : VyakaranamNode

sealed interface PratipadikaVikara : VyakaranamNode

enum class TaddhitaPratyayaClass {
    POSSESSIVE,
    APATYA,
    BHAVA,
    ;

    companion object {
        fun fromUpadesha(upadesha: String): TaddhitaPratyayaClass? = when (TaddhitaAffix.fromUpadesha(upadesha)) {
            TaddhitaAffix.MATUP, TaddhitaAffix.VATUP, TaddhitaAffix.VAT -> POSSESSIVE
            TaddhitaAffix.AN, TaddhitaAffix.INY -> APATYA
            TaddhitaAffix.TVA, TaddhitaAffix.TAL -> BHAVA
            else -> null
        }
    }
}

data class TaddhitaVikara(
    override val sourceText: String,
    val pratyaya: String,
    /** The sense the sentence gives the affix (भवे अर्थे ग्राम्यः), by its name; null where it says none. */
    val artha: String? = null,
) : PratipadikaVikara {
    val affix: TaddhitaAffix? get() = TaddhitaAffix.fromUpadesha(pratyaya)
    val pratyayaClass: TaddhitaPratyayaClass? = TaddhitaPratyayaClass.fromUpadesha(pratyaya)
}

data class StriVikara(
    override val sourceText: String,
    val pratyaya: String,
) : PratipadikaVikara {
    val affix: StriAffix? get() = StriAffix.fromUpadesha(pratyaya)
}

/** An AST wrapper alone is not grammatical evidence of a feminine affix. */
val PratipadikaVikara.isRecognizedStriAffix: Boolean
    get() = this is StriVikara && affix != null

data class DhatuPrakriti(
    override val sourceText: String,
    val mulaDhatu: String,
    val sanadiPratyayas: List<String> = emptyList(),
) : VyakaranamNode {
    /** Preserve unknown affixes and their positions; never silently discard them. */
    val sanadiAffixes: List<SanadiAffix?> get() = sanadiPratyayas.map(SanadiAffix::fromUpadesha)
}

data class SupPratyaya(
    override val sourceText: String,
    val text: String,
) : VyakaranamNode {
    /** Syncretic endings retain every grammatical interpretation. */
    val affixCandidates: List<SupAffix> get() = SupAffix.candidates(text)

    /** Contextual compatibility, not a choice of one interpretation for the node. */
    fun supports(vibhakti: Vibhakti, vacana: Vacana? = null): Boolean =
        affixCandidates.any { it.vibhakti == vibhakti && (vacana == null || it.vacana == vacana) }

    /** Case and number must come from the same possible slot; unknown is not agreement. */
    fun sharesSlotWith(other: SupPratyaya): Boolean =
        affixCandidates.any { it in other.affixCandidates }
}

data class TingPratyaya(
    override val sourceText: String,
    val text: String,
) : VyakaranamNode {
    val affix: TingAffix? get() = TingAffix.fromUpadesha(text)
}

sealed interface AvyayaDerivation

data class AvyayaKridantaDerivation(
    val upasargas: List<String>,
    val dhatu: DhatuPrakriti,
    val pratyaya: String,
) : AvyayaDerivation {
    val krtAffix: KrtAffix? get() = KrtAffix.fromUpadesha(pratyaya)
    val upasargaIdentities: List<Upasarga?> get() = upasargas.map(Upasarga::fromUpadesha)
}

/** Nipātas written together, each keeping its own identity: यदि + अपि, joined by sandhi only when spoken. */
data class NipataSamuccayaDerivation(
    val members: List<String>,
) : AvyayaDerivation

data class AvyayaTaddhitaDerivation(
    val pratipadika: String,
    val pratyaya: String,
) : AvyayaDerivation

data class AvyayibhavaDerivation(
    val samasa: SamasaPratipadika,
) : AvyayaDerivation

data class SankhyaAvyayaDerivation(
    val kind: String, // "ADHIKA", "UNA", "KRITVAS", "DHA", "SHAS"
    val stems: List<String> = emptyList(),
) : AvyayaDerivation
