package dev.panini.compiler

import dev.panini.execution.ExecutionExpression
import org.objectweb.asm.Label
import org.objectweb.asm.MethodVisitor
import org.objectweb.asm.Opcodes.*

/** JVM backend for validated compiler IR. It has no dependency on parser or AST nodes. */
internal class CompilerIrJvmEmitter(
    private val className: String,
    private val mv: MethodVisitor,
    private val storedNames: Set<String> = emptySet(),
    private val allocateLocal: (width: Int) -> Int,
) {
    fun emit(instructions: List<CompilerInstruction>) {
        CompilerIrVerifier.verify(instructions)
        val labels = instructions.filterIsInstance<CompilerInstruction.Label>()
            .associate { it.name to Label() }
        val locals = instructions.mapNotNull {
            when (it) {
                is CompilerInstruction.LoadLocal -> it.name
                is CompilerInstruction.StoreLocal -> it.name
                else -> null
            }
        }.distinct().associateWith { allocateLocal(1) }
        val loopConditions = instructions.mapNotNull {
            when (it) {
                is CompilerInstruction.InitializeLoopCondition -> it.name
                is CompilerInstruction.TestLoopCondition -> it.name
                is CompilerInstruction.CaptureReportedCondition -> it.name
                else -> null
            }
        }.distinct().associateWith { allocateLocal(1) }
        // The JVM tries handlers in the order they are registered; an inner region comes later in the
        // instructions, so registering in reverse lets the innermost handler catch first.
        instructions.filterIsInstance<CompilerInstruction.TryFault>().asReversed().forEach { instruction ->
            // A recursion that used up the stack is a failure too, as in the interpreter.
            for (type in listOf("dev/panini/compiler/CompiledPaniniExecutionException", "java/lang/StackOverflowError"))
                mv.visitTryCatchBlock(requireNotNull(labels[instruction.start]), requireNotNull(labels[instruction.end]),
                    requireNotNull(labels[instruction.handler]), type)
        }

        instructions.forEach { instruction ->
            when (instruction) {
                is CompilerInstruction.Constant -> StructuredValueBytecodeEmitter.emit(mv, instruction.value)
                is CompilerInstruction.Load -> emitLoad(instruction.name, instruction.orWord)
                is CompilerInstruction.Store -> emitStore(instruction.name)
                is CompilerInstruction.RecordActionResult -> {
                    emitStore(instruction.dhatuUpadesha, "recordActionResult")
                    emitActionIdentityIndex(instruction.dhatuUpadesha, instruction.actionIdentity)
                }
                is CompilerInstruction.RecallAction -> emitRecallAction(instruction)
                is CompilerInstruction.RecordActionFrame -> {
                    emitRecordActionFrame(instruction)
                    emitActionIdentityIndex(instruction.dhatuUpadesha, instruction.actionIdentity)
                }
                is CompilerInstruction.CallParticipantGroup -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitLdcInsn(instruction.dhatuUpadesha)
                    mv.visitLdcInsn(instruction.features.upasargas.sorted().joinToString(","))
                    mv.visitLdcInsn(instruction.features.sanadi.sorted().joinToString(","))
                    mv.visitLdcInsn(instruction.features.avyayas.sorted().joinToString(","))
                    mv.visitLdcInsn(instruction.features.lakara?.name.orEmpty())
                    mv.visitLdcInsn(instruction.selectedOperation.orEmpty())
                    val bindings = allocateLocal(1)
                    mv.visitTypeInsn(NEW, "java/util/HashMap")
                    mv.visitInsn(DUP)
                    mv.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false)
                    mv.visitVarInsn(ASTORE, bindings)
                    instruction.otherBindings.forEach { (role, expression) ->
                        mv.visitVarInsn(ALOAD, bindings)
                        mv.visitFieldInsn(GETSTATIC, "dev/panini/core/Karaka", role.name, "Ldev/panini/core/Karaka;")
                        emitExpression(expression)
                        mv.visitMethodInsn(INVOKEVIRTUAL, "java/util/HashMap", "put",
                            "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", false)
                        mv.visitInsn(POP)
                    }
                    mv.visitVarInsn(ALOAD, bindings)
                    val history = allocateLocal(1)
                    mv.visitTypeInsn(NEW, "java/util/ArrayList")
                    mv.visitInsn(DUP)
                    mv.visitMethodInsn(INVOKESPECIAL, "java/util/ArrayList", "<init>", "()V", false)
                    mv.visitVarInsn(ASTORE, history)
                    instruction.historyParticipants.forEach { occurrence ->
                        require(occurrence.projection != null && occurrence.ambiguousIndex == null)
                        mv.visitVarInsn(ALOAD, history)
                        emitExpression(occurrence.expression)
                        mv.visitLdcInsn(requireNotNull(occurrence.projection).name)
                        mv.visitLdcInsn(occurrence.coexistingKarakas.map { it.name }.sorted().joinToString(","))
                        mv.visitInsn(if (occurrence.implicit) ICONST_1 else ICONST_0)
                        mv.visitMethodInsn(INVOKESTATIC, "dev/panini/compiler/PaniniRuntime", "createHistoryParticipant",
                            "(Ldev/panini/execution/ExecutionExpression;Ljava/lang/String;Ljava/lang/String;Z)Ldev/panini/execution/HistoryParticipant;", false)
                        mv.visitMethodInsn(INVOKEVIRTUAL, "java/util/ArrayList", "add", "(Ljava/lang/Object;)Z", false)
                        mv.visitInsn(POP)
                    }
                    mv.visitVarInsn(ALOAD, history)
                    mv.visitMethodInsn(INVOKEVIRTUAL, "dev/panini/compiler/CompiledProgramRuntime", "executeParticipantGroup",
                        "(Ldev/panini/execution/SanskritValue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;)Ldev/panini/execution/SanskritValue;", false)
                    emitActionIdentityIndex(instruction.dhatuUpadesha, instruction.actionIdentity)
                }
                is CompilerInstruction.LoadActionResult -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.actionIdentity?.compiledHistoryKey() ?: instruction.dhatuUpadesha)
                    mv.visitLdcInsn(instruction.occurrenceFromLatest)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "loadActionResult",
                        "(Ljava/lang/String;I)Ldev/panini/execution/SanskritValue;", false)
                }
                is CompilerInstruction.LoadOrdinalActionResult -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.actionIdentity?.compiledHistoryKey() ?: instruction.dhatuUpadesha)
                    mv.visitLdcInsn(instruction.ordinalFromOldest)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "loadOrdinalActionResult",
                        "(Ljava/lang/String;J)Ldev/panini/execution/SanskritValue;", false)
                }
                is CompilerInstruction.LoadActionParticipants -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.actionIdentity?.compiledHistoryKey() ?: instruction.dhatuUpadesha)
                    mv.visitLdcInsn(instruction.occurrenceFromLatest)
                    mv.visitFieldInsn(GETSTATIC, "dev/panini/core/Karaka", instruction.karaka.name, "Ldev/panini/core/Karaka;")
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME,
                        if (instruction.asGroup) "loadActionParticipantGroup" else "loadActionParticipantValue",
                        "(Ljava/lang/String;ILdev/panini/core/Karaka;)Ldev/panini/execution/SanskritValue;", false)
                }
                is CompilerInstruction.LoadOrdinalActionParticipants -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.actionIdentity?.compiledHistoryKey() ?: instruction.dhatuUpadesha)
                    mv.visitLdcInsn(instruction.ordinalFromOldest)
                    mv.visitFieldInsn(GETSTATIC, "dev/panini/core/Karaka", instruction.karaka.name, "Ldev/panini/core/Karaka;")
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME,
                        if (instruction.asGroup) "loadOrdinalActionParticipantGroup" else "loadOrdinalActionParticipantValue",
                        "(Ljava/lang/String;JLdev/panini/core/Karaka;)Ldev/panini/execution/SanskritValue;", false)
                }
                is CompilerInstruction.LoadLocal -> mv.visitVarInsn(
                    ALOAD,
                    requireNotNull(locals[instruction.name]),
                )
                is CompilerInstruction.StoreLocal -> mv.visitVarInsn(
                    ASTORE,
                    requireNotNull(locals[instruction.name]),
                )
                CompilerInstruction.LoadLastResult -> emitLoad("LastResult")
                CompilerInstruction.SnapshotHistoryValue -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "historySnapshot",
                        "(Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;", false)
                }
                CompilerInstruction.Duplicate -> mv.visitInsn(DUP)
                CompilerInstruction.Pop -> mv.visitInsn(POP)
                CompilerInstruction.CheckNumericProhibition -> mv.visitMethodInsn(INVOKESTATIC,
                    "dev/panini/compiler/CompilerValueOperations", "checkNumericProhibition",
                    "(Ldev/panini/execution/SanskritValue;Ldev/panini/execution/SanskritValue;)V", false)
                is CompilerInstruction.CheckParameterSchema -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.name)
                    mv.visitLdcInsn(instruction.schema)
                    emitStringArray(instruction.fields)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "requireParameterSchema",
                        "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", false)
                }
                is CompilerInstruction.CheckProcedureResultSchema -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.schema)
                    emitStringArray(instruction.fields)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "requireProcedureResultSchema",
                        "(Ljava/lang/String;[Ljava/lang/String;)V", false)
                }
                is CompilerInstruction.BuildList -> emitBuildList(instruction.size, instruction.memberType)
                is CompilerInstruction.PackOperands -> emitBuildList(instruction.expandGroups.size,
                    groups = instruction.expandGroups, groupResult = instruction.asGroup)
                is CompilerInstruction.FoldNumericOperands -> emitBuildList(instruction.expandGroups.size,
                    groups = instruction.expandGroups, fold = instruction.operator, minimumOperands = instruction.minimumOperands)
                is CompilerInstruction.BuildRecord -> emitBuildRecord(instruction.schema, instruction.fields)
                is CompilerInstruction.LoadField -> emitLoadField(instruction.name)
                is CompilerInstruction.LoadFieldOrLopa -> emitLoadFieldOrLopa(instruction.name)
                is CompilerInstruction.Asked -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitLdcInsn(instruction.what)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "asked",
                        "(Ldev/panini/execution/SanskritValue;Ljava/lang/String;)Ldev/panini/execution/SanskritValue;", false)
                }
                is CompilerInstruction.NoteChanges -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.names.joinToString(" "))
                    mv.visitLdcInsn(instruction.note.sentence)
                    mv.visitInsn(if (instruction.note.begins) ICONST_1 else ICONST_0)
                    mv.visitInsn(if (instruction.note.inside) ICONST_1 else ICONST_0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "noteChanges", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", false)
                }
                CompilerInstruction.ResolveRecordReference -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "resolveRecordReference",
                        "(Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;", false)
                }
                is CompilerInstruction.ResolveArgument -> emitResolveArgument(instruction)
                is CompilerInstruction.RenderText -> emitRenderText(instruction.size)
                CompilerInstruction.IsEven -> mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/CompilerValueOperations",
                    "isEven",
                    "(Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;",
                    false,
                )
                is CompilerInstruction.RandomRange -> {
                    mv.visitLdcInsn(instruction.minimum)
                    mv.visitLdcInsn(instruction.maximum)
                    mv.visitMethodInsn(
                        INVOKESTATIC,
                        "dev/panini/compiler/PaniniRuntime",
                        if (instruction.excludeCollection) "randomRangeExcluding" else "randomRange",
                        if (instruction.excludeCollection) {
                            "(Ldev/panini/execution/SanskritValue;JJ)Ldev/panini/execution/SanskritValue;"
                        } else {
                            "(JJ)Ldev/panini/execution/SanskritValue;"
                        },
                        false,
                    )
                }
                is CompilerInstruction.RandomActiveRange -> {
                    if (!instruction.excludeCollection) mv.visitInsn(ACONST_NULL)
                    mv.visitMethodInsn(INVOKESTATIC, "dev/panini/compiler/CompilerValueOperations",
                        "randomActiveRange",
                        "(Ldev/panini/execution/SanskritValue;Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;", false)
                }
                is CompilerInstruction.Collection -> emitCollection(instruction.operator)
                is CompilerInstruction.RegisterProcedureCallback -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.name)
                    mv.visitLdcInsn(org.objectweb.asm.Type.getObjectType(
                        (instruction.className ?: className).replace('.', '/')))
                    mv.visitLdcInsn(instruction.methodName)
                    emitStringArray(instruction.parameterNames)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "registerProcedureCallback",
                        "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/String;)V", false)
                }
                is CompilerInstruction.Compare -> emitComparison(instruction.operator)
                is CompilerInstruction.Arithmetic -> emitArithmetic(instruction.operator)
                is CompilerInstruction.NumericUnary -> emitNumericUnary(instruction.operator)
                CompilerInstruction.Cardinalize -> mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/CompilerValueOperations",
                    "cardinalize",
                    "(Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;",
                    false,
                )
                CompilerInstruction.Not -> { mv.visitInsn(ICONST_1); mv.visitInsn(IXOR) }
                CompilerInstruction.Booleanize -> mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/CompilerValueOperations",
                    "booleanize",
                    "(Ldev/panini/execution/SanskritValue;)Z",
                    false,
                )
                is CompilerInstruction.Call -> emitCall(instruction)
                is CompilerInstruction.EnterFrame -> {
                    emitEnterFrame(instruction)
                    if (instruction.calledInLoop) emitRuntimeVoid("markCallInLoop")
                }
                is CompilerInstruction.InvokeProcedure -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(
                        INVOKESTATIC,
                        className,
                        instruction.methodName,
                        "(Ldev/panini/compiler/CompiledProgramRuntime;)V",
                        false,
                    )
                    emitProcedureResultCheck(instruction.resultKind)
                }
                is CompilerInstruction.InvokeDependencyProcedure -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(
                        INVOKESTATIC,
                        instruction.className.replace('.', '/'),
                        instruction.methodName,
                        "(Ldev/panini/compiler/CompiledProgramRuntime;)V",
                        false,
                    )
                    emitProcedureResultCheck(instruction.resultKind)
                }
                CompilerInstruction.ExitFrame -> emitRuntimeVoid("exitFrame")
                is CompilerInstruction.Branch -> mv.visitJumpInsn(
                    if (instruction.whenTrue) IFNE else IFEQ,
                    requireNotNull(labels[instruction.target]),
                )
                is CompilerInstruction.Jump -> mv.visitJumpInsn(
                    GOTO,
                    requireNotNull(labels[instruction.target]),
                )
                is CompilerInstruction.Label -> mv.visitLabel(requireNotNull(labels[instruction.name]))
                is CompilerInstruction.TryFault -> Unit
                CompilerInstruction.CatchFault -> {
                    // The handler starts with the exception alone on the stack.
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "bindFault", "(Ljava/lang/Throwable;)V", false)
                }
                is CompilerInstruction.RequireFaultCause -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitLdcInsn(instruction.cause)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "requireFaultCause", "(Ljava/lang/String;)V", false)
                }
                CompilerInstruction.BeginUntilUnchanged -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "beginUntilUnchanged", "()V", false)
                }
                CompilerInstruction.EndUntilUnchanged -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "endUntilUnchanged", "()V", false)
                }
                CompilerInstruction.IsUnchanged -> emitRuntimeBoolean("isUnchanged")
                is CompilerInstruction.NoteWatched -> emitWatched("noteWatched", instruction.id, instruction.names, "V")
                is CompilerInstruction.IsWatchedChanged -> emitWatched("isWatchedChanged", instruction.id, instruction.names, "Z")
                CompilerInstruction.BeginWatched -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "beginWatched", "()V", false)
                }
                is CompilerInstruction.EndWatched -> emitWatched("endWatched", instruction.id, instruction.names, "V")
                CompilerInstruction.BeginTrial -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "beginTrial", "()V", false)
                }
                CompilerInstruction.AbortTrial -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "abortTrial", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", false)
                    mv.visitInsn(ATHROW)
                }
                CompilerInstruction.EndTrial -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "endTrial", "()V", false)
                }
                CompilerInstruction.ClearFault -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "clearFault", "()V", false)
                }
                is CompilerInstruction.FailAction -> if (instruction.cause != null) {
                    mv.visitLdcInsn(instruction.cause)
                    mv.visitMethodInsn(INVOKESTATIC, "dev/panini/compiler/PaniniRuntime", "failStated", "(Ljava/lang/String;)V", false)
                } else if (instruction.code != null) {
                    mv.visitLdcInsn(instruction.code)
                    mv.visitLdcInsn(instruction.message)
                    mv.visitMethodInsn(INVOKESTATIC, "dev/panini/compiler/PaniniRuntime", "failContract", "(Ljava/lang/String;Ljava/lang/String;)V", false)
                } else {
                    mv.visitLdcInsn(instruction.message)
                    mv.visitMethodInsn(INVOKESTATIC, "dev/panini/compiler/PaniniRuntime", if (instruction.should) "failShould" else "failAction", "(Ljava/lang/String;)V", false)
                }
                CompilerInstruction.ConsumeBreak -> emitRuntimeBoolean("consumeBreak")
                CompilerInstruction.IsBreakRequested -> emitRuntimeBoolean("isBreakRequested")
                CompilerInstruction.IsCalledInLoop -> emitRuntimeBoolean("isCalledInLoop")
                CompilerInstruction.IsProcedureReturnRequested -> emitRuntimeBoolean("isProcedureReturnRequested")
                CompilerInstruction.IsProcedureExitRequested -> emitRuntimeBoolean("isProcedureExitRequested")
                CompilerInstruction.RequestProcedureReturn -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "requestProcedureReturn",
                        "(Ldev/panini/execution/SanskritValue;)V", false)
                }
                CompilerInstruction.EnterConditionIteration -> emitRuntimeVoid("enterConditionIteration")
                CompilerInstruction.CheckCollectionIteration -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitInsn(SWAP)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "checkCollectionIteration",
                        "(Ldev/panini/execution/SanskritValue;)V", false)
                }
                is CompilerInstruction.InitializeLoopCondition -> {
                    mv.visitInsn(ICONST_0)
                    mv.visitVarInsn(ISTORE, requireNotNull(loopConditions[instruction.name]))
                }
                is CompilerInstruction.TestLoopCondition -> emitLoopConditionTest(
                    requireNotNull(loopConditions[instruction.name]),
                    instruction.negated,
                )
                CompilerInstruction.ClearReportedCondition -> emitRuntimeVoid("clearReportedCondition")
                is CompilerInstruction.CaptureReportedCondition -> {
                    emitRuntimeBoolean("requireReportedCondition")
                    mv.visitVarInsn(ISTORE, requireNotNull(loopConditions[instruction.name]))
                }
                CompilerInstruction.RequestBreak -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(
                        INVOKEVIRTUAL,
                        RUNTIME,
                        "requestBreak",
                        "()Ldev/panini/execution/SanskritValue;",
                        false,
                    )
                    mv.visitInsn(POP)
                }
                CompilerInstruction.Return -> mv.visitInsn(RETURN)
                CompilerInstruction.HaltScript -> {
                    mv.visitVarInsn(ALOAD, 0)
                    mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "snapshot", "()Ljava/util/Map;", false)
                    mv.visitInsn(ARETURN)
                }
                CompilerInstruction.ReturnIfBreak -> emitReturnIfBreak()
            }
        }
    }

    private fun emitLoad(name: String, orWord: Boolean = false) {
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(name)
        mv.visitMethodInsn(
            INVOKEVIRTUAL,
            RUNTIME,
            if (orWord) "loadValueOrWord" else "loadValue",
            "(Ljava/lang/String;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitBuildList(size: Int, memberType: dev.panini.execution.ListMemberType? = null,
        groups: List<Boolean>? = null, fold: ArithmeticOperator? = null, minimumOperands: Int = 1,
        groupResult: Boolean = false) {
        val values = List(size) { allocateLocal(1) }
        values.asReversed().forEach { local -> mv.visitVarInsn(ASTORE, local) }
        mv.visitLdcInsn(size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/execution/SanskritValue")
        values.forEachIndexed { index, local ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitVarInsn(ALOAD, local)
            mv.visitInsn(AASTORE)
        }
        memberType?.let { mv.visitLdcInsn(it.name) }
        groups?.let { mv.visitLdcInsn(it.joinToString("") { if (it) "1" else "0" }) }
        fold?.let { mv.visitLdcInsn(it.name); mv.visitLdcInsn(minimumOperands) }
        mv.visitMethodInsn(
            INVOKESTATIC,
            if (groups == null) "dev/panini/compiler/PaniniRuntime" else "dev/panini/compiler/CompilerValueOperations",
            if (fold != null) "foldNumericOperands" else if (groupResult) "packParticipantGroup" else if (groups != null) "packOperands" else if (memberType == null) "suchi" else "typedSuchi",
            if (fold != null) "([Ldev/panini/execution/SanskritValue;Ljava/lang/String;Ljava/lang/String;I)Ldev/panini/execution/SanskritValue;"
            else if (groupResult) "([Ldev/panini/execution/SanskritValue;Ljava/lang/String;)Ldev/panini/execution/SanskritValue\$Gana;"
            else if (memberType == null && groups == null) "([Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;"
            else "([Ldev/panini/execution/SanskritValue;Ljava/lang/String;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitBuildRecord(schema: String, fields: List<String>) {
        val values = List(fields.size) { allocateLocal(1) }
        values.asReversed().forEach { local -> mv.visitVarInsn(ASTORE, local) }
        mv.visitLdcInsn(schema)
        emitStringArray(fields)
        mv.visitLdcInsn(fields.size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/execution/SanskritValue")
        values.forEachIndexed { index, local ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitVarInsn(ALOAD, local)
            mv.visitInsn(AASTORE)
        }
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/PaniniRuntime",
            "rupa",
            "(Ljava/lang/String;[Ljava/lang/String;[Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitLoadField(name: String) {
        mv.visitLdcInsn(name)
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/CompilerValueOperations",
            "recordField",
            "(Ldev/panini/execution/SanskritValue;Ljava/lang/String;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitLoadFieldOrLopa(name: String) {
        mv.visitLdcInsn(name)
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/CompilerValueOperations",
            "recordFieldOrLopa",
            "(Ldev/panini/execution/SanskritValue;Ljava/lang/String;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitRenderText(size: Int) {
        val values = List(size) { allocateLocal(1) }
        values.asReversed().forEach { local -> mv.visitVarInsn(ASTORE, local) }
        mv.visitLdcInsn(size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/execution/SanskritValue")
        values.forEachIndexed { index, local ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitVarInsn(ALOAD, local)
            mv.visitInsn(AASTORE)
        }
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/CompilerValueOperations",
            "renderText",
            "([Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitCollection(operator: CollectionOperator) {
        val method = when (operator) {
            CollectionOperator.SNAPSHOT -> "listSnapshot"
            CollectionOperator.EMPTIED -> "listEmptied"
            CollectionOperator.ONLY_MEMBER -> "listOnlyMember"
            CollectionOperator.ONLY_PAIR -> "listOnlyPair"
            CollectionOperator.SUM -> "listSum"
            CollectionOperator.SUM_NUMBER_MEMBERS -> "listNumberMemberSum"
            CollectionOperator.PRODUCT -> "listProduct"
            CollectionOperator.LENGTH -> "listLength"
            CollectionOperator.REVERSE -> "listReverse"
            CollectionOperator.VARNAS -> "wordVarnas"
            CollectionOperator.SAMHITA -> "varnaSamhita"
            CollectionOperator.CONCAT -> "listConcat"
            CollectionOperator.INDEX -> "listIndex"
            CollectionOperator.MEMBER_VALUE -> "memberValue"
            CollectionOperator.VALUE_UNDER_KEY -> "valueUnderKey"
            CollectionOperator.FIELD -> "field"
            CollectionOperator.FIELDS -> "fields"
            CollectionOperator.PLACED -> "placed"
            CollectionOperator.WITHOUT -> "without"
            CollectionOperator.INDEX_OF -> "listIndexOf"
            CollectionOperator.CONTAINS -> "listContains"
            CollectionOperator.APPEND -> "listAppend"
            CollectionOperator.REPLACE -> "listReplace"
            CollectionOperator.EXCHANGE -> "listExchange"
            CollectionOperator.INSERT_AT -> "listInsertAt"
            CollectionOperator.REMOVE_AT -> "listRemoveAt"
            CollectionOperator.POP -> "listPop"
            CollectionOperator.POP_PAIR -> "listPopPair"
            CollectionOperator.SLICE -> "listSlice"
            CollectionOperator.PART -> "correspondingPart"
            CollectionOperator.CORRESPONDING -> "corresponding"
            CollectionOperator.FLATTEN -> "listFlatten"
            CollectionOperator.LEAST -> "listLeast"
            CollectionOperator.GREATEST -> "listGreatest"
        }
        val value = "Ldev/panini/execution/SanskritValue;"
        val descriptor = when (operator) {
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
            -> "($value$value)$value"
            CollectionOperator.SLICE,
            CollectionOperator.PART,
            CollectionOperator.PLACED,
            CollectionOperator.REPLACE,
            CollectionOperator.EXCHANGE,
            CollectionOperator.INSERT_AT,
            -> "($value$value$value)$value"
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
            -> "($value)$value"
        }
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/CompilerValueOperations",
            method,
            descriptor,
            false,
        )
    }

    private fun emitStore(name: String, method: String = "storeValue") {
        val value = allocateLocal(1)
        mv.visitVarInsn(ASTORE, value)
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(name)
        mv.visitVarInsn(ALOAD, value)
        mv.visitMethodInsn(
            INVOKEVIRTUAL,
            RUNTIME,
            method,
            "(Ljava/lang/String;Ldev/panini/execution/SanskritValue;)V",
            false,
        )
    }

    private fun emitComparison(operator: ComparisonOperator) {
        val method = when (operator) {
            ComparisonOperator.EQUAL -> "equal"
            ComparisonOperator.NOT_EQUAL -> "notEqual"
            ComparisonOperator.LESS_THAN -> "lessThan"
            ComparisonOperator.LESS_THAN_OR_EQUAL -> "lessThanOrEqual"
            ComparisonOperator.GREATER_THAN -> "greaterThan"
            ComparisonOperator.GREATER_THAN_OR_EQUAL -> "greaterThanOrEqual"
        }
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/CompilerValueOperations",
            method,
            "(Ldev/panini/execution/SanskritValue;Ldev/panini/execution/SanskritValue;)Z",
            false,
        )
    }

    private fun emitArithmetic(operator: ArithmeticOperator) {
        val method = when (operator) {
            ArithmeticOperator.ADD -> "add"
            ArithmeticOperator.SUBTRACT -> "subtract"
            ArithmeticOperator.MULTIPLY -> "multiply"
            ArithmeticOperator.DIVIDE -> "divide"
            ArithmeticOperator.REMAINDER -> "remainder"
            ArithmeticOperator.MINIMUM -> "minimum"
            ArithmeticOperator.POWER -> "power"
            ArithmeticOperator.HYPOTENUSE -> "hypotenuse"
            ArithmeticOperator.FRACTION -> "divideExactly"
        }
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/CompilerValueOperations",
            method,
            "(Ldev/panini/execution/SanskritValue;Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitNumericUnary(operator: NumericUnaryOperator) {
        val method = when (operator) {
            NumericUnaryOperator.SCALE_DOUBLE -> "scaleDouble"
            NumericUnaryOperator.EXACT_SQUARE_ROOT -> "exactSquareRoot"
        }
        mv.visitMethodInsn(
            INVOKESTATIC,
            "dev/panini/compiler/CompilerValueOperations",
            method,
            "(Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitLoopConditionTest(local: Int, negated: Boolean) {
        val matches = Label()
        val complete = Label()
        mv.visitVarInsn(ILOAD, local)
        mv.visitJumpInsn(if (negated) IFEQ else IFNE, matches)
        mv.visitInsn(ICONST_0)
        mv.visitJumpInsn(GOTO, complete)
        mv.visitLabel(matches)
        mv.visitInsn(ICONST_1)
        mv.visitLabel(complete)
    }

    private fun emitReturnIfBreak() {
        val continueExecution = Label()
        emitRuntimeBoolean("isBreakRequested")
        mv.visitJumpInsn(IFEQ, continueExecution)
        mv.visitInsn(RETURN)
        mv.visitLabel(continueExecution)
    }

    private fun emitProcedureResultCheck(kind: CompilerValueKind?) {
        if (kind == null) return
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(kind.name)
        mv.visitMethodInsn(INVOKEVIRTUAL, "dev/panini/compiler/CompiledProgramRuntime",
            "requireProcedureResult", "(Ljava/lang/String;)V", false)
    }

    private fun emitRuntimeVoid(method: String) {
        mv.visitVarInsn(ALOAD, 0)
        mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, method, "()V", false)
    }

    private fun emitWatched(method: String, id: String, names: List<String>, returns: String) {
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(id)
        mv.visitLdcInsn(names.joinToString(" "))
        mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, method, "(Ljava/lang/String;Ljava/lang/String;)$returns", false)
    }

    private fun emitRuntimeBoolean(method: String) {
        mv.visitVarInsn(ALOAD, 0)
        mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, method, "()Z", false)
    }

    private fun emitCall(call: CompilerInstruction.Call) {
        val bindings = allocateLocal(1)
        mv.visitTypeInsn(NEW, "java/util/HashMap")
        mv.visitInsn(DUP)
        mv.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false)
        mv.visitVarInsn(ASTORE, bindings)
        call.bindings.forEach { (karaka, expression) ->
            mv.visitVarInsn(ALOAD, bindings)
            mv.visitFieldInsn(GETSTATIC, "dev/panini/core/Karaka", karaka.name, "Ldev/panini/core/Karaka;")
            emitExpression(expression)
            mv.visitMethodInsn(
                INVOKEVIRTUAL,
                "java/util/HashMap",
                "put",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;",
                false,
            )
            mv.visitInsn(POP)
        }
        val nominalBindings = allocateLocal(1)
        mv.visitTypeInsn(NEW, "java/util/HashMap")
        mv.visitInsn(DUP)
        mv.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false)
        mv.visitVarInsn(ASTORE, nominalBindings)
        call.nominalBindings.forEach { (role, expression) ->
            mv.visitVarInsn(ALOAD, nominalBindings)
            mv.visitFieldInsn(GETSTATIC, "dev/panini/execution/NominalOperandRole", role.name,
                "Ldev/panini/execution/NominalOperandRole;")
            emitExpression(expression)
            mv.visitMethodInsn(INVOKEVIRTUAL, "java/util/HashMap", "put",
                "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", false)
            mv.visitInsn(POP)
        }
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(call.dhatuUpadesha)
        mv.visitLdcInsn(call.operationName)
        mv.visitLdcInsn(call.requiredSanadi)
        mv.visitVarInsn(ALOAD, bindings)
        mv.visitVarInsn(ALOAD, nominalBindings)
        if (call.copularPredicate == null) mv.visitInsn(ACONST_NULL)
        else mv.visitFieldInsn(GETSTATIC, "dev/panini/execution/CopularPredicate", call.copularPredicate.name,
            "Ldev/panini/execution/CopularPredicate;")
        mv.visitMethodInsn(
            INVOKEVIRTUAL,
            RUNTIME,
            "executeDirectValue",
            "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ldev/panini/execution/CopularPredicate;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitActionIdentityIndex(root: String, identity: dev.panini.core.ActionIdentity?) {
        if (identity == null) return
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(root)
        mv.visitLdcInsn(identity.compiledHistoryKey())
        mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "indexActionIdentity",
            "(Ljava/lang/String;Ljava/lang/String;)V", false)
    }

    private fun emitRecallAction(instruction: CompilerInstruction.RecallAction) {
        val values = List(instruction.participantRoles.size) { allocateLocal(1) }
        values.asReversed().forEach { mv.visitVarInsn(ASTORE, it) }
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(instruction.actionIdentity?.compiledHistoryKey() ?: instruction.dhatuUpadesha)
        mv.visitLdcInsn(values.size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/core/Karaka")
        instruction.participantRoles.forEachIndexed { index, role ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitFieldInsn(GETSTATIC, "dev/panini/core/Karaka", role.name, "Ldev/panini/core/Karaka;")
            mv.visitInsn(AASTORE)
        }
        mv.visitLdcInsn(values.size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/execution/SanskritValue")
        values.forEachIndexed { index, local ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitVarInsn(ALOAD, local)
            mv.visitInsn(AASTORE)
        }
        mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "recallActionValues",
            "(Ljava/lang/String;[Ldev/panini/core/Karaka;[Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;", false)
    }

    private fun emitRecordActionFrame(instruction: CompilerInstruction.RecordActionFrame) {
        val result = allocateLocal(1)
        mv.visitVarInsn(ASTORE, result)
        val values = List(instruction.participantRoles.size) { allocateLocal(1) }
        values.asReversed().forEach { mv.visitVarInsn(ASTORE, it) }
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(instruction.dhatuUpadesha)
        mv.visitVarInsn(ALOAD, result)
        mv.visitLdcInsn(values.size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/core/Karaka")
        instruction.participantRoles.forEachIndexed { index, role ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitFieldInsn(GETSTATIC, "dev/panini/core/Karaka", role.name, "Ldev/panini/core/Karaka;")
            mv.visitInsn(AASTORE)
        }
        mv.visitLdcInsn(values.size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/execution/SanskritValue")
        values.forEachIndexed { index, local ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitVarInsn(ALOAD, local)
            mv.visitInsn(AASTORE)
        }
        if (instruction.expandGroups.isNotEmpty()) {
            mv.visitLdcInsn(instruction.expandGroups.joinToString("") { if (it) "1" else "0" })
            mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "recordExpandedActionFrameValues",
                "(Ljava/lang/String;Ldev/panini/execution/SanskritValue;[Ldev/panini/core/Karaka;[Ldev/panini/execution/SanskritValue;Ljava/lang/String;)V", false)
        } else {
            mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "recordActionFrameValues",
                "(Ljava/lang/String;Ldev/panini/execution/SanskritValue;[Ldev/panini/core/Karaka;[Ldev/panini/execution/SanskritValue;)V", false)
        }
    }

    private fun emitEnterFrame(call: CompilerInstruction.EnterFrame) {
        val parameterNames = allocateLocal(1)
        val values = List(call.parameterNames.size) { allocateLocal(1) }
        values.asReversed().forEach { local -> mv.visitVarInsn(ASTORE, local) }
        call.parameterKinds.takeUnless { call.typedParticipants }.orEmpty().forEachIndexed { index, kind ->
            mv.visitVarInsn(ALOAD, values[index])
            mv.visitLdcInsn(kind.name)
            val diagnostic = call.argumentDiagnostics.getOrNull(index)
            mv.visitLdcInsn(diagnostic?.code.orEmpty())
            mv.visitLdcInsn(diagnostic?.message.orEmpty())
            mv.visitLdcInsn(diagnostic?.span?.start ?: -1)
            mv.visitLdcInsn(diagnostic?.span?.endExclusive ?: -1)
            mv.visitLdcInsn(diagnostic?.offendingText.orEmpty())
            mv.visitMethodInsn(INVOKESTATIC, "dev/panini/compiler/CompilerValueOperations",
                "requireArgumentKind",
                "(Ldev/panini/execution/SanskritValue;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V",
                false)
        }
        emitStringArray(call.parameterNames)
        mv.visitVarInsn(ASTORE, parameterNames)
        mv.visitVarInsn(ALOAD, 0)
        mv.visitVarInsn(ALOAD, parameterNames)
        mv.visitLdcInsn(values.size)
        mv.visitTypeInsn(ANEWARRAY, "dev/panini/execution/SanskritValue")
        values.forEachIndexed { index, local ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitVarInsn(ALOAD, local)
            mv.visitInsn(AASTORE)
        }
        if (call.typedParticipants) {
            emitStringArray(call.parameterKinds.map { kind -> when (kind) {
                CompilerValueKind.NUMBER -> "SANKHYA"
                CompilerValueKind.TEXT -> "SHABDA"
                CompilerValueKind.LIST -> "SUCHI"
                else -> error("Unsupported typed participant kind: $kind")
            } })
        }
        mv.visitMethodInsn(
            INVOKEVIRTUAL,
            RUNTIME,
            if (call.typedParticipants) "enterTypedFrame" else if (call.scopedBinding) "enterBindingFrame" else "enterFrame",
            if (call.typedParticipants) "([Ljava/lang/String;[Ldev/panini/execution/SanskritValue;[Ljava/lang/String;)V"
            else "([Ljava/lang/String;[Ldev/panini/execution/SanskritValue;)V",
            false,
        )
    }

    private fun emitResolveArgument(argument: CompilerInstruction.ResolveArgument) {
        mv.visitVarInsn(ALOAD, 0)
        mv.visitLdcInsn(argument.name)
        // A name the program stores into has no fallback text: read before it holds a value, it fails (StoredNames).
        if (argument.name in storedNames && (argument.fallback == null ||
                (argument.fallback as? dev.panini.execution.SanskritValue.Shabda)?.text == argument.name)) {
            mv.visitMethodInsn(INVOKEVIRTUAL, RUNTIME, "resolveStoredArgument",
                "(Ljava/lang/String;)Ldev/panini/execution/SanskritValue;", false)
            return
        }
        argument.fallback?.let { StructuredValueBytecodeEmitter.emit(mv, it) } ?: mv.visitInsn(ACONST_NULL)
        mv.visitMethodInsn(
            INVOKEVIRTUAL,
            RUNTIME,
            "resolveArgument",
            "(Ljava/lang/String;Ldev/panini/execution/SanskritValue;)Ldev/panini/execution/SanskritValue;",
            false,
        )
    }

    private fun emitExpression(expression: ExecutionExpression) {
        when (expression) {
            is ExecutionExpression.Pada -> {
                mv.visitLdcInsn(expression.prakriti)
                expression.value?.let { StructuredValueBytecodeEmitter.emit(mv, it) }
                    ?: mv.visitInsn(ACONST_NULL)
                emitStringArray(expression.samjnas.map { when (it) {
                    is dev.panini.shiksha.Samjna.Rudhi -> "RUDHI:${it.word}"
                    is Enum<*> -> it.name
                } })
                expression.memberSelection?.let { mv.visitLdcInsn(it.name) } ?: mv.visitInsn(ACONST_NULL)
                mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/PaniniRuntime",
                    "createPadaExpression",
                    "(Ljava/lang/String;Ldev/panini/execution/SanskritValue;[Ljava/lang/String;Ljava/lang/String;)Ldev/panini/execution/ExecutionExpression\$Pada;",
                    false,
                )
            }
            is ExecutionExpression.TypedOperand -> {
                StructuredValueBytecodeEmitter.emit(mv, expression.value)
                mv.visitFieldInsn(
                    GETSTATIC,
                    "dev/panini/core/SupAffix",
                    expression.sup.name,
                    "Ldev/panini/core/SupAffix;",
                )
                expression.referenceName?.let { mv.visitLdcInsn(it) } ?: mv.visitInsn(ACONST_NULL)
                mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/PaniniRuntime",
                    "createTypedOperandExpression",
                    "(Ldev/panini/execution/SanskritValue;Ldev/panini/core/SupAffix;Ljava/lang/String;)Ldev/panini/execution/ExecutionExpression\$TypedOperand;",
                    false,
                )
            }
            is ExecutionExpression.Coordination -> {
                mv.visitLdcInsn(expression.members.size)
                mv.visitTypeInsn(ANEWARRAY, "dev/panini/execution/ExecutionExpression")
                expression.members.forEachIndexed { index, member ->
                    mv.visitInsn(DUP)
                    mv.visitLdcInsn(index)
                    emitExpression(member)
                    mv.visitInsn(AASTORE)
                }
                mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/PaniniRuntime",
                    "createCoordinationExpression",
                    "([Ldev/panini/execution/ExecutionExpression;)Ldev/panini/execution/ExecutionExpression\$Coordination;",
                    false,
                )
            }
            is ExecutionExpression.Reference -> {
                mv.visitLdcInsn(expression.name)
                mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/PaniniRuntime",
                    "createReferenceExpression",
                    "(Ljava/lang/String;)Ldev/panini/execution/ExecutionExpression\$Reference;",
                    false,
                )
            }
            is ExecutionExpression.Superlative -> {
                emitExpression(expression.group)
                mv.visitLdcInsn(expression.predicate.name)
                expression.key?.let(mv::visitLdcInsn) ?: mv.visitInsn(ACONST_NULL)
                mv.visitMethodInsn(
                    INVOKESTATIC,
                    "dev/panini/compiler/PaniniRuntime",
                    "createSuperlativeExpression",
                    "(Ldev/panini/execution/ExecutionExpression;Ljava/lang/String;Ljava/lang/String;)Ldev/panini/execution/ExecutionExpression\$Superlative;",
                    false,
                )
            }
        }
    }

    private fun emitStringArray(values: List<String>) {
        mv.visitLdcInsn(values.size)
        mv.visitTypeInsn(ANEWARRAY, "java/lang/String")
        values.forEachIndexed { index, value ->
            mv.visitInsn(DUP)
            mv.visitLdcInsn(index)
            mv.visitLdcInsn(value)
            mv.visitInsn(AASTORE)
        }
    }

    private companion object {
        const val RUNTIME = "dev/panini/compiler/CompiledProgramRuntime"
    }
}
