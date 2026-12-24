package dev.panini.compiler

import dev.panini.core.Karaka
import dev.panini.execution.ExecutionExpression
import dev.panini.execution.ExecutionPlan
import dev.panini.execution.ExecutionDiagnostic
import dev.panini.execution.SanskritValue
import dev.panini.execution.PrakriyaValueType
import dev.panini.execution.NaturalOperation
import dev.panini.execution.NaturalOperationResolver
import dev.panini.execution.bindingName
import dev.panini.shiksha.Samjna

/** A complete backend-neutral compilation unit. */
internal data class CompilerProgram(
    val className: String,
    val entryPoint: List<CompilerInstruction>,
    val procedures: List<CompilerProcedure> = emptyList(),
    val dependencies: List<CompilerDependencyProcedure> = emptyList(),
    val initialValueKinds: Map<String, CompilerValueKind> = emptyMap(),
    /** Names the program stores into (StoredNames): reading one before it holds a value fails. */
    val storedNames: Set<String> = emptySet(),
)

internal data class CompilerDependencyProcedure(
    val className: String,
    val methodName: String,
    val parameterNames: List<String>,
    val parameterKinds: List<CompilerValueKind>,
    val returnKind: CompilerValueKind? = null,
)

internal data class CompilerProcedure(
    val methodName: String,
    val instructions: List<CompilerInstruction>,
    val parameterNames: List<String> = emptyList(),
    val parameterKinds: List<CompilerValueKind> = emptyList(),
    val returnKind: CompilerValueKind? = null,
)

internal enum class CompilerValueKind {
    VALUE,
    UNKNOWN,
    NUMBER,
    ORDINAL,
    BOOLEAN,
    TEXT,
    LIST,
    RECORD,
    RANGE,
}

internal fun PrakriyaValueType.toCompilerValueKind(): CompilerValueKind = when (this) {
    PrakriyaValueType.UNCONSTRAINED -> CompilerValueKind.UNKNOWN
    PrakriyaValueType.SANKHYA -> CompilerValueKind.NUMBER
    PrakriyaValueType.PURANA -> CompilerValueKind.ORDINAL
    PrakriyaValueType.SHABDA -> CompilerValueKind.TEXT
    PrakriyaValueType.SUCHI -> CompilerValueKind.LIST
    PrakriyaValueType.SIMA -> CompilerValueKind.RANGE
    PrakriyaValueType.RUPA -> CompilerValueKind.RECORD
    PrakriyaValueType.SATYA -> CompilerValueKind.BOOLEAN
    PrakriyaValueType.LOPA -> CompilerValueKind.VALUE
}

private typealias ValueKind = CompilerValueKind

internal object CompilerProgramVerifier {
    fun verify(program: CompilerProgram) {
        require(program.className.isNotBlank()) { "IR class name must not be blank" }
        val proceduresByName = program.procedures.groupBy(CompilerProcedure::methodName)
        val dependenciesByTarget = program.dependencies.associateBy { it.className to it.methodName }
        val duplicate = proceduresByName.entries.firstOrNull { it.value.size > 1 }
        require(duplicate == null) { "Duplicate IR procedure: ${duplicate?.key}" }

        runCatching { CompilerIrVerifier.verify(program.entryPoint, program.initialValueKinds) }.getOrElse { error ->
            throw IllegalArgumentException("IR entry point is invalid: ${error.message}", error)
        }
        program.procedures.forEach { procedure ->
            runCatching { CompilerIrVerifier.verify(procedure.instructions) }.getOrElse { error ->
                throw IllegalArgumentException(
                    "IR procedure ${procedure.methodName} is invalid: ${error.message}",
                    error,
                )
            }
        }
        program.procedures.forEach { procedure ->
            require(procedure.parameterKinds.isEmpty() ||
                procedure.parameterKinds.size == procedure.parameterNames.size) {
                "IR procedure ${procedure.methodName} parameter kind count does not match its names"
            }
        }
        verifyFrames(program.entryPoint)
        program.procedures.forEach { verifyFrames(it.instructions) }
        (listOf(program.entryPoint) + program.procedures.map(CompilerProcedure::instructions))
            .forEach { instructions ->
                instructions.forEachIndexed { index, instruction ->
                    val call = instruction as? CompilerInstruction.InvokeProcedure ?: return@forEachIndexed
                    require(call.methodName in proceduresByName) {
                    "Unknown IR procedure: ${call.methodName}"
                    }
                    val procedure = proceduresByName.getValue(call.methodName).single()
                    val expected = procedure.parameterNames.size
                    require(call.argumentCount == expected) {
                        "IR procedure ${call.methodName} expects $expected arguments, but received ${call.argumentCount}"
                    }
                    require(call.resultKind == null || call.resultKind == procedure.returnKind) {
                        "IR procedure ${call.methodName} result kind does not match its signature"
                    }
                    val frame = instructions.getOrNull(index - 1) as? CompilerInstruction.EnterFrame
                    if (procedure.parameterKinds.isNotEmpty() && frame != null) {
                        require(frame.parameterKinds == procedure.parameterKinds) {
                            "IR procedure ${call.methodName} frame kinds do not match its signature"
                        }
                    }
                }
                instructions.forEachIndexed { index, instruction ->
                    val call = instruction as? CompilerInstruction.InvokeDependencyProcedure ?: return@forEachIndexed
                    val dependency = dependenciesByTarget[call.className to call.methodName]
                        ?: error("Unknown IR dependency procedure: ${call.className}.${call.methodName}")
                    require(call.argumentCount == dependency.parameterNames.size) {
                        "IR dependency ${call.className}.${call.methodName} expects ${dependency.parameterNames.size} arguments, but received ${call.argumentCount}"
                    }
                    require(call.resultKind == null || call.resultKind == dependency.returnKind) {
                        "IR dependency ${call.className}.${call.methodName} result kind does not match its signature"
                    }
                    val frame = instructions.getOrNull(index - 1) as? CompilerInstruction.EnterFrame
                    require(frame?.parameterKinds == dependency.parameterKinds) {
                        "IR dependency ${call.className}.${call.methodName} frame kinds do not match its signature"
                    }
                }
            }
    }

    private fun verifyFrames(instructions: List<CompilerInstruction>) {
        val frames = java.util.ArrayDeque<Boolean>()
        val frameScopes = mutableMapOf<Int, List<Int>>()
        val scopeEntries = java.util.ArrayDeque<Int>()
        instructions.forEachIndexed { index, instruction ->
            frameScopes[index] = scopeEntries.toList()
            when (instruction) {
                is CompilerInstruction.EnterFrame -> {
                    frames.addLast(instruction.scopedBinding)
                    scopeEntries.addLast(index)
                    require(instruction.parameterNames.distinct().size == instruction.parameterNames.size) {
                        "IR frame parameter names must be unique at instruction $index"
                    }
                    require(instruction.scopedBinding || instructions.getOrNull(index + 1) is CompilerInstruction.InvokeProcedure ||
                        instructions.getOrNull(index + 1) is CompilerInstruction.InvokeDependencyProcedure) {
                        "IR EnterFrame must be followed by InvokeProcedure at instruction $index"
                    }
                }
                is CompilerInstruction.InvokeProcedure -> {
                    val frame = instructions.getOrNull(index - 1) as? CompilerInstruction.EnterFrame
                        ?: throw IllegalArgumentException("IR InvokeProcedure requires EnterFrame at instruction $index")
                    require(frame.parameterNames.size == instruction.argumentCount) {
                        "IR invocation argument count does not match its frame at instruction $index"
                    }
                    require(instructions.getOrNull(index + 1) == CompilerInstruction.ExitFrame) {
                        "IR InvokeProcedure must be followed by ExitFrame at instruction $index"
                    }
                }
                is CompilerInstruction.InvokeDependencyProcedure -> {
                    val frame = instructions.getOrNull(index - 1) as? CompilerInstruction.EnterFrame
                        ?: throw IllegalArgumentException("IR dependency invocation requires EnterFrame at instruction $index")
                    require(frame.parameterNames.size == instruction.argumentCount)
                    require(instructions.getOrNull(index + 1) == CompilerInstruction.ExitFrame)
                }
                CompilerInstruction.ExitFrame -> {
                    require(frames.isNotEmpty()) { "IR ExitFrame has no active frame at instruction $index" }
                    scopeEntries.removeLast()
                    require(frames.removeLast() || instructions.getOrNull(index - 1) is CompilerInstruction.InvokeProcedure ||
                        instructions.getOrNull(index - 1) is CompilerInstruction.InvokeDependencyProcedure,
                    ) { "IR ExitFrame requires InvokeProcedure at instruction $index" }
                }
                else -> Unit
            }
        }
        require(frames.isEmpty()) { "IR frame is not closed" }
        val labels = instructions.mapIndexedNotNull { index, instruction ->
            (instruction as? CompilerInstruction.Label)?.name?.let { it to index }
        }.toMap()
        instructions.forEachIndexed { index, instruction ->
            val target = when (instruction) {
                is CompilerInstruction.Branch -> instruction.target
                is CompilerInstruction.Jump -> instruction.target
                is CompilerInstruction.TryFault -> instruction.handler
                else -> null
            }
            if (target != null && target in labels) require(frameScopes[index] == frameScopes[labels.getValue(target)]) {
                "IR branch crosses a lexical frame boundary at instruction $index"
            }
        }
    }
}

/** Backend-neutral instructions produced after grammatical planning. */
internal sealed interface CompilerInstruction {
    data class Constant(val value: SanskritValue) : CompilerInstruction

    /** [orWord]: a name with no stored value is the word itself (a kośa key), as in the interpreter. */
    data class Load(val name: String, val orWord: Boolean = false) : CompilerInstruction

    data class Store(val name: String) : CompilerInstruction

    /** Consumes a successful result; the identity is canonical dhātu upadeśa. */
    data class RecordActionResult(val dhatuUpadesha: String,
        val actionIdentity: dev.panini.core.ActionIdentity? = null) : CompilerInstruction {
        init { require(dhatuUpadesha.isNotBlank()) }
    }

    /**
     * लिट्, लङ्, लुङ्: consumes the stated participant values and pushes the result of the latest earlier action with
     * the same identity whose participants agree with every stated role. Nothing is computed or recorded.
     */
    data class RecallAction(val dhatuUpadesha: String, val participantRoles: List<dev.panini.core.Karaka>,
        val actionIdentity: dev.panini.core.ActionIdentity? = null) : CompilerInstruction {
        init { require(dhatuUpadesha.isNotBlank() && dev.panini.core.Karaka.ANIRDHARITA !in participantRoles) }
    }

    /** Consumes ordered participant values followed by the successful result. */
    data class RecordActionFrame(val dhatuUpadesha: String, val participantRoles: List<dev.panini.core.Karaka>,
        val expandGroups: List<Boolean> = emptyList(),
        val actionIdentity: dev.panini.core.ActionIdentity? = null) : CompilerInstruction {
        init {
            require(dhatuUpadesha.isNotBlank() && dev.panini.core.Karaka.ANIRDHARITA !in participantRoles)
            require(expandGroups.isEmpty() || expandGroups.size == participantRoles.size) {
                "Action participant expansion flags must align with roles."
            }
        }
    }

    data class LoadActionResult(val dhatuUpadesha: String, val occurrenceFromLatest: Int = 1,
        val actionIdentity: dev.panini.core.ActionIdentity? = null) : CompilerInstruction {
        init { require(dhatuUpadesha.isNotBlank() && occurrenceFromLatest > 0) }
    }

    /** One-based chronological ordinal within the named action's completed results. */
    data class LoadOrdinalActionResult(val dhatuUpadesha: String, val ordinalFromOldest: Long,
        val actionIdentity: dev.panini.core.ActionIdentity? = null) : CompilerInstruction {
        init { require(dhatuUpadesha.isNotBlank() && ordinalFromOldest > 0) }
    }

    data class LoadActionParticipants(
        val dhatuUpadesha: String, val karaka: dev.panini.core.Karaka, val occurrenceFromLatest: Int = 1,
        val asGroup: Boolean = false,
        val actionIdentity: dev.panini.core.ActionIdentity? = null,
    ) : CompilerInstruction {
        init { require(dhatuUpadesha.isNotBlank() && occurrenceFromLatest > 0 && karaka != dev.panini.core.Karaka.ANIRDHARITA) }
    }

    data class LoadOrdinalActionParticipants(
        val dhatuUpadesha: String, val karaka: dev.panini.core.Karaka, val ordinalFromOldest: Long,
        val asGroup: Boolean = false,
        val actionIdentity: dev.panini.core.ActionIdentity? = null,
    ) : CompilerInstruction {
        init { require(dhatuUpadesha.isNotBlank() && ordinalFromOldest > 0 && karaka != dev.panini.core.Karaka.ANIRDHARITA) }
    }

    /** Resolves an object group using its runtime participant shape and payloads. */
    data class CallParticipantGroup(val dhatuUpadesha: String,
        val features: dev.panini.execution.GrammaticalFeatures, val selectedOperation: String? = null,
        val otherBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
        val actionIdentity: dev.panini.core.ActionIdentity? = null,
        val historyParticipants: List<dev.panini.execution.HistoryParticipant> = emptyList()) : CompilerInstruction

    data class LoadLocal(val name: String) : CompilerInstruction

    data class StoreLocal(val name: String) : CompilerInstruction

    data object LoadLastResult : CompilerInstruction

    /** Freeze a participant before the action can mutate its structured value. */
    data object SnapshotHistoryValue : CompilerInstruction

    data object Duplicate : CompilerInstruction

    data object Pop : CompilerInstruction
    /** Reject numeric equality without coercing words or structured values. */
    data object CheckNumericProhibition : CompilerInstruction

    /** Normal-return contract for a procedure's declared structured result. */
    data class CheckProcedureResultSchema(val schema: String, val fields: List<String>) : CompilerInstruction

    /** The input [name] must be a record of [schema]. */
    data class CheckParameterSchema(val name: String, val schema: String, val fields: List<String>) : CompilerInstruction

    data class BuildList(val size: Int, val memberType: dev.panini.execution.ListMemberType? = null) : CompilerInstruction

    /** Expand only marked grammatical participant groups, not collection values. */
    data class PackOperands(val expandGroups: List<Boolean>, val asGroup: Boolean = false) : CompilerInstruction
    /** Expands grammatical participant groups, not collection-valued operands. */
    data class FoldNumericOperands(val operator: ArithmeticOperator, val expandGroups: List<Boolean>,
        val minimumOperands: Int = 1) : CompilerInstruction

    data class BuildRecord(val schema: String, val fields: List<String>) : CompilerInstruction

    data class LoadField(val name: String) : CompilerInstruction

    /** Loads a record field, producing Pāṇinian Lopa when the field is absent. */
    data class LoadFieldOrLopa(val name: String) : CompilerInstruction

    /** Resolves a nominal record reference in the current runtime environment. */
    data object ResolveRecordReference : CompilerInstruction

    data class RenderText(val size: Int) : CompilerInstruction

    data object IsEven : CompilerInstruction

    /** Produces a random number in the inclusive range, optionally consuming a collection to exclude. */
    data class RandomActiveRange(val excludeCollection: Boolean = false) : CompilerInstruction

    data class RandomRange(
        val minimum: Long,
        val maximum: Long,
        val excludeCollection: Boolean = false,
    ) : CompilerInstruction

    data class Collection(val operator: CollectionOperator) : CompilerInstruction

    /** Makes procedure [name] callable from collection actions; [className] is null for this program. */
    data class RegisterProcedureCallback(val name: String, val className: String?, val methodName: String,
        val parameterNames: List<String>) : CompilerInstruction

    data class Call(
        val dhatuUpadesha: String,
        val operationName: String,
        val requiredSanadi: String,
        val bindings: Map<Karaka, ExecutionExpression>,
        val nominalBindings: Map<dev.panini.execution.NominalOperandRole, ExecutionExpression> = emptyMap(),
        val copularPredicate: dev.panini.execution.CopularPredicate? = null,
    ) : CompilerInstruction

    data class EnterFrame(
        val parameterNames: List<String>,
        val parameterKinds: List<CompilerValueKind> = emptyList(),
        val scopedBinding: Boolean = false,
        val typedParticipants: Boolean = false,
        val argumentDiagnostics: List<ExecutionDiagnostic?> = emptyList(),
        /** A procedure call made inside a loop: a तिष्ठ in it leaves that loop. */
        val calledInLoop: Boolean = false,
    ) : CompilerInstruction

    data class ResolveArgument(val name: String, val fallback: SanskritValue?) : CompilerInstruction

    data class InvokeProcedure(
        val methodName: String,
        val argumentCount: Int,
        val resultKind: CompilerValueKind? = null,
    ) : CompilerInstruction

    data class InvokeDependencyProcedure(
        val className: String,
        val methodName: String,
        val argumentCount: Int,
        val resultKind: CompilerValueKind? = null,
    ) : CompilerInstruction

    data object ExitFrame : CompilerInstruction

    data class Compare(val operator: ComparisonOperator) : CompilerInstruction

    data class Arithmetic(val operator: ArithmeticOperator) : CompilerInstruction

    data class NumericUnary(val operator: NumericUnaryOperator) : CompilerInstruction

    /** Re-renders a numeric value as the runtime's canonical cardinal form. */
    data object Cardinalize : CompilerInstruction

    data object Booleanize : CompilerInstruction

    /** Inverts the boolean on the stack: न over a predicate's truth. */
    data object Not : CompilerInstruction

    data class Branch(val target: String, val whenTrue: Boolean = false) : CompilerInstruction

    data class Jump(val target: String) : CompilerInstruction

    data class Label(val name: String) : CompilerInstruction

    /** `A … अन्यथा B`: a failure of the language between [start] and [end] goes to [handler]. */
    data class TryFault(val start: String, val end: String, val handler: String) : CompilerInstruction

    /** Entered at a [TryFault] handler: binds the failure's message to दोष for the alternate. */
    data object CatchFault : CompilerInstruction

    /** After the alternate: दोष is no longer bound. */
    data object ClearFault : CompilerInstruction
    /** लृङ्: keep the state before a trial, and put it back after, all but फल. */
    /** यङ्: keep फल as the value to compare with, and drop it after the loop. */
    data object BeginUntilUnchanged : CompilerInstruction
    data object EndUntilUnchanged : CompilerInstruction
    /** Pushes whether फल equals the kept value; otherwise keeps फल and counts, failing past the bound. */
    data object IsUnchanged : CompilerInstruction
    /** यदा यदा: what the names of rule [id] hold now, kept to tell a later change. */
    data class NoteWatched(val id: String, val names: List<String>) : CompilerInstruction
    /** Keeps what [names] were and which sentence changed them (चरट्, कुतः; FormerValue). */
    data class NoteChanges(val names: List<String>, val note: dev.panini.vyakaranam.ast.ChangeNote) : CompilerInstruction
    /** Replaces the value on the stack with what [what] asks of it (AskedValue). */
    data class Asked(val what: String) : CompilerInstruction
    /** Pushes whether one of the names of rule [id] has changed since it was last noted. */
    data class IsWatchedChanged(val id: String, val names: List<String>) : CompilerInstruction
    /** The rule's action is no part of the sentence before it: फल is kept, and put back by [EndWatched]. */
    data object BeginWatched : CompilerInstruction
    data class EndWatched(val id: String, val names: List<String>) : CompilerInstruction
    data object BeginTrial : CompilerInstruction
    data object EndTrial : CompilerInstruction
    /** At a trial's handler: the state before the trial is put back and the failure goes on. */
    data object AbortTrial : CompilerInstruction
    /** अन्यथा with a cause: a caught failure of another cause is thrown on. */
    data class RequireFaultCause(val cause: String) : CompilerInstruction

    /** A sentence no operation fits, under अन्यथा: it fails when reached, as in the interpreter, so the alternate runs. */
    data class FailAction(val message: String, /** विधिलिङ्: what should hold does not. */ val should: Boolean = false, /** A procedure contract's code. */ val code: String? = null,
        /** The cause the program states for its own failure. */ val cause: String? = null) : CompilerInstruction

    data object ConsumeBreak : CompilerInstruction
    /** Inspect control state without consuming the enclosing loop's break. */
    data object IsBreakRequested : CompilerInstruction
    data object IsProcedureReturnRequested : CompilerInstruction
    data object IsProcedureExitRequested : CompilerInstruction
    /** Consume a value and request return from the current procedure, not a loop. */
    data object RequestProcedureReturn : CompilerInstruction

    data object EnterConditionIteration : CompilerInstruction
    /** Consumes the one-based iteration number; budget is local to this loop. */
    data object CheckCollectionIteration : CompilerInstruction

    data class InitializeLoopCondition(val name: String) : CompilerInstruction

    data class TestLoopCondition(val name: String, val negated: Boolean) : CompilerInstruction

    data object ClearReportedCondition : CompilerInstruction

    data class CaptureReportedCondition(val name: String) : CompilerInstruction

    data object RequestBreak : CompilerInstruction

    /** Whether the running procedure was called, directly or through others, from inside a loop. */
    data object IsCalledInLoop : CompilerInstruction

    data object Return : CompilerInstruction

    /** Return the entry-point state map immediately (वि + रम्). */
    data object HaltScript : CompilerInstruction

    data object ReturnIfBreak : CompilerInstruction
}

internal enum class ComparisonOperator {
    EQUAL,
    NOT_EQUAL,
    LESS_THAN,
    LESS_THAN_OR_EQUAL,
    GREATER_THAN,
    GREATER_THAN_OR_EQUAL,
}

internal enum class ArithmeticOperator {
    ADD,
    SUBTRACT,
    MULTIPLY,
    DIVIDE,
    REMAINDER,
    MINIMUM,
    POWER,
    HYPOTENUSE,
    FRACTION,
}

internal enum class NumericUnaryOperator {
    SCALE_DOUBLE,
    EXACT_SQUARE_ROOT,
}

internal enum class CollectionOperator {
    SNAPSHOT,
    /** A list of the same member type with no members. */
    EMPTIED,
    /** The one member of a list that a singular यद् selected. */
    ONLY_MEMBER,
    /** The two members that a dual यद् selected. */
    ONLY_PAIR,
    SUM,
    SUM_NUMBER_MEMBERS,
    PRODUCT,
    LENGTH,
    REVERSE,
    /** शब्दात् वर्णान् गृहाण: a word to the list of its varṇas. */
    VARNAS,
    /** वर्णान् सन्धेहि: a list of varṇas to the word they form (1.4.109). */
    SAMHITA,
    CONCAT,
    /** The value a यद् clause tests for a member: a kośa key's value, else the member (testedMember). */
    MEMBER_VALUE,
    /** यस्य मूल्यं …: the value a member holds under a key word. */
    VALUE_UNDER_KEY,
    /** आम्रस्य अर्घः: the value under a key, of one owner; FIELDS, of each owner in a list. */
    FIELD,
    FIELDS,
    /** A list or kośa with one place changed, inside another value. */
    PLACED,
    /** A kośa without one key. */
    WITHOUT,
    INDEX,
    INDEX_OF,
    CONTAINS,
    APPEND,
    REPLACE,
    EXCHANGE,
    INSERT_AT,
    REMOVE_AT,
    POP,
    POP_PAIR,
    SLICE,
    /** One of the parts a value is taken apart into (1.3.10). */
    PART,
    /** The second list, when it has as many members as the first. */
    CORRESPONDING,
    FLATTEN,
    LEAST,
    GREATEST,
}

/** Converts resolved grammatical leaves into a stable compiler representation. */
internal object CompilerIrLowering {
    /** Converts the shared morphological relation into a typed history value load. */
    fun lowerKarakaHistory(reference: dev.panini.execution.binding.KarakaHistoryReference): CompilerInstruction {
        require(reference.orderingValid) { "The kāraka ordering qualifier must resolve and agree in case and number." }
        val identity = requireNotNull(reference.dhatuUpadesha) { "A kāraka history query requires a resolved dhātu identity." }
        val actionIdentity = reference.actionIdentity.takeIf { it.upasargas.isNotEmpty() || it.sanadi.isNotEmpty() }
        return reference.ordinalFromOldest?.let {
            CompilerInstruction.LoadOrdinalActionParticipants(identity, reference.karaka, it, actionIdentity = actionIdentity)
        } ?: CompilerInstruction.LoadActionParticipants(identity, reference.karaka, if (reference.previous) 2 else 1,
            actionIdentity = actionIdentity)
    }

    /** Lowers condition-controlled loops, including bounds and reported-result conditions. */
    fun lowerWhileInstructions(
        condition: List<CompilerInstruction>?,
        body: List<CompilerInstruction>,
        maximumIterations: Long? = null,
        exhausted: List<CompilerInstruction> = emptyList(),
        resultTarget: List<CompilerInstruction> = emptyList(),
        usesReportedCondition: Boolean = false,
        negatedReportedCondition: Boolean = false,
        namePrefix: String = "while",
    ): List<CompilerInstruction> {
        require(usesReportedCondition || !condition.isNullOrEmpty()) {
            "While condition must produce a boolean result"
        }
        require(maximumIterations == null || maximumIterations >= 0) {
            "Maximum iterations must not be negative: $maximumIterations"
        }
        val counter = "${namePrefix}_counter"
        val reportedCondition = "${namePrefix}_reported_condition"
        val conditionLabel = "${namePrefix}_condition"
        val victory = "${namePrefix}_victory"
        val exhaustedLabel = "${namePrefix}_exhausted"
        val target = "${namePrefix}_target"
        val returnExit = "${namePrefix}_return_exit"
        return buildList {
            add(numberConstant(0))
            add(CompilerInstruction.StoreLocal(counter))
            if (usesReportedCondition) {
                add(CompilerInstruction.InitializeLoopCondition(reportedCondition))
            }
            add(CompilerInstruction.Label(conditionLabel))
            if (usesReportedCondition) {
                add(CompilerInstruction.TestLoopCondition(reportedCondition, negatedReportedCondition))
            } else {
                addAll(requireNotNull(condition))
            }
            add(CompilerInstruction.Branch(victory))
            if (maximumIterations != null) {
                add(CompilerInstruction.LoadLocal(counter))
                add(numberConstant(maximumIterations))
                add(CompilerInstruction.Compare(ComparisonOperator.LESS_THAN))
                add(CompilerInstruction.Branch(exhaustedLabel))
            }
            add(CompilerInstruction.EnterConditionIteration)
            if (usesReportedCondition) add(CompilerInstruction.ClearReportedCondition)
            addAll(body)
            add(CompilerInstruction.IsProcedureReturnRequested)
            add(CompilerInstruction.Branch(returnExit, whenTrue = true))
            add(CompilerInstruction.LoadLocal(counter))
            add(numberConstant(1))
            add(CompilerInstruction.Arithmetic(ArithmeticOperator.ADD))
            add(CompilerInstruction.StoreLocal(counter))
            add(CompilerInstruction.ConsumeBreak)
            add(CompilerInstruction.Branch(victory, whenTrue = true))
            if (usesReportedCondition) {
                add(CompilerInstruction.CaptureReportedCondition(reportedCondition))
            }
            add(CompilerInstruction.Jump(conditionLabel))
            add(CompilerInstruction.Label(victory))
            addAll(loopOutcome("विजय", counter))
            add(CompilerInstruction.Jump(target))
            if (maximumIterations != null) {
                add(CompilerInstruction.Label(exhaustedLabel))
                addAll(exhausted)
                add(CompilerInstruction.IsProcedureReturnRequested)
                add(CompilerInstruction.Branch(returnExit, whenTrue = true))
                addAll(loopOutcome("समाप्ति", counter))
            }
            add(CompilerInstruction.Label(target))
            addAll(resultTarget)
            add(CompilerInstruction.Label(returnExit))
        }.also(CompilerIrVerifier::verify)
    }

    fun lowerWhile(
        condition: CompilerInstruction.Call?,
        body: List<CompilerInstruction>,
        maximumIterations: Long? = null,
        exhausted: List<CompilerInstruction> = emptyList(),
        resultTarget: List<CompilerInstruction> = emptyList(),
        usesReportedCondition: Boolean = false,
        negatedReportedCondition: Boolean = false,
        namePrefix: String = "while",
    ): List<CompilerInstruction> = lowerWhileInstructions(
        condition = condition?.let(::listOf),
        body = body,
        maximumIterations = maximumIterations,
        exhausted = exhausted,
        resultTarget = resultTarget,
        usesReportedCondition = usesReportedCondition,
        negatedReportedCondition = negatedReportedCondition,
        namePrefix = namePrefix,
    )

    /** Lowers bounded repetition using ordinary local value and comparison instructions. */
    fun lowerRepeat(
        count: Int,
        body: List<CompilerInstruction>,
        namePrefix: String = "repeat",
    ): List<CompilerInstruction> {
        require(count >= 0) { "Repetition count must not be negative: $count" }
        val counter = "${namePrefix}_counter"
        val start = "${namePrefix}_start"
        val exit = "${namePrefix}_exit"
        return buildList {
            add(numberConstant(0))
            add(CompilerInstruction.StoreLocal(counter))
            add(CompilerInstruction.Label(start))
            add(CompilerInstruction.LoadLocal(counter))
            add(numberConstant(count.toLong()))
            add(CompilerInstruction.Compare(ComparisonOperator.LESS_THAN))
            add(CompilerInstruction.Branch(exit))
            addAll(body)
            add(CompilerInstruction.IsProcedureReturnRequested)
            add(CompilerInstruction.Branch(exit, whenTrue = true))
            add(CompilerInstruction.ConsumeBreak)
            add(CompilerInstruction.Branch(exit, whenTrue = true))
            add(CompilerInstruction.LoadLocal(counter))
            add(numberConstant(1))
            add(CompilerInstruction.Arithmetic(ArithmeticOperator.ADD))
            add(CompilerInstruction.StoreLocal(counter))
            add(CompilerInstruction.Jump(start))
            add(CompilerInstruction.Label(exit))
        }.also(CompilerIrVerifier::verify)
    }

    private fun numberConstant(value: Long): CompilerInstruction.Constant = CompilerInstruction.Constant(
        SanskritValue.Sankhya(value, dev.panini.execution.renderSankhyaResult(value) ?: value.toString()),
    )

    private fun loopOutcome(outcome: String, counter: String): List<CompilerInstruction> = listOf(
        CompilerInstruction.Constant(SanskritValue.Shabda(outcome)),
        CompilerInstruction.LoadLocal(counter),
        CompilerInstruction.Cardinalize,
        CompilerInstruction.Duplicate,
        CompilerInstruction.Store("प्रयत्न-सङ्ख्या"),
        CompilerInstruction.BuildRecord("परिणाम", listOf("अवस्था", "प्रयत्न-सङ्ख्या")),
        CompilerInstruction.Duplicate,
        CompilerInstruction.Store(LOOP_RECORD),
        CompilerInstruction.Store("LastResult"),
    )

    /**
     * Lowers a conditional into linear IR. [CompilerInstruction.Branch] jumps
     * when the boolean value produced by [condition] is false.
     */
    fun lowerConditional(
        condition: List<CompilerInstruction>,
        consequent: List<CompilerInstruction>,
        alternate: List<CompilerInstruction> = emptyList(),
        labelPrefix: String = "conditional",
    ): List<CompilerInstruction> {
        require(condition.isNotEmpty()) { "Conditional condition must produce a boolean result" }
        val alternateLabel = "${labelPrefix}_alternate"
        val endLabel = "${labelPrefix}_end"
        return buildList {
            addAll(condition)
            add(CompilerInstruction.Branch(alternateLabel))
            addAll(consequent)
            add(CompilerInstruction.Jump(endLabel))
            add(CompilerInstruction.Label(alternateLabel))
            addAll(alternate)
            add(CompilerInstruction.Label(endLabel))
        }.also(CompilerIrVerifier::verify)
    }

    fun lowerConditional(
        condition: CompilerInstruction.Call,
        consequent: List<CompilerInstruction>,
        alternate: List<CompilerInstruction> = emptyList(),
        labelPrefix: String = "conditional",
    ): List<CompilerInstruction> {
        return lowerConditional(
            listOf(
                condition,
                CompilerInstruction.Duplicate,
                CompilerInstruction.Store("LastResult"),
                CompilerInstruction.Booleanize,
            ),
            consequent,
            alternate,
            labelPrefix,
        )
    }

    fun lowerLeaf(plan: ExecutionPlan): CompilerInstruction {
        if (plan.resolved.operation.controlSignal == dev.panini.execution.ExecutionControlSignal.BREAK_LOOP) {
            return CompilerInstruction.RequestBreak
        }
        return CompilerInstruction.Call(
            dhatuUpadesha = plan.resolved.invocation.dhatu.upadesha,
            operationName = plan.resolved.operation.name,
            requiredSanadi = plan.resolved.operation.trigger.requiredSanadi.sorted().joinToString(","),
            bindings = plan.resolved.context.bindings,
            nominalBindings = plan.resolved.context.nominalBindings,
            copularPredicate = plan.resolved.context.copularPredicate,
        )
    }

    /** Makes ordinary leaf result flow explicit through LastResult and destination stores. */
    fun lowerLeafValues(plan: ExecutionPlan): List<CompilerInstruction> {
        if (plan.resolved.operation.controlSignal == dev.panini.execution.ExecutionControlSignal.RETURN_PROCEDURE) {
            val value = requireNotNull(plan.resolved.context.bindings[Karaka.KARMAN])
            val operands = lowerParticipantOperands(value)
            require(operands.size == 1) { "A procedure return requires one value." }
            return operands.single() + CompilerInstruction.RequestProcedureReturn
        }
        if (plan.resolved.operation.controlSignal == null) {
            lowerPrimitiveLeafValues(plan)?.let { return it }
        }
        val lowered = lowerLeaf(plan)
        if (lowered !is CompilerInstruction.Call) return listOf(lowered)
        val bindingKaraka = plan.resolved.operation.resultBindingKaraka
        val destination = bindingKaraka?.let {
            plan.resolved.context.bindings[it]?.bindingName()
                ?: plan.resolved.invocation.bindings[it]?.bindingName()
        }
        return buildList {
            add(lowered)
            if (destination != null) add(CompilerInstruction.Duplicate)
            add(CompilerInstruction.Store("LastResult"))
            destination?.let { add(CompilerInstruction.Store(it)) }
        }.also(CompilerIrVerifier::verify)
    }

    /** The loop's परिणाम record lives apart from values, as the interpreter keeps it in its record store, so a value named परिणाम is never overwritten. */
    const val LOOP_RECORD: String = "__pvm_loop_record"

    fun lowerLoopTarget(plan: ExecutionPlan): List<CompilerInstruction> = buildList {
        add(CompilerInstruction.Load(LOOP_RECORD))
        add(CompilerInstruction.LoadField("अवस्था"))
        add(CompilerInstruction.Store("चक्रफल"))
        add(lowerLeaf(plan))
        add(CompilerInstruction.Pop)
        add(CompilerInstruction.Load(LOOP_RECORD))
        add(CompilerInstruction.Store("LastResult"))
    }.also(CompilerIrVerifier::verify)

    /** Lowers a numeric comparison into operand loads followed by a boolean comparison. */
    fun lowerCondition(plan: ExecutionPlan): List<CompilerInstruction> {
        if (plan.resolved.operation.name == "न्यूनता") {
            val operator = copularOrderOperator(plan)
            val subject = plan.resolved.context.bindings[Karaka.KARTR]?.let(::lowerOperands)
            val standard = plan.resolved.context.nominalBindings[dev.panini.execution.NominalOperandRole.COMPARISON_STANDARD]?.let(::lowerOperands)
            if (operator != null && subject?.size == 1 && standard?.size == 1) {
                return subject.single() + standard.single() + CompilerInstruction.Compare(operator)
            }
        }
        if (plan.resolved.operation.name != "सङ्ख्यातुलना") {
            return lowerGenericCondition(plan)
        }
        val operands = plan.resolved.context.bindings[Karaka.KARMAN]
            ?.let(::lowerOperands)
            .orEmpty()
        if (operands.size < 2) return lowerGenericCondition(plan)
        val operator = if (dev.panini.core.Upasarga.NI in plan.resolved.operation.trigger.requiredUpasargaIdentities) {
            ComparisonOperator.LESS_THAN
        } else {
            ComparisonOperator.GREATER_THAN
        }
        return buildList {
            addAll(operands[0])
            addAll(operands[1])
            add(CompilerInstruction.Compare(operator))
        }
    }

    private fun copularOrderOperator(plan: ExecutionPlan): ComparisonOperator? =
        when (plan.resolved.context.copularPredicate) {
            dev.panini.execution.CopularPredicate.LESS_THAN -> ComparisonOperator.LESS_THAN
            dev.panini.execution.CopularPredicate.GREATER_THAN -> ComparisonOperator.GREATER_THAN
            else -> null
        }

    /** A condition is judged, not performed: a loop may ask what it reported, but फल is not touched. */
    private fun lowerGenericCondition(plan: ExecutionPlan): List<CompilerInstruction> =
        lowerPrimitiveLeafValues(plan)?.let { primitive ->
            if (primitive.last() == CompilerInstruction.Store("LastResult")) primitive.dropLast(1) +
                CompilerInstruction.Duplicate + CompilerInstruction.Store(CONDITION_RESULT) + CompilerInstruction.Booleanize
            else primitive + CompilerInstruction.LoadLastResult + CompilerInstruction.Booleanize
        } ?: listOf(
            lowerLeaf(plan),
            CompilerInstruction.Duplicate,
            CompilerInstruction.Store(CONDITION_RESULT),
            CompilerInstruction.Booleanize,
        )

    /** Lowers primitive numeric folds and single-value assignment without action dispatch. */
    private fun lowerPrimitiveLeafValues(plan: ExecutionPlan): List<CompilerInstruction>? {
        val operation = plan.resolved.operation.name
        val naturalOperation = NaturalOperationResolver.resolve(plan.resolved)
        val arithmetic = when (operation) {
            "सङ्ख्यायोजनम्" -> ArithmeticOperator.ADD
            "सङ्ख्यावियोगः" -> ArithmeticOperator.SUBTRACT
            "सङ्ख्यागुणनम्" -> ArithmeticOperator.MULTIPLY
            "सङ्ख्याहरणम्" -> ArithmeticOperator.DIVIDE
            "सङ्ख्याशेषः" -> ArithmeticOperator.REMAINDER
            "सङ्ख्यान्यूनत्वम्" -> ArithmeticOperator.MINIMUM
            "सङ्ख्याघातः" -> ArithmeticOperator.POWER
            "कर्णसाधनम्" -> ArithmeticOperator.HYPOTENUSE
            else -> null
        }
        val collection = when {
            naturalOperation is NaturalOperation.CollectionCardinality -> CollectionOperator.LENGTH
            else -> when (operation) {
            "सूचीविलोमः" -> CollectionOperator.REVERSE
            "सूचीसंयोगः" -> CollectionOperator.CONCAT
            "सूचीस्थानम्" -> CollectionOperator.INDEX
            "सूचीस्थानान्वेषणम्" -> CollectionOperator.INDEX_OF
            "सूच्यस्तित्वम्" -> CollectionOperator.CONTAINS
            "सूचीनिक्षेपणम्" -> CollectionOperator.APPEND
            "सूचीप्रतिस्थापनम्" -> CollectionOperator.REPLACE
            "सूचीस्थानविनिमयः" -> CollectionOperator.EXCHANGE
            "सूचीस्थाननिक्षेपणम्" -> CollectionOperator.INSERT_AT
            "सूचीस्थाननिष्कासनम्" -> CollectionOperator.REMOVE_AT
            "सूच्यन्त्यनिष्कासनम्" -> CollectionOperator.POP_PAIR
            "सूच्युद्धरणम्" -> CollectionOperator.POP
            "सूचीविभागः" -> CollectionOperator.SLICE
            "सूचीप्रसारणम्" -> CollectionOperator.FLATTEN
            else -> null
            }
        }
        val operands = plan.resolved.context.bindings[Karaka.KARMAN]
            ?.let(::lowerOperands)
            .orEmpty()
        val valueInstructions = when {
            naturalOperation is NaturalOperation.CollectionSummation ->
                (lowerSingleCollectionValue(naturalOperation.collection) ?: return null) +
                    CompilerInstruction.Collection(CollectionOperator.SUM_NUMBER_MEMBERS)
            operation == "न्यूनता" -> {
                val operator = copularOrderOperator(plan) ?: return null
                val subject = plan.resolved.context.bindings[Karaka.KARTR]?.let(::lowerOperands)
                val standard = plan.resolved.context.nominalBindings[dev.panini.execution.NominalOperandRole.COMPARISON_STANDARD]?.let(::lowerOperands)
                if (subject?.size != 1 || standard?.size != 1) return null
                subject.single() + standard.single() + CompilerInstruction.Compare(operator)
            }
            operation == "सूचीसङ्ग्रहः" &&
                naturalOperation is NaturalOperation.CollectionFormation -> buildList {
                val members = naturalOperation.items?.let(::lowerParticipantOperands).orEmpty()
                members.forEach(::addAll)
                add(CompilerInstruction.BuildList(members.size,
                    plan.resolved.context.metadata["listMemberType"]?.let(dev.panini.execution.ListMemberType::valueOf)))
            }
            operation == "प्रदर्शनम्" -> {
                val expression = plan.resolved.context.bindings[Karaka.KARMAN]
                    ?: plan.resolved.context.bindings[Karaka.KARTR]
                    ?: return null
                val values = lowerDisplayOperands(expression) ?: return null
                buildList {
                    values.forEach(::addAll)
                    add(CompilerInstruction.RenderText(values.size))
                }
            }
            operation == "युग्मत्वम्" && operands.isNotEmpty() ->
                operands.first() + CompilerInstruction.IsEven
            operation == "वर्धनम्" && operands.isNotEmpty() ->
                operands.first() + CompilerInstruction.NumericUnary(NumericUnaryOperator.SCALE_DOUBLE)
            operation == "सङ्ख्यामूलम्" && operands.isNotEmpty() ->
                operands.first() + CompilerInstruction.NumericUnary(NumericUnaryOperator.EXACT_SQUARE_ROOT)
            operation == "सङ्ख्यागणनम्" && operands.isNotEmpty() -> buildList {
                operands.forEach(::addAll)
                add(CompilerInstruction.BuildList(operands.size))
                add(CompilerInstruction.Collection(CollectionOperator.LENGTH))
            }
            operation == "सङ्ख्यासाम्यम्" && operands.isNotEmpty() -> buildList {
                addAll(operands.first())
                operands.drop(1).forEach { operand ->
                    addAll(operand)
                    add(CompilerInstruction.Arithmetic(ArithmeticOperator.ADD))
                }
                add(numberConstant(operands.size.toLong()))
                add(CompilerInstruction.Arithmetic(ArithmeticOperator.DIVIDE))
            }
            arithmetic != null && operands.isNotEmpty() -> buildList {
                addAll(operands.first())
                operands.drop(1).forEach { operand ->
                    addAll(operand)
                    add(CompilerInstruction.Arithmetic(arithmetic))
                }
            }
            operation == "वर्णसंहिता" -> {
                val list = plan.resolved.context.bindings[Karaka.KARMAN]?.let(::lowerSingleCollectionValue) ?: return null
                list + CompilerInstruction.Collection(CollectionOperator.SAMHITA)
            }
            operation == "वर्णविभागः" -> {
                // सदस्याद् वर्णान्: a self-form word names a bound value when one exists, as the interpreter resolves it.
                val source = plan.resolved.context.bindings[Karaka.APADANA] ?: return null
                val word = (source as? ExecutionExpression.Pada)?.takeIf { pada ->
                    Samjna.REFERENCE !in pada.samjnas && (pada.value == null || (pada.value as? SanskritValue.Shabda)?.text == pada.prakriti)
                }?.let { pada -> listOf(CompilerInstruction.ResolveArgument(pada.prakriti, SanskritValue.Shabda(pada.prakriti))) }
                    ?: lowerOperand(source) ?: return null
                word + CompilerInstruction.Collection(CollectionOperator.VARNAS)
            }
            naturalOperation is NaturalOperation.CollectionCardinality -> {
                val list = lowerSingleCollectionValue(naturalOperation.collection) ?: return null
                list + CompilerInstruction.Collection(CollectionOperator.LENGTH)
            }
            collection in setOf(
                CollectionOperator.LENGTH,
                CollectionOperator.REVERSE,
                CollectionOperator.FLATTEN,
            ) && operands.size == 1 -> operands.single() +
                CompilerInstruction.Collection(requireNotNull(collection))
            collection == CollectionOperator.CONCAT -> {
                val naturalFrame = naturalOperation as? NaturalOperation.CollectionConcatenation ?: return null
                val values = naturalFrame.collections.map { lowerSingleCollectionValue(it) ?: return null }
                values.drop(1).fold(values.first()) { accumulated, value ->
                    accumulated + value + CompilerInstruction.Collection(CollectionOperator.CONCAT)
                }
            }
            collection == CollectionOperator.INDEX -> {
                val naturalFrame = naturalOperation as? NaturalOperation.IndexedRetrieval ?: return null
                val list = lowerSingleCollectionValue(naturalFrame.collection)
                    ?: return null
                val index = lowerPositionOrKey(naturalFrame.index) ?: return null
                list + index + CompilerInstruction.Collection(CollectionOperator.INDEX)
            }
            collection == CollectionOperator.INDEX_OF -> {
                val naturalFrame = naturalOperation as? NaturalOperation.CollectionPosition
                    ?: return null
                val list = lowerSingleCollectionValue(naturalFrame.collection) ?: return null
                val item = lowerMember(naturalFrame.item) ?: return null
                list + item + CompilerInstruction.Collection(CollectionOperator.INDEX_OF)
            }
            collection == CollectionOperator.CONTAINS -> {
                val naturalFrame = naturalOperation as? NaturalOperation.CollectionMembership
                val list = (naturalFrame?.collection
                    ?: plan.resolved.context.bindings[Karaka.KARMAN])
                    ?.let(::lowerSingleCollectionValue)
                    // यण् रामायणे अस्ति: a locative name that holds nothing is the word itself, searched by varṇas.
                    ?.map { if (it is CompilerInstruction.Load && it.name != dev.panini.execution.Kosha.NAME) it.copy(orWord = true) else it }
                    ?: return null
                val query = (naturalFrame?.item
                    ?: plan.resolved.context.bindings[Karaka.KARANA]
                    ?: plan.resolved.context.bindings[Karaka.KARTR])
                    ?.let(::lowerOperand)
                    ?: return null
                list + query + CompilerInstruction.Collection(CollectionOperator.CONTAINS)
            }
            collection == CollectionOperator.APPEND -> {
                val naturalFrame = naturalOperation as? NaturalOperation.CollectionInsertion
                val (list, item) = if (naturalFrame != null) {
                    val destination = lowerSingleCollectionValue(naturalFrame.collection) ?: return null
                    val inserted = lowerOperand(naturalFrame.item) ?: return null
                    destination to inserted
                } else {
                    val expression = plan.resolved.context.bindings[Karaka.KARMAN] ?: return null
                    val members = (expression as? ExecutionExpression.Coordination)?.members ?: return null
                    if (members.size != 2) return null
                    val destination = lowerSingleCollectionValue(members[0]) ?: return null
                    val inserted = lowerOperand(members[1]) ?: return null
                    destination to inserted
                }
                list + item + CompilerInstruction.Collection(CollectionOperator.APPEND)
            }
            collection == CollectionOperator.REPLACE -> {
                val frame = naturalOperation as? NaturalOperation.IndexedReplacement ?: return null
                val list = lowerSingleCollectionValue(frame.collection) ?: return null
                val index = lowerPositionOrKey(frame.index) ?: return null
                val replacement = lowerMember(frame.replacement) ?: return null
                list + index + replacement + CompilerInstruction.Collection(CollectionOperator.REPLACE)
            }
            collection == CollectionOperator.EXCHANGE -> {
                val frame = naturalOperation as? NaturalOperation.IndexedExchange ?: return null
                val list = lowerSingleCollectionValue(frame.collection) ?: return null
                val first = lowerNumericOperand(frame.firstIndex, allowOrdinal = true) ?: return null
                val second = lowerNumericOperand(frame.secondIndex, allowOrdinal = true) ?: return null
                list + first + second + CompilerInstruction.Collection(CollectionOperator.EXCHANGE)
            }
            collection == CollectionOperator.INSERT_AT -> {
                val frame = naturalOperation as? NaturalOperation.IndexedInsertion ?: return null
                val list = lowerSingleCollectionValue(frame.collection) ?: return null
                val index = lowerNumericOperand(frame.index, allowOrdinal = true) ?: return null
                val inserted = lowerMember(frame.inserted) ?: return null
                list + index + inserted + CompilerInstruction.Collection(CollectionOperator.INSERT_AT)
            }
            collection == CollectionOperator.REMOVE_AT -> {
                val frame = naturalOperation as? NaturalOperation.IndexedRemoval ?: return null
                val list = lowerSingleCollectionValue(frame.collection) ?: return null
                val index = lowerNumericOperand(frame.index, allowOrdinal = true) ?: return null
                list + index + CompilerInstruction.Collection(CollectionOperator.REMOVE_AT)
            }
            collection == CollectionOperator.POP_PAIR -> {
                val frame = naturalOperation as? NaturalOperation.FinalRemoval ?: return null
                val list = lowerSingleCollectionValue(frame.collection) ?: return null
                list + CompilerInstruction.Collection(CollectionOperator.POP_PAIR)
            }
            collection == CollectionOperator.POP -> {
                val frame = naturalOperation as? NaturalOperation.CollectionExtraction
                val member = frame?.member as? ExecutionExpression.Pada
                if (member?.memberSelection == dev.panini.execution.CollectionMemberSelection.ORDINAL) {
                    val list = lowerSingleCollectionValue(frame.collection) ?: return null
                    val position = member.value as? SanskritValue.Purana ?: return null
                    list + CompilerInstruction.Constant(position) + CompilerInstruction.Collection(CollectionOperator.INDEX)
                } else {
                    if (frame != null && member?.memberSelection !=
                        dev.panini.execution.CollectionMemberSelection.FINAL) return null
                    val list = (frame?.collection ?: plan.resolved.context.bindings[Karaka.KARMAN])
                        ?.let(::lowerSingleCollectionValue)
                        ?: return null
                    list + CompilerInstruction.Collection(CollectionOperator.POP)
                }
            }
            collection == CollectionOperator.SLICE -> {
                val naturalFrame = naturalOperation as? NaturalOperation.CollectionSlice
                val list = (naturalFrame?.collection ?: plan.resolved.context.bindings[Karaka.KARMAN])
                    ?.let(::lowerSingleCollectionValue)
                    ?: return null
                val start = (naturalFrame?.start ?: plan.resolved.context.bindings[Karaka.KARANA])
                    ?.let(::lowerNumericOperand)
                    ?: return null
                val end = (naturalFrame?.endInclusive ?: plan.resolved.context.bindings[Karaka.SAMPRADANA])
                    ?.let(::lowerNumericOperand)
                    ?: return null
                list + start + end + CompilerInstruction.Collection(CollectionOperator.SLICE)
            }
            naturalOperation is NaturalOperation.StatePlacement -> naturalOperation.value
                .let(::lowerAssignmentOperand)
                ?: return null
            operation == "मूल्यदानम्" -> plan.resolved.context.bindings[Karaka.KARMAN]
                ?.let(::lowerAssignmentOperand)
                ?: return null
            else -> return null
        }
        val destination = plan.resolved.operation.resultBindingKaraka
            ?.let(plan.resolved.context.bindings::get)
            ?.bindingName()
            ?: plan.resolved.operation.resultBindingKaraka
                ?.let(plan.resolved.invocation.bindings::get)
                ?.bindingName()
        return buildList {
            addAll(valueInstructions)
            if (destination != null) add(CompilerInstruction.Duplicate)
            add(CompilerInstruction.Store("LastResult"))
            destination?.let { add(CompilerInstruction.Store(it)) }
        }.also(CompilerIrVerifier::verify)
    }

    internal fun lowerHistoryOperands(expression: ExecutionExpression): List<List<CompilerInstruction>> = when (expression) {
        is ExecutionExpression.Coordination -> expression.members.flatMap(::lowerHistoryOperands)
        is ExecutionExpression.Reference -> listOf(listOf(CompilerInstruction.Load(expression.name)))
        else -> lowerParticipantOperands(expression)
    }

    internal fun lowerParticipantOperands(expression: ExecutionExpression): List<List<CompilerInstruction>> = when (expression) {
        is ExecutionExpression.Coordination -> expression.members.flatMap(::lowerParticipantOperands)
        is ExecutionExpression.TypedOperand -> listOf(lowerTypedOperand(expression))
        is ExecutionExpression.Reference -> listOf(listOf(
            if (expression.name == "LastResult") CompilerInstruction.LoadLastResult
            else CompilerInstruction.ResolveArgument(expression.name, SanskritValue.Shabda(expression.name))))
        is ExecutionExpression.Pada -> listOf(listOf(
            if (Samjna.REFERENCE in expression.samjnas) CompilerInstruction.LoadLastResult
            else CompilerInstruction.Constant(expression.value ?: SanskritValue.of(expression.prakriti, expression.samjnas))))
        is ExecutionExpression.Superlative -> listOfNotNull(lowerSuperlative(expression))
    }

    /** उत्तरेषु न्यूनतमः: load the group, then choose its extreme member. */
    private fun lowerSuperlative(expression: ExecutionExpression.Superlative): List<CompilerInstruction>? =
        // A keyed superlative is left to the runtime expression, which compares the members' values under the key.
        if (expression.key != null) null else lowerSingleCollectionValue(expression.group)?.plus(CompilerInstruction.Collection(
            if (expression.predicate == dev.panini.execution.CopularPredicate.LESS_THAN) CollectionOperator.LEAST
            else CollectionOperator.GREATEST))

    private fun lowerOperands(expression: ExecutionExpression): List<List<CompilerInstruction>>? = when (expression) {
        is ExecutionExpression.Coordination -> expression.members.map { member ->
            lowerOperand(member) ?: return null
        }
        else -> listOf(lowerOperand(expression) ?: return null)
    }

    /** Display can bypass action dispatch only when every operand is already an explicit value/reference. */
    private fun lowerDisplayOperands(expression: ExecutionExpression): List<List<CompilerInstruction>>? = when (expression) {
        is ExecutionExpression.Coordination -> expression.members.map { member ->
            lowerDisplayOperand(member) ?: return null
        }
        else -> listOf(lowerDisplayOperand(expression) ?: return null)
    }

    private fun lowerDisplayOperand(expression: ExecutionExpression): List<CompilerInstruction>? = when (expression) {
        is ExecutionExpression.Pada -> if (Samjna.REFERENCE in expression.samjnas) {
            listOf(CompilerInstruction.LoadLastResult)
        } else expression.value?.let { listOf(CompilerInstruction.Constant(it)) }
        is ExecutionExpression.TypedOperand -> lowerTypedOperand(expression)
        is ExecutionExpression.Reference -> listOf(
            if (expression.name == "LastResult") CompilerInstruction.LoadLastResult
            else CompilerInstruction.ResolveArgument(expression.name, SanskritValue.Shabda(expression.name)),
        )
        is ExecutionExpression.Coordination -> null
        is ExecutionExpression.Superlative -> lowerSuperlative(expression)
    }

    private fun lowerOperand(expression: ExecutionExpression): List<CompilerInstruction>? = when (expression) {
        is ExecutionExpression.Pada -> if (Samjna.REFERENCE in expression.samjnas) {
            listOf(CompilerInstruction.LoadLastResult)
        } else expression.value?.let {
            listOf(CompilerInstruction.Constant(it))
        } ?: listOf(CompilerInstruction.Load(expression.prakriti))
        is ExecutionExpression.TypedOperand -> lowerTypedOperand(expression)
        is ExecutionExpression.Reference -> listOf(
            if (expression.name == "LastResult") CompilerInstruction.LoadLastResult
            else CompilerInstruction.Load(expression.name),
        )
        is ExecutionExpression.Coordination -> null
        is ExecutionExpression.Superlative -> lowerSuperlative(expression)
    }

    /** A collection position is numeric: unresolved/self-form padas are state references, not text literals. */
    // A position, or a kośa key: a plain word with no stored value is the key itself, as in the interpreter.
    private fun lowerPositionOrKey(expression: ExecutionExpression): List<CompilerInstruction>? =
        if (expression is ExecutionExpression.Pada && Samjna.REFERENCE !in expression.samjnas &&
            (expression.value == null || expression.value is SanskritValue.Shabda))
            listOf(CompilerInstruction.Load(expression.prakriti, orWord = true))
        else lowerNumericOperand(expression, allowOrdinal = true)

    private fun lowerNumericOperand(expression: ExecutionExpression, allowOrdinal: Boolean = false): List<CompilerInstruction>? = when (expression) {
        is ExecutionExpression.Pada -> if (Samjna.REFERENCE in expression.samjnas) {
            listOf(CompilerInstruction.LoadLastResult)
        } else when (val value = expression.value) {
                is SanskritValue.Sankhya -> listOf(CompilerInstruction.Constant(value))
                is SanskritValue.Purana -> if (allowOrdinal) listOf(CompilerInstruction.Constant(value)) else null
                null, is SanskritValue.Shabda -> listOf(CompilerInstruction.Load(expression.prakriti))
                else -> null
            }
        is ExecutionExpression.TypedOperand -> if (expression.referenceName != null || expression.value is SanskritValue.Sankhya ||
            allowOrdinal && expression.value is SanskritValue.Purana)
            lowerTypedOperand(expression) else null
        is ExecutionExpression.Reference -> listOf(
            if (expression.name == "LastResult") CompilerInstruction.LoadLastResult
            else CompilerInstruction.Load(expression.name),
        )
        is ExecutionExpression.Coordination -> null
        is ExecutionExpression.Superlative -> lowerSuperlative(expression)
    }

    private fun lowerSingleCollectionValue(expression: ExecutionExpression): List<CompilerInstruction>? = when (expression) {
        is ExecutionExpression.Reference -> lowerOperand(expression)
        is ExecutionExpression.Pada -> if (Samjna.REFERENCE in expression.samjnas) {
            listOf(CompilerInstruction.LoadLastResult)
        } else when (val value = expression.value) {
                null -> listOf(CompilerInstruction.Load(expression.prakriti))
                is SanskritValue.Suchi, is SanskritValue.Gana -> listOf(CompilerInstruction.Constant(value))
                is SanskritValue.Purana -> listOf(CompilerInstruction.Load(expression.prakriti))
                is SanskritValue.Sankhya -> value.takeIf { it.word == expression.prakriti }
                    ?.let { listOf(CompilerInstruction.Load(expression.prakriti)) }
                is SanskritValue.Shabda -> value.takeIf { it.text == expression.prakriti }
                    ?.let { listOf(CompilerInstruction.Load(expression.prakriti)) }
                else -> null
            }
        is ExecutionExpression.TypedOperand -> if (expression.referenceName != null ||
            expression.value is SanskritValue.Suchi || expression.value is SanskritValue.Gana)
            lowerTypedOperand(expression) else null
        is ExecutionExpression.Coordination -> null
        // A superlative names one member, not a collection.
        is ExecutionExpression.Superlative -> null
    }

    /** One member of a list: a word with no stored value is itself the member (1.1.68), as in the interpreter. */
    private fun lowerMember(expression: ExecutionExpression): List<CompilerInstruction>? =
        if (expression is ExecutionExpression.Coordination) null
        else lowerAssignmentOperand(expression) ?: lowerOperand(expression)

    private fun lowerAssignmentOperand(expression: ExecutionExpression): List<CompilerInstruction>? = when (expression) {
        is ExecutionExpression.Reference -> if (expression.name == "LastResult" || expression.name.startsWith("__")) lowerOperand(expression)
            else listOf(CompilerInstruction.Load(expression.name, orWord = true))
        is ExecutionExpression.Pada -> when (expression.value) {
            // An unstored word is stored as itself, as in the interpreter.
            null -> if (Samjna.REFERENCE in expression.samjnas) lowerOperand(expression)
                else listOf(CompilerInstruction.Load(expression.prakriti, orWord = true))
            // An intrinsic literal (a number, a truth value, a pratyāhāra's varṇas) is stored as it is.
            is SanskritValue.Sankhya, is SanskritValue.Satya, is SanskritValue.Gana ->
                expression.takeUnless { Samjna.REFERENCE in it.samjnas }?.let(::lowerOperand)
            else -> null
        }
        is ExecutionExpression.Coordination -> buildList {
            expression.members.forEach { member ->
                addAll(lowerAssignmentOperand(member) ?: return null)
            }
            add(CompilerInstruction.BuildList(expression.members.size))
        }
        is ExecutionExpression.TypedOperand -> lowerTypedOperand(expression)
        is ExecutionExpression.Superlative -> lowerSuperlative(expression)
    }

    private fun lowerTypedOperand(expression: ExecutionExpression.TypedOperand): List<CompilerInstruction> = listOf(
        expression.referenceName?.let { CompilerInstruction.ResolveArgument(it, expression.value) }
            ?: CompilerInstruction.Constant(expression.value))
}

/** Checks structural invariants required by every compiler backend. */
internal object CompilerIrVerifier {
    fun verify(
        instructions: List<CompilerInstruction>,
        initialValueKinds: Map<String, CompilerValueKind> = emptyMap(),
    ) {
        val labels = instructions.filterIsInstance<CompilerInstruction.Label>()
        val duplicate = labels.groupingBy { it.name }.eachCount().entries.firstOrNull { it.value > 1 }
        require(duplicate == null) { "Duplicate IR label: ${duplicate?.key}" }

        val labelNames = labels.mapTo(mutableSetOf()) { it.name }
        instructions.forEach { instruction ->
            val target = when (instruction) {
                is CompilerInstruction.Branch -> instruction.target
                is CompilerInstruction.Jump -> instruction.target
                else -> null
            }
            require(target == null || target in labelNames) { "Unknown IR label: $target" }
        }

        val localNames = instructions.filterIsInstance<CompilerInstruction.StoreLocal>()
            .mapTo(mutableSetOf()) { it.name }
        instructions.forEach { instruction ->
            val local = (instruction as? CompilerInstruction.LoadLocal)?.name
            require(local == null || local in localNames) { "Unknown IR local: $local" }
        }

        val conditions = instructions.filterIsInstance<CompilerInstruction.InitializeLoopCondition>()
        val duplicateCondition = conditions.groupingBy { it.name }.eachCount().entries
            .firstOrNull { it.value > 1 }
        require(duplicateCondition == null) {
            "Duplicate IR loop condition: ${duplicateCondition?.key}"
        }
        val conditionNames = conditions.mapTo(mutableSetOf()) { it.name }
        instructions.forEach { instruction ->
            val condition = when (instruction) {
                is CompilerInstruction.TestLoopCondition -> instruction.name
                is CompilerInstruction.CaptureReportedCondition -> instruction.name
                else -> null
            }
            require(condition == null || condition in conditionNames) {
                "Unknown IR loop condition: $condition"
            }
        }
        verifyValueStack(instructions, initialValueKinds)
    }

    private fun verifyValueStack(
        instructions: List<CompilerInstruction>,
        initialValueKinds: Map<String, CompilerValueKind>,
    ) {
        if (instructions.isEmpty()) return
        val labelIndices = instructions.mapIndexedNotNull { index, instruction ->
            (instruction as? CompilerInstruction.Label)?.name?.let { it to index }
        }.toMap()
        val states = mutableMapOf(0 to ValueState(values = initialValueKinds))
        val pending = ArrayDeque<Int>().apply { add(0) }
        while (pending.isNotEmpty()) {
            val index = pending.removeFirst()
            if (index !in instructions.indices) continue
            val instruction = instructions[index]
            val before = requireNotNull(states[index])
            val stackAfter = applyStackEffect(before, instruction, index)
            val after = when (instruction) {
                is CompilerInstruction.Store -> before.copy(
                    stack = stackAfter,
                    values = before.values + (instruction.name to before.stack.last()),
                )
                is CompilerInstruction.StoreLocal -> before.copy(
                    stack = stackAfter,
                    locals = before.locals + (instruction.name to before.stack.last()),
                )
                CompilerInstruction.RequestProcedureReturn -> before.copy(
                    stack = stackAfter,
                    values = before.values + ("LastResult" to before.stack.last()),
                )
                is CompilerInstruction.InvokeProcedure -> before.copy(
                    stack = stackAfter,
                    values = instruction.resultKind?.let { before.values + ("LastResult" to it) } ?: before.values,
                )
                is CompilerInstruction.InvokeDependencyProcedure -> before.copy(
                    stack = stackAfter,
                    values = instruction.resultKind?.let { before.values + ("LastResult" to it) } ?: before.values,
                )
                else -> before.copy(stack = stackAfter)
            }
            val successors = when (instruction) {
                is CompilerInstruction.Jump -> listOf(requireNotNull(labelIndices[instruction.target]))
                // Any instruction of the guarded region may fail into the handler, which starts with an empty stack.
                is CompilerInstruction.TryFault -> listOfNotNull((index + 1).takeIf { it < instructions.size },
                    requireNotNull(labelIndices[instruction.handler]))
                is CompilerInstruction.Branch -> listOfNotNull(
                    requireNotNull(labelIndices[instruction.target]),
                    (index + 1).takeIf { it < instructions.size },
                )
                CompilerInstruction.Return, CompilerInstruction.AbortTrial -> emptyList()
                else -> listOfNotNull((index + 1).takeIf { it < instructions.size })
            }
            successors.forEach { successor ->
                val previous = states[successor]
                val merged = previous?.merge(after, successor) ?: after
                if (previous == null || merged != previous) {
                    states[successor] = merged
                    pending.add(successor)
                }
            }
            if (successors.isEmpty()) {
                require(after.stack.isEmpty()) {
                    "IR leaves ${after.stack.size} value(s) on the stack at instruction $index"
                }
            }
        }
    }

    private fun applyStackEffect(
        state: ValueState,
        instruction: CompilerInstruction,
        index: Int,
    ): List<ValueKind> {
        val before = state.stack
        fun pop(expected: ValueKind? = null): Pair<List<ValueKind>, ValueKind> {
            require(before.isNotEmpty()) { "IR value stack underflow at instruction $index: $instruction" }
            val actual = before.last()
            require(expected == null || actual == expected || actual == ValueKind.UNKNOWN) {
                "IR expected $expected but found $actual at instruction $index: $instruction"
            }
            return before.dropLast(1) to actual
        }
        return when (instruction) {
            is CompilerInstruction.Constant -> before + when (instruction.value) {
                is SanskritValue.Purana -> ValueKind.ORDINAL
                is SanskritValue.Sankhya, is SanskritValue.MahaSankhya, is SanskritValue.Rational -> ValueKind.NUMBER
                is SanskritValue.Satya -> ValueKind.BOOLEAN
                is SanskritValue.Shabda -> ValueKind.TEXT
                is SanskritValue.Suchi, is SanskritValue.Gana -> ValueKind.LIST
                is SanskritValue.Rupa -> ValueKind.RECORD
                is SanskritValue.Range -> ValueKind.RANGE
                else -> ValueKind.VALUE
            }
            is CompilerInstruction.Load -> before + (state.values[instruction.name] ?: ValueKind.UNKNOWN)
            is CompilerInstruction.LoadActionResult -> before + ValueKind.UNKNOWN
            is CompilerInstruction.LoadOrdinalActionResult -> before + ValueKind.UNKNOWN
            is CompilerInstruction.LoadActionParticipants -> before + ValueKind.UNKNOWN
            is CompilerInstruction.LoadOrdinalActionParticipants -> before + ValueKind.UNKNOWN
            is CompilerInstruction.CallParticipantGroup -> {
                require(instruction.historyParticipants.all { it.projection != null && it.ambiguousIndex == null }) {
                    "Compiled participant history requires resolved occurrence projections"
                }
                require(instruction.dhatuUpadesha.isNotBlank()) { "Participant-group calls require canonical dhātu identity" }
                require(instruction.otherBindings.keys.none { it == Karaka.KARMAN || it == Karaka.ANIRDHARITA }) {
                    "Participant-group auxiliary bindings must not replace its object group"
                }
                require(instruction.selectedOperation == null || instruction.selectedOperation in participantGroupOperations) {
                    "Unsupported selected participant-group operation"
                }
                pop(ValueKind.LIST).first + ValueKind.UNKNOWN
            }
            is CompilerInstruction.LoadLocal -> before + (state.locals[instruction.name] ?: ValueKind.UNKNOWN)
            is CompilerInstruction.ResolveArgument -> before + ValueKind.UNKNOWN
            CompilerInstruction.LoadLastResult -> before + (state.values["LastResult"] ?: ValueKind.UNKNOWN)
            CompilerInstruction.Duplicate -> {
                val value = pop().second
                before + value
            }
            CompilerInstruction.Pop -> pop().first
            CompilerInstruction.CheckCollectionIteration -> {
                val (remaining, kind) = pop()
                require(kind in setOf(ValueKind.NUMBER, ValueKind.UNKNOWN, ValueKind.VALUE)) {
                    "IR collection iteration requires a number at instruction $index"
                }
                remaining
            }
            CompilerInstruction.CheckNumericProhibition -> {
                require(before.size >= 2) { "IR numeric prohibition stack underflow at instruction $index" }
                before.dropLast(2)
            }
            is CompilerInstruction.CheckParameterSchema -> before
            is CompilerInstruction.CheckProcedureResultSchema -> {
                require(instruction.schema.isNotBlank()) { "IR result schema must not be blank" }
                require(instruction.fields.all { it.isNotBlank() } &&
                    instruction.fields.distinct().size == instruction.fields.size) {
                    "IR result schema fields must be nonblank and unique"
                }
                before
            }
            is CompilerInstruction.PackOperands -> {
                val size = instruction.expandGroups.size
                require(size > 0 && before.size >= size) { "IR operand packing stack underflow at instruction $index" }
                before.dropLast(size) + if (instruction.asGroup) ValueKind.LIST else ValueKind.UNKNOWN
            }
            is CompilerInstruction.FoldNumericOperands -> {
                require(instruction.operator in setOf(ArithmeticOperator.ADD, ArithmeticOperator.SUBTRACT,
                    ArithmeticOperator.MULTIPLY, ArithmeticOperator.DIVIDE, ArithmeticOperator.REMAINDER)) {
                    "Unsupported IR numeric-fold operator: ${instruction.operator}"
                }
                require(instruction.minimumOperands > 0) { "IR numeric fold requires a positive operand minimum" }
                val size = instruction.expandGroups.size
                require(size > 0 && before.size >= size) { "IR numeric fold stack underflow at instruction $index" }
                before.takeLast(size).forEachIndexed { operand, kind ->
                    val expected = if (instruction.expandGroups[operand]) ValueKind.LIST else ValueKind.NUMBER
                    require(kind == expected || kind == ValueKind.UNKNOWN) {
                        "IR numeric fold requires $expected at operand $operand, instruction $index"
                    }
                }
                before.dropLast(size) + ValueKind.NUMBER
            }
            is CompilerInstruction.BuildList -> {
                require(instruction.size >= 0) { "IR list size must not be negative at instruction $index" }
                require(before.size >= instruction.size) {
                    "IR value stack underflow at instruction $index: $instruction"
                }
                before.dropLast(instruction.size) + ValueKind.LIST
            }
            is CompilerInstruction.BuildRecord -> {
                require(instruction.fields.distinct().size == instruction.fields.size) {
                    "IR record fields must be unique at instruction $index"
                }
                require(before.size >= instruction.fields.size) {
                    "IR value stack underflow at instruction $index: $instruction"
                }
                before.dropLast(instruction.fields.size) + ValueKind.RECORD
            }
            is CompilerInstruction.LoadField,
            is CompilerInstruction.LoadFieldOrLopa,
            is CompilerInstruction.Asked,
            -> pop().first + ValueKind.UNKNOWN
            CompilerInstruction.ResolveRecordReference -> pop().first + ValueKind.RECORD
            is CompilerInstruction.RenderText -> {
                require(instruction.size >= 0) { "IR text operand count must not be negative at instruction $index" }
                require(before.size >= instruction.size) {
                    "IR value stack underflow at instruction $index: $instruction"
                }
                before.dropLast(instruction.size) + ValueKind.TEXT
            }
            CompilerInstruction.IsEven -> pop(ValueKind.NUMBER).first + ValueKind.BOOLEAN
            is CompilerInstruction.RandomRange -> {
                require(instruction.minimum <= instruction.maximum) {
                    "IR random range minimum exceeds maximum at instruction $index"
                }
                if (instruction.excludeCollection) {
                    pop(ValueKind.LIST).first + ValueKind.NUMBER
                } else {
                    before + ValueKind.NUMBER
                }
            }
            is CompilerInstruction.RandomActiveRange -> {
                val afterExclusion = if (instruction.excludeCollection) pop(ValueKind.LIST).first else before
                require(afterExclusion.isNotEmpty()) { "IR active range operand missing at instruction $index" }
                val rangeKind = afterExclusion.last()
                require(rangeKind == ValueKind.RANGE || rangeKind == ValueKind.UNKNOWN) {
                    "IR active range requires RANGE but found $rangeKind at instruction $index"
                }
                afterExclusion.dropLast(1) + ValueKind.NUMBER
            }
            is CompilerInstruction.Collection -> {
                val arity = when (instruction.operator) {
                    CollectionOperator.CONCAT,
                    CollectionOperator.MEMBER_VALUE,
                    CollectionOperator.VALUE_UNDER_KEY,
                    CollectionOperator.FIELD,
                    CollectionOperator.FIELDS,
                    CollectionOperator.INDEX,
                    CollectionOperator.INDEX_OF,
                    CollectionOperator.CONTAINS,
                    CollectionOperator.APPEND,
                    CollectionOperator.CORRESPONDING,
                    CollectionOperator.REMOVE_AT,
                    CollectionOperator.WITHOUT,
                    -> 2
                    CollectionOperator.SLICE,
                    CollectionOperator.PART,
                    CollectionOperator.PLACED,
                    CollectionOperator.REPLACE,
                    CollectionOperator.EXCHANGE,
                    CollectionOperator.INSERT_AT,
                    -> 3
                    CollectionOperator.LENGTH,
                    CollectionOperator.SNAPSHOT,
                    CollectionOperator.EMPTIED,
                    CollectionOperator.ONLY_MEMBER,
                    CollectionOperator.ONLY_PAIR,
                    CollectionOperator.SUM,
                    CollectionOperator.SUM_NUMBER_MEMBERS,
                    CollectionOperator.PRODUCT,
                    CollectionOperator.REVERSE,
                    CollectionOperator.VARNAS,
                    CollectionOperator.SAMHITA,
                    CollectionOperator.POP,
                    CollectionOperator.POP_PAIR,
                    CollectionOperator.FLATTEN,
                    CollectionOperator.LEAST,
                    CollectionOperator.GREATEST,
                    -> 1
                }
                require(before.size >= arity) {
                        "IR value stack underflow at instruction $index: $instruction"
                }
                val operands = before.takeLast(arity)
                fun requireKind(position: Int, expected: ValueKind) {
                    val actual = operands[position]
                    require(actual == expected || actual == ValueKind.UNKNOWN ||
                        expected == ValueKind.LIST && actual == ValueKind.RANGE) {
                        "IR collection operation requires $expected but found $actual at instruction $index: $instruction"
                    }
                }
                // A kośa or record answers lookup, replacement, counting, membership and iteration by key (§7.10.2).
                val keyed = instruction.operator in setOf(CollectionOperator.INDEX, CollectionOperator.REPLACE,
                    CollectionOperator.LENGTH, CollectionOperator.CONTAINS, CollectionOperator.SNAPSHOT, CollectionOperator.PART)
                val isRecord = keyed && operands[0] == ValueKind.RECORD
                when {
                    instruction.operator == CollectionOperator.VARNAS -> requireKind(0, ValueKind.TEXT)
                    instruction.operator == CollectionOperator.MEMBER_VALUE || instruction.operator == CollectionOperator.VALUE_UNDER_KEY ||
                        instruction.operator in setOf(CollectionOperator.FIELD, CollectionOperator.FIELDS, CollectionOperator.PLACED, CollectionOperator.WITHOUT) -> Unit
                    !isRecord -> requireKind(0, ValueKind.LIST)
                }
                // A key is a word; a list position is a number.
                val positionKinds = setOf(ValueKind.NUMBER, ValueKind.ORDINAL, ValueKind.UNKNOWN) +
                    (if (operands[0] != ValueKind.LIST) setOf(ValueKind.TEXT) else emptySet())
                when (instruction.operator) {
                    CollectionOperator.CONCAT -> requireKind(1, ValueKind.LIST)
                    CollectionOperator.INDEX -> require(operands[1] in positionKinds) {
                        "IR collection index requires a cardinal or ordinal position at instruction $index"
                    }
                    CollectionOperator.REPLACE ->
                        require(operands[1] in positionKinds) {
                            "IR collection transformation requires a cardinal or ordinal position at instruction $index"
                        }
                    CollectionOperator.EXCHANGE,
                    CollectionOperator.INSERT_AT, CollectionOperator.REMOVE_AT ->
                        require(operands[1] in setOf(ValueKind.NUMBER, ValueKind.ORDINAL, ValueKind.UNKNOWN)) {
                            "IR collection transformation requires a cardinal or ordinal position at instruction $index"
                        }
                    CollectionOperator.SLICE, CollectionOperator.PART -> {
                        requireKind(1, ValueKind.NUMBER)
                        requireKind(2, ValueKind.NUMBER)
                    }
                    else -> Unit
                }
                val remaining = before.dropLast(arity)
                remaining + when (instruction.operator) {
                    CollectionOperator.LENGTH, CollectionOperator.SUM, CollectionOperator.SUM_NUMBER_MEMBERS, CollectionOperator.PRODUCT,
                    CollectionOperator.INDEX_OF -> ValueKind.NUMBER
                    CollectionOperator.CONTAINS -> ValueKind.BOOLEAN
                    // Member type is determined by the collection's runtime
                    // payload, not an opaque scalar type or an integer guess.
                    // A superlative chooses one member, so it is typed like an indexed read.
                    CollectionOperator.MEMBER_VALUE, CollectionOperator.VALUE_UNDER_KEY, CollectionOperator.FIELD, CollectionOperator.FIELDS,
                    CollectionOperator.PLACED, CollectionOperator.WITHOUT, CollectionOperator.INDEX, CollectionOperator.POP, CollectionOperator.ONLY_MEMBER,
                    CollectionOperator.LEAST, CollectionOperator.GREATEST, CollectionOperator.PART -> ValueKind.UNKNOWN
                    CollectionOperator.POP_PAIR -> ValueKind.RECORD
                    CollectionOperator.SAMHITA -> ValueKind.TEXT
                    // Placing under a key returns a new kośa.
                    CollectionOperator.REPLACE -> if (isRecord) ValueKind.RECORD else ValueKind.LIST
                    else -> ValueKind.LIST
                }
            }
            CompilerInstruction.SnapshotHistoryValue -> { pop(); before }
            is CompilerInstruction.Store, is CompilerInstruction.StoreLocal,
            is CompilerInstruction.RecordActionResult -> pop().first
            is CompilerInstruction.RecallAction -> {
                val count = instruction.participantRoles.size
                require(before.size >= count) { "IR value stack underflow at instruction $index: $instruction" }
                before.dropLast(count) + ValueKind.UNKNOWN
            }
            is CompilerInstruction.RecordActionFrame -> {
                val count = instruction.participantRoles.size + 1
                require(before.size >= count) { "IR value stack underflow at instruction $index: $instruction" }
                before.dropLast(count)
            }
            is CompilerInstruction.EnterFrame -> {
                require(before.size >= instruction.parameterNames.size) {
                    "IR value stack underflow at instruction $index: $instruction"
                }
                require(instruction.parameterKinds.isEmpty() ||
                    instruction.parameterKinds.size == instruction.parameterNames.size) {
                    "IR frame parameter kind count does not match its names at instruction $index"
                }
                if (instruction.typedParticipants) {
                    require(!instruction.scopedBinding && instruction.parameterKinds.size == instruction.parameterNames.size) {
                        "Typed participant frames require complete procedure parameter kinds."
                    }
                    require(instruction.parameterKinds.all { it in setOf(ValueKind.NUMBER, ValueKind.TEXT, ValueKind.LIST) }) {
                        "Typed participant frames require numeric, word, or list slots."
                    }
                    val expected = instruction.parameterKinds.groupingBy { it }.eachCount()
                    val actual = before.takeLast(instruction.parameterKinds.size)
                        .filter { it != ValueKind.UNKNOWN }.groupingBy { it }.eachCount()
                    require(actual.all { (kind, count) -> count <= (expected[kind] ?: 0) }) {
                        "IR typed participant kinds do not match at instruction $index"
                    }
                } else if (instruction.parameterKinds.isNotEmpty()) {
                    before.takeLast(instruction.parameterKinds.size)
                        .zip(instruction.parameterKinds)
                        .forEach { (actual, expected) ->
                            require(actual == expected || actual == ValueKind.UNKNOWN || expected == ValueKind.UNKNOWN) {
                                "IR frame expected $expected but found $actual at instruction $index"
                            }
                        }
                }
                before.dropLast(instruction.parameterNames.size)
            }
            is CompilerInstruction.Compare -> {
                val afterRight = pop().first
                require(afterRight.isNotEmpty()) {
                    "IR value stack underflow at instruction $index: $instruction"
                }
                afterRight.dropLast(1) + ValueKind.BOOLEAN
            }
            is CompilerInstruction.Arithmetic -> {
                val afterRight = pop(ValueKind.NUMBER).first
                require(afterRight.isNotEmpty()) {
                    "IR value stack underflow at instruction $index: $instruction"
                }
                val left = afterRight.last()
                require(left == ValueKind.NUMBER || left == ValueKind.UNKNOWN) {
                    "IR arithmetic requires numeric operands at instruction $index"
                }
                afterRight.dropLast(1) + ValueKind.NUMBER
            }
            is CompilerInstruction.NumericUnary -> pop(ValueKind.NUMBER).first + ValueKind.NUMBER
            CompilerInstruction.Cardinalize -> pop(ValueKind.NUMBER).first + ValueKind.NUMBER
            CompilerInstruction.Booleanize -> pop().first + ValueKind.BOOLEAN
            CompilerInstruction.Not -> pop(ValueKind.BOOLEAN).first + ValueKind.BOOLEAN
            is CompilerInstruction.Branch -> pop(ValueKind.BOOLEAN).first
            CompilerInstruction.RequestProcedureReturn -> pop().first
            CompilerInstruction.ConsumeBreak,
            CompilerInstruction.IsBreakRequested,
            CompilerInstruction.IsCalledInLoop,
            CompilerInstruction.IsUnchanged,
            is CompilerInstruction.IsWatchedChanged,
            CompilerInstruction.IsProcedureReturnRequested,
            CompilerInstruction.IsProcedureExitRequested,
            is CompilerInstruction.TestLoopCondition,
            -> before + ValueKind.BOOLEAN
            is CompilerInstruction.Call -> before + ValueKind.UNKNOWN
            else -> before
        }
    }


    private data class ValueState(
        val stack: List<ValueKind> = emptyList(),
        val values: Map<String, ValueKind> = emptyMap(),
        val locals: Map<String, ValueKind> = emptyMap(),
    ) {
        fun merge(other: ValueState, index: Int): ValueState {
            require(stack.size == other.stack.size) {
                "IR value stack mismatch at instruction $index: $stack versus ${other.stack}"
            }
            return ValueState(
                stack = stack.zip(other.stack, ::mergeKind),
                values = mergeBindings(values, other.values),
                locals = mergeBindings(locals, other.locals),
            )
        }

        private fun mergeBindings(
            left: Map<String, ValueKind>,
            right: Map<String, ValueKind>,
        ): Map<String, ValueKind> = (left.keys + right.keys).associateWith { name ->
            mergeKind(left[name] ?: ValueKind.UNKNOWN, right[name] ?: ValueKind.UNKNOWN)
        }

        private fun mergeKind(left: ValueKind, right: ValueKind): ValueKind =
            if (left == right) left else ValueKind.UNKNOWN
    }
}
