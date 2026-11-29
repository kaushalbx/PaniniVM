package dev.panini.compiler

import dev.panini.execution.ExecutionExpression
import dev.panini.execution.SanskritValue
import dev.panini.execution.ValueEnvironment
import dev.panini.execution.renderSankhyaResult
import dev.panini.execution.planning.ResolvedLeafPlanner
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertFailsWith
import kotlin.test.assertTrue

class CompilerIrTest {
    @Test
    fun `dynamic participant call emits ordered history metadata without adding operands`() {
        val plan = requireNotNull(ResolvedLeafPlanner.planAny(
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।"))
        val one = SanskritValue.Sankhya(1, "एक")
        val two = SanskritValue.Sankhya(2, "द्वि")
        val root = plan.resolved.invocation.dhatu.upadesha
        // Test transport of established metadata; this does not assert that
        // this numeric operation grammatically licenses simultaneous names.
        val history = listOf(
            dev.panini.execution.HistoryParticipant(ExecutionExpression.Pada("एक", value = one),
                dev.panini.core.Karaka.KARMAN),
            dev.panini.execution.HistoryParticipant(ExecutionExpression.Pada("द्वि", value = two),
                dev.panini.core.Karaka.KARMAN, setOf(dev.panini.core.Karaka.KARMAN, dev.panini.core.Karaka.KARANA)),
        )
        val instructions = listOf(
            CompilerInstruction.Constant(SanskritValue.Gana(listOf(one, two))),
            CompilerInstruction.CallParticipantGroup(root, plan.resolved.invocation.grammaticalFeatures,
                historyParticipants = history), CompilerInstruction.Store("LastResult"),
            CompilerInstruction.LoadActionParticipants(root, dev.panini.core.Karaka.KARMAN, asGroup = true),
            CompilerInstruction.Store("objects"),
            CompilerInstruction.LoadActionParticipants(root, dev.panini.core.Karaka.KARANA, asGroup = true),
            CompilerInstruction.Store("instruments"),
        )
        CompilerIrVerifier.verify(instructions)
        val bytes = CompilerProgramJvmEmitter.emit(CompilerProgram("DynamicHistoryNames", instructions, emptyList()))
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes("DynamicHistoryNames", bytes)
        val values = generated.getMethod("execute").invoke(null) as Map<*, *>
        assertEquals(3L, (values["LastResult"] as SanskritValue.Sankhya).value)
        assertEquals(SanskritValue.Gana(listOf(one, two)), values["objects"])
        assertEquals(SanskritValue.Gana(listOf(two)), values["instruments"])
    }

    @Test
    fun `pre action history snapshot freezes nested mutable collections`() {
        val one = SanskritValue.Sankhya(1, "एक")
        val two = SanskritValue.Sankhya(2, "द्वि")
        val items = mutableListOf<SanskritValue>(one)
        val original = SanskritValue.Suchi(items)
        val frozen = CompiledProgramRuntime().historySnapshot(original)
        items[0] = two
        assertEquals(SanskritValue.Suchi(listOf(one)), frozen)
        assertEquals(SanskritValue.Suchi(listOf(two)), original)
    }

    @Test
    fun `history freeze instruction retains value and rejects an empty stack`() {
        val value = SanskritValue.Suchi(listOf(SanskritValue.Sankhya(7, "सप्त")))
        val instructions = listOf(
            CompilerInstruction.Constant(value), CompilerInstruction.SnapshotHistoryValue,
            CompilerInstruction.StoreLocal("captured"),
            CompilerInstruction.LoadLocal("captured"), CompilerInstruction.LoadLocal("captured"),
            CompilerInstruction.Constant(SanskritValue.Sankhya(7, "सप्त")),
            CompilerInstruction.RecordActionFrame("दिवुँ", listOf(dev.panini.core.Karaka.KARMAN, dev.panini.core.Karaka.KARANA)),
            CompilerInstruction.LoadActionParticipants("दिवुँ", dev.panini.core.Karaka.KARMAN), CompilerInstruction.Store("object"),
            CompilerInstruction.LoadActionParticipants("दिवुँ", dev.panini.core.Karaka.KARANA), CompilerInstruction.Store("instrument"),
        )
        CompilerIrVerifier.verify(instructions)
        val bytes = CompilerProgramJvmEmitter.emit(CompilerProgram("FrozenHistoryValue", instructions, emptyList()))
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes("FrozenHistoryValue", bytes)
        val values = generated.getMethod("execute").invoke(null) as Map<*, *>
        assertEquals(value, values["object"])
        assertEquals(value, values["instrument"])
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.SnapshotHistoryValue))
        }
    }

    @Test
    fun `compiled exception preserves structured execution diagnostics`() {
        val diagnostic = dev.panini.execution.ExecutionDiagnostic(
            "MISSING_ANTECEDENT",
            "No compatible antecedent.",
            dev.panini.vyakaranam.ast.DocumentSourceSpan(0, 9),
            "तद्+अम्",
        )
        val failure = dev.panini.execution.ExecutionResult.Failure(
            dev.panini.execution.ExecutionError.INVALID_VALUE,
            "readable message",
            diagnostic = diagnostic,
        )

        val compiled = CompiledPaniniExecutionException.from(failure, "test")

        assertEquals(diagnostic, compiled.diagnostic)
        assertEquals("readable message", compiled.message)
    }

    @Test
    fun `history group loads retain a wrapper around one collection participant`() {
        val members = listOf(SanskritValue.Sankhya(1, "एक"))
        for (collection in listOf(SanskritValue.Suchi(members), SanskritValue.Gana(members))) {
        val instructions = listOf(
            CompilerInstruction.Constant(collection), CompilerInstruction.Constant(collection),
            CompilerInstruction.RecordActionFrame("डुदाञ्", listOf(dev.panini.core.Karaka.KARMAN)),
            CompilerInstruction.LoadActionParticipants("डुदाञ्", dev.panini.core.Karaka.KARMAN, asGroup = true),
            CompilerInstruction.PackOperands(listOf(true)), CompilerInstruction.Store("latest"),
            CompilerInstruction.LoadOrdinalActionParticipants("डुदाञ्", dev.panini.core.Karaka.KARMAN, 1, asGroup = true),
            CompilerInstruction.PackOperands(listOf(true)), CompilerInstruction.Store("first"))
        CompilerIrVerifier.verify(instructions)
        val bytes = CompilerProgramJvmEmitter.emit(CompilerProgram("WrappedHistoryGroups", instructions, emptyList()))
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes("WrappedHistoryGroups", bytes)
        val values = generated.getMethod("execute").invoke(null) as Map<*, *>
        assertEquals(collection, values["latest"])
        assertEquals(collection, values["first"])
        }
    }
    @Test
    fun `dynamic operand packing expands grammatical groups without flattening collections`() {
        val one = SanskritValue.Sankhya(1, "एक")
        val two = SanskritValue.Sankhya(2, "द्वि")
        val nested = SanskritValue.Suchi(listOf(two))
        val group = SanskritValue.Gana(listOf(one, nested))
        val expected = SanskritValue.Suchi(listOf(one, nested, two))
        assertEquals(expected, CompilerValueOperations.packOperands(arrayOf(group, two), "10"))
        assertEquals(nested, CompilerValueOperations.packOperands(arrayOf(SanskritValue.Gana(listOf(nested))), "1"))
        val instructions = listOf(
            CompilerInstruction.Constant(group), CompilerInstruction.Constant(two),
            CompilerInstruction.PackOperands(listOf(true, false)), CompilerInstruction.Store("LastResult"))
        CompilerIrVerifier.verify(instructions)
        val bytes = CompilerProgramJvmEmitter.emit(CompilerProgram("PackedParticipantOperands", instructions, emptyList()))
        val generated = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes("PackedParticipantOperands", bytes)
        val values = generated.getMethod("execute").invoke(null) as Map<*, *>
        assertEquals(expected, values["LastResult"])
        assertFailsWith<IllegalArgumentException> { CompilerIrVerifier.verify(listOf(CompilerInstruction.PackOperands(listOf(true)))) }
        assertFailsWith<IllegalArgumentException> { CompilerIrVerifier.verify(listOf(CompilerInstruction.PackOperands(emptyList()))) }
        assertFailsWith<CompiledPaniniExecutionException> { CompilerValueOperations.packOperands(arrayOf(nested), "1") }
        assertFailsWith<CompiledPaniniExecutionException> { CompilerValueOperations.packOperands(arrayOf(SanskritValue.Gana(emptyList())), "1") }
    }
    @Test
    fun `record reference resolution consumes one stack operand`() {
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.ResolveRecordReference))
        }
        CompilerIrVerifier.verify(listOf(
            CompilerInstruction.Constant(SanskritValue.Shabda("गुण")),
            CompilerInstruction.ResolveRecordReference,
            CompilerInstruction.LoadFieldOrLopa("मूल्य"),
            CompilerInstruction.Store("LastResult"),
        ))
    }

    @Test
    fun `numeric prohibition consumes two values without coercion`() {
        CompilerIrVerifier.verify(listOf(
            CompilerInstruction.Constant(SanskritValue.Shabda("शून्य")),
            CompilerInstruction.Constant(SanskritValue.Sankhya(0, "शून्य")),
            CompilerInstruction.CheckNumericProhibition))
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.CheckNumericProhibition))
        }
        CompilerValueOperations.checkNumericProhibition(SanskritValue.Shabda("शून्य"),
            SanskritValue.Sankhya(0, "शून्य"))
        assertEquals(dev.panini.execution.ExecutionError.ACTION_FAILED,
            assertFailsWith<CompiledPaniniExecutionException> {
                CompilerValueOperations.checkNumericProhibition(SanskritValue.Sankhya(0, "०"),
                    SanskritValue.Sankhya(0, "शून्य"))
            }.error)
    }

    @Test
    fun `natural member frame lowers to its own numeric collection instruction`() {
        for (phrase in listOf("सूची + ङस् सङ्ख्या + शस्", "सङ्ख्या + शस् सूची + ङस्")) {
            val plan = requireNotNull(ResolvedLeafPlanner.planAny(
                "$phrase युज् + णिच् + लोट् + सिप् ।"))
            val instructions = CompilerIrLowering.lowerLeafValues(plan)
            assertTrue(CompilerInstruction.Collection(CollectionOperator.SUM_NUMBER_MEMBERS) in instructions)
            assertFalse(CompilerInstruction.Collection(CollectionOperator.SUM) in instructions)
        }
        CompilerIrVerifier.verify(listOf(
            CompilerInstruction.Constant(SanskritValue.Suchi(emptyList())),
            CompilerInstruction.Collection(CollectionOperator.SUM_NUMBER_MEMBERS),
            CompilerInstruction.Constant(SanskritValue.Sankhya(1, "एक")),
            CompilerInstruction.Compare(ComparisonOperator.LESS_THAN),
            CompilerInstruction.Pop))
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(
                CompilerInstruction.Constant(SanskritValue.Sankhya(1, "एक")),
                CompilerInstruction.Collection(CollectionOperator.SUM_NUMBER_MEMBERS),
                CompilerInstruction.Pop))
        }
    }

    @Test
    fun `active range choice verifies its typed range and exclusion operands`() {
        val one = SanskritValue.Sankhya(1, "एक")
        val range = SanskritValue.Range(one, one)
        CompilerIrVerifier.verify(listOf(CompilerInstruction.Constant(range),
            CompilerInstruction.Store("सीमा"), CompilerInstruction.Load("सीमा"),
            CompilerInstruction.RandomActiveRange(), CompilerInstruction.Pop))
        CompilerIrVerifier.verify(listOf(CompilerInstruction.Constant(range),
            CompilerInstruction.Constant(SanskritValue.Suchi(emptyList())),
            CompilerInstruction.RandomActiveRange(true), CompilerInstruction.Pop))
        for (invalid in listOf(one, SanskritValue.Shabda("सीमा"), SanskritValue.Suchi(emptyList()))) {
            assertFailsWith<IllegalArgumentException> {
                CompilerIrVerifier.verify(listOf(CompilerInstruction.Constant(invalid),
                    CompilerInstruction.RandomActiveRange(), CompilerInstruction.Pop))
            }
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.Constant(range),
                CompilerInstruction.Constant(one), CompilerInstruction.RandomActiveRange(true), CompilerInstruction.Pop))
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.RandomActiveRange(), CompilerInstruction.Pop))
        }
    }

    @Test
    fun `compiled membership compares typed structured members`() {
        val number = SanskritValue.Sankhya(2, "द्वि")
        val list = SanskritValue.Gana(listOf(number))
        assertEquals(SanskritValue.Satya(true), CompilerValueOperations.listContains(list, number.copy(word = "द्वे")))
        assertEquals(SanskritValue.Satya(false), CompilerValueOperations.listContains(list, SanskritValue.Shabda("द्वि")))
        val record = SanskritValue.Rupa("बिन्दु", mapOf("मान" to number))
        assertEquals(SanskritValue.Satya(false), CompilerValueOperations.listContains(
            SanskritValue.Suchi(listOf(record)), record.copy(fields = mapOf("मान" to SanskritValue.Sankhya(3, "त्रि"))),
        ))
    }

    @Test
    fun `compiled equality uses typed payloads rather than rendering`() {
        val number = SanskritValue.Sankhya(2, "द्वि")
        assertTrue(CompilerValueOperations.equal(number, number.copy(word = "द्वे")))
        assertFalse(CompilerValueOperations.notEqual(number, number.copy(word = "द्वे")))
        assertFalse(CompilerValueOperations.equal(number, SanskritValue.Shabda("द्वि")))
    }

    @Test
    fun `copular numeric order lowers karaka values without loading its adjective`() {
        val plan = requireNotNull(ResolvedLeafPlanner.planAny(
            "शून्य + सुँ एक + ङसिँ न्यून + सुँ असँ + लट् + तिप् ।",
        ))
        val instructions = CompilerIrLowering.lowerCondition(plan)
        assertTrue(CompilerInstruction.Compare(ComparisonOperator.LESS_THAN) in instructions,
            "${plan.resolved.operation.name}: $instructions")
        assertFalse(CompilerInstruction.Load("न्यून") in CompilerIrLowering.lowerLeafValues(plan))
        val dynamic = requireNotNull(ResolvedLeafPlanner.planAny(
            "शून्य + सुँ अवस्था + ङसिँ न्यून + सुँ असँ + लट् + तिप् ।",
        ))
        assertEquals("न्यूनता", dynamic.resolved.operation.name, dynamic.resolved.toString())
        val greater = requireNotNull(ResolvedLeafPlanner.planAny(
            "द्वि + औ अवस्था + ङसिँ अधिक + औ असँ + लट् + तस् ।",
        ))
        assertTrue(CompilerInstruction.Compare(ComparisonOperator.GREATER_THAN) in CompilerIrLowering.lowerCondition(greater))
    }

    @Test
    fun `slice lower boundary does not overflow before clipping`() {
        val list = SanskritValue.Suchi(listOf(SanskritValue.Sankhya(7, "सप्त")))
        assertEquals(list, CompilerValueOperations.listSlice(
            list, SanskritValue.Sankhya(Int.MIN_VALUE.toLong(), "न्यूनतम"), SanskritValue.Sankhya(1, "एक"),
        ))
    }

    @Test
    fun `compiled final member extraction reports invalid scalar and empty operands`() {
        for (value in listOf(SanskritValue.Sankhya(2, "द्वि"), SanskritValue.Suchi(emptyList()))) {
            val failure = assertFailsWith<CompiledPaniniExecutionException> {
                CompilerValueOperations.listPop(value)
            }
            assertTrue(failure.message.orEmpty().isNotBlank())
        }
    }

    @Test
    fun `phala morphology is canonicalized before runtime load IR`() {
        val program = CompilerFrontend.lower(
            """
            द्वि + औट् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
            फल + अम् अवस्था + ङे दा + लोट् + सिप् ।
            """.trimIndent(),
            "CanonicalPhalaIr",
        )

        assertFalse(
            program.entryPoint.any { it == CompilerInstruction.Load("फल") },
            program.entryPoint.toString(),
        )
        assertTrue(CompilerInstruction.LoadLastResult in program.entryPoint, program.entryPoint.toString())
    }

    @Test
    fun `whole-program IR verifies procedure targets`() {
        val call = CompilerInstruction.InvokeProcedure("prakriya_0", 0)
        val program = CompilerProgram(
            className = "GeneratedProgram",
            entryPoint = listOf(
                CompilerInstruction.EnterFrame(emptyList()),
                call,
                CompilerInstruction.ExitFrame,
            ),
            procedures = listOf(CompilerProcedure("prakriya_0", listOf(CompilerInstruction.Return))),
        )

        CompilerProgramVerifier.verify(program)
        val failure = assertFailsWith<IllegalArgumentException> {
            CompilerProgramVerifier.verify(program.copy(procedures = emptyList()))
        }
        assertTrue(failure.message.orEmpty().contains("Unknown IR procedure"))
    }

    @Test
    fun `whole-program IR rejects duplicate procedures`() {
        val procedure = CompilerProcedure("prakriya_0", listOf(CompilerInstruction.Return))
        val failure = assertFailsWith<IllegalArgumentException> {
            CompilerProgramVerifier.verify(
                CompilerProgram("GeneratedProgram", emptyList(), listOf(procedure, procedure)),
            )
        }

        assertTrue(failure.message.orEmpty().contains("Duplicate IR procedure"))
    }

    @Test
    fun `procedure call IR carries frame arguments and structured values`() {
        val value = SanskritValue.Sankhya(2L, "द्वे")
        val frame = CompilerInstruction.EnterFrame(parameterNames = listOf("मान"))

        assertEquals(listOf("मान"), frame.parameterNames)
        CompilerIrVerifier.verify(
            listOf(CompilerInstruction.Constant(value), frame),
        )
    }

    @Test
    fun `whole-program verifier checks explicit frame shape and procedure arity`() {
        val procedure = CompilerProcedure(
            methodName = "prakriya_0",
            instructions = listOf(CompilerInstruction.Return),
            parameterNames = listOf("मान"),
        )
        fun program(frame: CompilerInstruction.EnterFrame, count: Int) = CompilerProgram(
            className = "GeneratedProgram",
            entryPoint = listOf(
                frame,
                CompilerInstruction.InvokeProcedure("prakriya_0", count),
                CompilerInstruction.ExitFrame,
            ),
            procedures = listOf(procedure),
        )

        CompilerProgramVerifier.verify(
            program(CompilerInstruction.EnterFrame(listOf("मान")), 1).copy(
                entryPoint = listOf(
                    CompilerInstruction.Constant(SanskritValue.Sankhya(2L, "द्वे")),
                    CompilerInstruction.EnterFrame(listOf("मान")),
                    CompilerInstruction.InvokeProcedure("prakriya_0", 1),
                    CompilerInstruction.ExitFrame,
                ),
            ),
        )
        assertFailsWith<IllegalArgumentException> {
            CompilerProgramVerifier.verify(
                program(CompilerInstruction.EnterFrame(emptyList()), 0),
            )
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerProgramVerifier.verify(
                program(CompilerInstruction.EnterFrame(listOf("मान", "मान")), 2),
            )
        }
    }

    @Test
    fun `whole-program verifier enforces typed procedure frames`() {
        val procedure = CompilerProcedure(
            methodName = "typed",
            instructions = listOf(CompilerInstruction.Return),
            parameterNames = listOf("मान"),
            parameterKinds = listOf(CompilerValueKind.NUMBER),
            returnKind = CompilerValueKind.NUMBER,
        )
        fun program(value: SanskritValue, frameKind: CompilerValueKind) = CompilerProgram(
            "TypedProgram",
            listOf(
                CompilerInstruction.Constant(value),
                CompilerInstruction.EnterFrame(listOf("मान"), listOf(frameKind)),
                CompilerInstruction.InvokeProcedure("typed", 1),
                CompilerInstruction.ExitFrame,
            ),
            listOf(procedure),
        )

        CompilerProgramVerifier.verify(
            program(SanskritValue.Sankhya(2, "द्वि"), CompilerValueKind.NUMBER),
        )
        CompilerProgramVerifier.verify(
            program(SanskritValue.Sankhya(2, "द्वि"), CompilerValueKind.UNKNOWN).copy(
                procedures = listOf(procedure.copy(parameterKinds = listOf(CompilerValueKind.UNKNOWN))),
            ),
        )
        assertFailsWith<IllegalArgumentException> {
            CompilerProgramVerifier.verify(
                program(SanskritValue.Shabda("राम"), CompilerValueKind.NUMBER),
            )
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerProgramVerifier.verify(
                program(SanskritValue.Sankhya(2, "द्वि"), CompilerValueKind.TEXT),
            )
        }
    }

    @Test
    fun `frame instructions cannot appear without a complete call sequence`() {
        val procedure = CompilerProcedure("prakriya_0", listOf(CompilerInstruction.Return))
        assertFailsWith<IllegalArgumentException> {
            CompilerProgramVerifier.verify(
                CompilerProgram(
                    "GeneratedProgram",
                    listOf(CompilerInstruction.InvokeProcedure("prakriya_0", 0)),
                    listOf(procedure),
                ),
            )
        }
    }

    @Test
    fun `return and break guard are explicit IR instructions`() {
        assertIs<CompilerInstruction.Return>(CompilerInstruction.Return)
        assertIs<CompilerInstruction.ReturnIfBreak>(CompilerInstruction.ReturnIfBreak)
    }

    @Test
    fun `constants loads stores and LastResult have balanced value flow`() {
        val value = SanskritValue.Sankhya(2L, "द्वे")
        val instructions = listOf(
            CompilerInstruction.Constant(value),
            CompilerInstruction.Store("मान"),
            CompilerInstruction.Load("मान"),
            CompilerInstruction.Store("LastResult"),
            CompilerInstruction.LoadLastResult,
            CompilerInstruction.Store("प्रतिलिपि"),
        )

        CompilerIrVerifier.verify(instructions)
    }

    @Test
    fun `list construction consumes its elements and produces one value`() {
        val instructions = listOf(
            CompilerInstruction.Constant(SanskritValue.Shabda("प्रथम")),
            CompilerInstruction.Constant(SanskritValue.Shabda("द्वितीय")),
            CompilerInstruction.BuildList(2),
            CompilerInstruction.Store("LastResult"),
        )

        CompilerIrVerifier.verify(instructions)
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.BuildList(1)))
        }
    }

    @Test
    fun `record construction and field access have explicit value flow`() {
        val instructions = listOf(
            CompilerInstruction.Constant(SanskritValue.Shabda("विजय")),
            numericConstant(3),
            CompilerInstruction.BuildRecord("परिणाम", listOf("अवस्था", "प्रयत्न-सङ्ख्या")),
            CompilerInstruction.LoadField("प्रयत्न-सङ्ख्या"),
            CompilerInstruction.Store("LastResult"),
        )

        CompilerIrVerifier.verify(instructions)
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(
                    CompilerInstruction.Constant(SanskritValue.Shabda("विजय")),
                    CompilerInstruction.Constant(SanskritValue.Shabda("पुनः")),
                    CompilerInstruction.BuildRecord("परिणाम", listOf("अवस्था", "अवस्था")),
                ),
            )
        }
    }

    @Test
    fun `text rendering and truth primitives have typed stack flow`() {
        val two = SanskritValue.Sankhya(2L, "द्वे")
        CompilerIrVerifier.verify(
            listOf(
                CompilerInstruction.Constant(two),
                CompilerInstruction.IsEven,
                CompilerInstruction.Store("समत्वम्"),
                CompilerInstruction.Constant(SanskritValue.Shabda("फलम्")),
                CompilerInstruction.Constant(two),
                CompilerInstruction.RenderText(2),
                CompilerInstruction.Store("LastResult"),
            ),
        )
        assertEquals(SanskritValue.Satya(true), CompilerValueOperations.isEven(two))
        assertEquals(
            "फलम् द्वे",
            CompilerValueOperations.renderText(arrayOf(SanskritValue.Shabda("फलम्"), two)).toDisplayText(),
        )
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(CompilerInstruction.Constant(SanskritValue.Shabda("द्वे")), CompilerInstruction.IsEven),
            )
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.RenderText(1)))
        }
    }

    @Test
    fun `runtime boundary report counts static and dynamically selected action calls`() {
        val call = CompilerInstruction.Call("धातुः", "विशिष्टक्रिया", "", emptyMap())
        val program = CompilerProgram(
            "GeneratedProgram",
            listOf(call, CompilerInstruction.Store("LastResult"),
                CompilerInstruction.Constant(SanskritValue.Gana(listOf(SanskritValue.Sankhya(1L, "एक")))),
                CompilerInstruction.CallParticipantGroup("गण", dev.panini.execution.GrammaticalFeatures()),
                CompilerInstruction.Store("LastResult")),
            listOf(
                CompilerProcedure(
                    "prakriya_0",
                    listOf(call, CompilerInstruction.Store("LastResult"), CompilerInstruction.Return),
                ),
            ),
        )

        assertEquals(mapOf("विशिष्टक्रिया" to 2, "dynamic:गण" to 1), CompilerRuntimeBoundaryReport.operations(program))
    }

    @Test
    fun `collection operations preserve verifier value types`() {
        val list = SanskritValue.Suchi(listOf(SanskritValue.Shabda("एक")))
        CompilerIrVerifier.verify(listOf(
            CompilerInstruction.Constant(list),
            CompilerInstruction.Collection(CollectionOperator.REVERSE),
            CompilerInstruction.Duplicate,
            CompilerInstruction.Collection(CollectionOperator.CONCAT),
            CompilerInstruction.Constant(SanskritValue.Sankhya(1, "एकम्")),
            CompilerInstruction.Collection(CollectionOperator.INDEX),
            CompilerInstruction.BuildList(1),
            CompilerInstruction.Collection(CollectionOperator.LENGTH),
            CompilerInstruction.Store("LastResult"),
        ))
    }

    @Test
    fun `persistent collection runtime helpers preserve types and return removal pair`() {
        val one = SanskritValue.Sankhya(1, "एक")
        val two = SanskritValue.Sankhya(2, "द्वि")
        val nine = SanskritValue.Sankhya(9, "नवन्")
        val list = SanskritValue.Suchi(listOf(one, two), dev.panini.execution.ListMemberType.NUMBER)

        assertEquals(listOf(one, nine), assertIs<SanskritValue.Suchi>(
            CompilerValueOperations.listReplace(list, two, nine)).items)
        assertEquals(listOf(one, nine, two), assertIs<SanskritValue.Suchi>(
            CompilerValueOperations.listInsertAt(list, two, nine)).items)
        assertEquals(listOf(two), assertIs<SanskritValue.Suchi>(
            CompilerValueOperations.listRemoveAt(list, one)).items)
        val pair = assertIs<SanskritValue.Rupa>(CompilerValueOperations.listPopPair(list))
        assertEquals(two, pair.fields.getValue(dev.panini.execution.LIST_REMOVAL_VALUE_FIELD))
    }

    @Test
    fun `IR verifier rejects value stack underflow`() {
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.Store("मान")))
        }
    }

    @Test
    fun `comparison consumes two values and produces a branch condition`() {
        val one = SanskritValue.Sankhya(1L, "एकम्")
        val two = SanskritValue.Sankhya(2L, "द्वे")
        val instructions = listOf(
            CompilerInstruction.Constant(one),
            CompilerInstruction.Constant(two),
            CompilerInstruction.Compare(ComparisonOperator.LESS_THAN),
            CompilerInstruction.Branch("false"),
            CompilerInstruction.Jump("end"),
            CompilerInstruction.Label("false"),
            CompilerInstruction.Label("end"),
        )

        CompilerIrVerifier.verify(instructions)
        assertTrue(CompilerValueOperations.lessThan(one, two))
    }

    @Test
    fun `arithmetic consumes numbers and produces a storable value`() {
        val one = SanskritValue.Sankhya(1L, "एकम्")
        val two = SanskritValue.Sankhya(2L, "द्वे")
        val instructions = listOf(
            CompilerInstruction.Constant(one),
            CompilerInstruction.Constant(two),
            CompilerInstruction.Arithmetic(ArithmeticOperator.ADD),
            CompilerInstruction.Store("LastResult"),
        )

        CompilerIrVerifier.verify(instructions)
        assertEquals(3L, (CompilerValueOperations.add(one, two) as SanskritValue.Sankhya).value)
        assertEquals(1L, (CompilerValueOperations.minimum(one, two) as SanskritValue.Sankhya).value)
        assertEquals(8L, (CompilerValueOperations.power(two, SanskritValue.Sankhya(3L, "त्रीणि")) as SanskritValue.Sankhya).value)
        assertEquals(
            5L,
            (CompilerValueOperations.hypotenuse(
                SanskritValue.Sankhya(3L, "त्रि"),
                SanskritValue.Sankhya(4L, "चतुर्"),
            ) as SanskritValue.Sankhya).value,
        )
        assertFailsWith<IllegalArgumentException> {
            CompilerValueOperations.power(two, SanskritValue.Sankhya(-1L, "-1"))
        }
    }

    @Test
    fun `typed verifier rejects non boolean branch and non numeric arithmetic`() {
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(
                    CompilerInstruction.Constant(SanskritValue.Shabda("न सत्यम्")),
                    CompilerInstruction.Branch("end"),
                    CompilerInstruction.Label("end"),
                ),
            )
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(
                    CompilerInstruction.Constant(SanskritValue.Shabda("रामः")),
                    CompilerInstruction.Constant(SanskritValue.Sankhya(1L, "एकम्")),
                    CompilerInstruction.Arithmetic(ArithmeticOperator.ADD),
                    CompilerInstruction.Store("LastResult"),
                ),
            )
        }
    }

    @Test
    fun `conditional lowers to branch labels and jump`() {
        val condition = CompilerInstruction.Call(
            dhatuUpadesha = "condition",
            operationName = "condition",
            requiredSanadi = "",
            bindings = emptyMap(),
        )
        val consequent = CompilerInstruction.Call("then", "then", "", emptyMap())
        val alternate = CompilerInstruction.Call("else", "else", "", emptyMap())

        assertEquals(
            listOf(
                condition,
                CompilerInstruction.Duplicate,
                CompilerInstruction.Store("LastResult"),
                CompilerInstruction.Booleanize,
                CompilerInstruction.Branch("test_alternate"),
                consequent,
                CompilerInstruction.Store("LastResult"),
                CompilerInstruction.Jump("test_end"),
                CompilerInstruction.Label("test_alternate"),
                alternate,
                CompilerInstruction.Store("LastResult"),
                CompilerInstruction.Label("test_end"),
            ),
            CompilerIrLowering.lowerConditional(
                condition,
                listOf(consequent, CompilerInstruction.Store("LastResult")),
                listOf(alternate, CompilerInstruction.Store("LastResult")),
                "test",
            ),
        )
    }

    @Test
    fun `conditional without alternate still has a valid false target`() {
        val condition = booleanCall("condition")
        val consequent = valueInstructions("then")

        val instructions = CompilerIrLowering.lowerConditional(
            condition,
            consequent,
            labelPrefix = "single",
        )

        assertEquals(CompilerInstruction.Branch("single_alternate"), instructions[4])
        assertEquals(CompilerInstruction.Label("single_alternate"), instructions[8])
        CompilerIrVerifier.verify(instructions)
    }

    @Test
    fun `nested conditional labels remain distinct and valid`() {
        val inner = CompilerIrLowering.lowerConditional(
            booleanCall("inner-condition"),
            valueInstructions("inner-then"),
            valueInstructions("inner-else"),
            "inner",
        )
        val outer = CompilerIrLowering.lowerConditional(
            booleanCall("outer-condition"),
            inner,
            valueInstructions("outer-else"),
            "outer",
        )

        CompilerIrVerifier.verify(outer)
        assertEquals(
            outer.filterIsInstance<CompilerInstruction.Label>().map { it.name }.toSet().size,
            outer.filterIsInstance<CompilerInstruction.Label>().size,
        )
    }

    @Test
    fun `fixed repetition lowers to counter branch and back edge`() {
        val body = valueInstructions("body")

        val instructions = CompilerIrLowering.lowerRepeat(3, body, "test-repeat")

        assertEquals(
            listOf(
                numericConstant(0),
                CompilerInstruction.StoreLocal("test-repeat_counter"),
                CompilerInstruction.Label("test-repeat_start"),
                CompilerInstruction.LoadLocal("test-repeat_counter"),
                numericConstant(3),
                CompilerInstruction.Compare(ComparisonOperator.LESS_THAN),
                CompilerInstruction.Branch("test-repeat_exit"),
                *body.toTypedArray(),
                CompilerInstruction.IsProcedureReturnRequested,
                CompilerInstruction.Branch("test-repeat_exit", whenTrue = true),
                CompilerInstruction.ConsumeBreak,
                CompilerInstruction.Branch("test-repeat_exit", whenTrue = true),
                CompilerInstruction.LoadLocal("test-repeat_counter"),
                numericConstant(1),
                CompilerInstruction.Arithmetic(ArithmeticOperator.ADD),
                CompilerInstruction.StoreLocal("test-repeat_counter"),
                CompilerInstruction.Jump("test-repeat_start"),
                CompilerInstruction.Label("test-repeat_exit"),
            ),
            instructions,
        )
    }

    @Test
    fun `fixed repetition rejects a negative count`() {
        assertFailsWith<IllegalArgumentException> {
            CompilerIrLowering.lowerRepeat(-1, emptyList())
        }
    }

    @Test
    fun `nested fixed repetitions have independent counters and labels`() {
        val inner = CompilerIrLowering.lowerRepeat(
            count = 2,
            body = valueInstructions("body"),
            namePrefix = "inner",
        )
        val outer = CompilerIrLowering.lowerRepeat(
            count = 3,
            body = inner,
            namePrefix = "outer",
        )

        CompilerIrVerifier.verify(outer)
        assertEquals(
            setOf("outer_counter", "inner_counter"),
            outer.filterIsInstance<CompilerInstruction.StoreLocal>().map { it.name }.toSet(),
        )
        assertEquals(
            4,
            outer.filterIsInstance<CompilerInstruction.Label>().map { it.name }.toSet().size,
        )
    }

    @Test
    fun `unbounded while lowers condition budget break and back edge`() {
        val condition = booleanCall("condition")
        val body = valueInstructions("body")

        val instructions = CompilerIrLowering.lowerWhile(
            condition,
            body,
            namePrefix = "test-while",
        )

        assertEquals(
            listOf(
                numericConstant(0),
                CompilerInstruction.StoreLocal("test-while_counter"),
                CompilerInstruction.Label("test-while_condition"),
                condition,
                CompilerInstruction.Branch("test-while_victory"),
                CompilerInstruction.EnterConditionIteration,
                *body.toTypedArray(),
                CompilerInstruction.IsProcedureReturnRequested,
                CompilerInstruction.Branch("test-while_return_exit", whenTrue = true),
                CompilerInstruction.LoadLocal("test-while_counter"),
                numericConstant(1),
                CompilerInstruction.Arithmetic(ArithmeticOperator.ADD),
                CompilerInstruction.StoreLocal("test-while_counter"),
                CompilerInstruction.ConsumeBreak,
                CompilerInstruction.Branch("test-while_victory", whenTrue = true),
                CompilerInstruction.Jump("test-while_condition"),
                CompilerInstruction.Label("test-while_victory"),
                CompilerInstruction.Constant(SanskritValue.Shabda("विजय")),
                CompilerInstruction.LoadLocal("test-while_counter"),
                CompilerInstruction.Cardinalize,
                CompilerInstruction.Duplicate,
                CompilerInstruction.Store("प्रयत्न-सङ्ख्या"),
                CompilerInstruction.BuildRecord("परिणाम", listOf("अवस्था", "प्रयत्न-सङ्ख्या")),
                CompilerInstruction.Duplicate,
                CompilerInstruction.Store(CompilerIrLowering.LOOP_RECORD),
                CompilerInstruction.Store("LastResult"),
                CompilerInstruction.Jump("test-while_target"),
                CompilerInstruction.Label("test-while_target"),
                CompilerInstruction.Label("test-while_return_exit"),
            ),
            instructions,
        )
    }

    @Test
    fun `bounded while lowers exhaustion outcome and result target`() {
        val exhausted = valueInstructions("exhausted")
        val target = valueCall("target")

        val instructions = CompilerIrLowering.lowerWhile(
            condition = booleanCall("condition"),
            body = valueInstructions("body"),
            maximumIterations = 4L,
            exhausted = exhausted,
            resultTarget = listOf(target, CompilerInstruction.Store("LastResult")),
            namePrefix = "bounded",
        )

        assertTrue(instructions.contains(numericConstant(4)))
        assertTrue(instructions.contains(CompilerInstruction.Compare(ComparisonOperator.LESS_THAN)))
        assertTrue(instructions.contains(CompilerInstruction.Label("bounded_exhausted")))
        assertTrue(
            instructions.contains(
                CompilerInstruction.BuildRecord("परिणाम", listOf("अवस्था", "प्रयत्न-सङ्ख्या")),
            ),
        )
        assertTrue(instructions.contains(CompilerInstruction.Store(CompilerIrLowering.LOOP_RECORD)))
        assertEquals(CompilerInstruction.Label("bounded_return_exit"), instructions.last())
        assertEquals(CompilerInstruction.Store("LastResult"), instructions[instructions.lastIndex - 1])
        CompilerIrVerifier.verify(instructions)
    }

    @Test
    fun `reported-result while captures each body condition`() {
        val instructions = CompilerIrLowering.lowerWhile(
            condition = null,
            body = valueInstructions("body"),
            usesReportedCondition = true,
            negatedReportedCondition = true,
            namePrefix = "reported",
        )

        assertTrue(instructions.contains(CompilerInstruction.InitializeLoopCondition("reported_reported_condition")))
        assertTrue(instructions.contains(CompilerInstruction.ClearReportedCondition))
        assertTrue(instructions.contains(CompilerInstruction.CaptureReportedCondition("reported_reported_condition")))
    }

    @Test
    fun `nested while loops retain independent control state`() {
        val inner = CompilerIrLowering.lowerWhile(
            booleanCall("inner-condition"),
            valueInstructions("inner-body"),
            namePrefix = "inner",
        )
        val outer = CompilerIrLowering.lowerWhile(
            booleanCall("outer-condition"),
            inner,
            maximumIterations = 2L,
            namePrefix = "outer",
        )

        CompilerIrVerifier.verify(outer)
        assertEquals(
            setOf("outer_counter", "inner_counter"),
            outer.filterIsInstance<CompilerInstruction.StoreLocal>().map { it.name }.toSet(),
        )
    }

    @Test
    fun `IR verifier rejects unknown loop state`() {
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.LoadLocal("missing")))
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(CompilerInstruction.TestLoopCondition("missing", negated = false)),
            )
        }
    }

    @Test
    fun `IR verifier propagates stored value kinds`() {
        val text = SanskritValue.Shabda("पाठः")
        val invalidNamedLoad = listOf(
            CompilerInstruction.Constant(text),
            CompilerInstruction.Store("मूल्यम्"),
            CompilerInstruction.Load("मूल्यम्"),
            numericConstant(1),
            CompilerInstruction.Arithmetic(ArithmeticOperator.ADD),
            CompilerInstruction.Pop,
        )
        val invalidLocalLoad = listOf(
            CompilerInstruction.Constant(text),
            CompilerInstruction.StoreLocal("local"),
            CompilerInstruction.LoadLocal("local"),
            CompilerInstruction.Cardinalize,
            CompilerInstruction.Pop,
        )

        assertFailsWith<IllegalArgumentException> { CompilerIrVerifier.verify(invalidNamedLoad) }
        assertFailsWith<IllegalArgumentException> { CompilerIrVerifier.verify(invalidLocalLoad) }
    }

    @Test
    fun `IR verifier merges stored kinds conservatively at control flow joins`() {
        val instructions = listOf(
            CompilerInstruction.Constant(SanskritValue.Satya(true)),
            CompilerInstruction.Booleanize,
            CompilerInstruction.Branch("text"),
            numericConstant(1),
            CompilerInstruction.Store("joined"),
            CompilerInstruction.Jump("merge"),
            CompilerInstruction.Label("text"),
            CompilerInstruction.Constant(SanskritValue.Shabda("पाठः")),
            CompilerInstruction.Store("joined"),
            CompilerInstruction.Label("merge"),
            CompilerInstruction.Load("joined"),
            CompilerInstruction.Pop,
        )

        CompilerIrVerifier.verify(instructions)
    }

    @Test
    fun `IR verifier rejects statically invalid collection operands`() {
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(
                    numericConstant(1),
                    CompilerInstruction.Collection(CollectionOperator.LENGTH),
                    CompilerInstruction.Pop,
                ),
            )
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(
                    CompilerInstruction.Constant(SanskritValue.Suchi(emptyList())),
                    CompilerInstruction.Constant(SanskritValue.Shabda("प्रथम")),
                    CompilerInstruction.Collection(CollectionOperator.INDEX),
                    CompilerInstruction.Pop,
                ),
            )
        }
    }

    @Test
    fun `IR verifier rejects missing and duplicate labels`() {
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(listOf(CompilerInstruction.Jump("missing")))
        }
        assertFailsWith<IllegalArgumentException> {
            CompilerIrVerifier.verify(
                listOf(
                    CompilerInstruction.Label("same"),
                    CompilerInstruction.Label("same"),
                ),
            )
        }
    }

    @Test
    fun `numeric leaf lowers to a backend neutral call`() {
        val plan = requireNotNull(ResolvedLeafPlanner.planAny(
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।",
        ))

        val call = assertIs<CompilerInstruction.Call>(CompilerIrLowering.lowerLeaf(plan))

        assertEquals("युजिँर्", call.dhatuUpadesha)
        assertEquals("सङ्ख्यायोजनम्", call.operationName)
        assertEquals("", call.requiredSanadi)
        val values = call.bindings.values.flatMap { expression ->
            when (expression) {
                is ExecutionExpression.Coordination -> expression.members
                else -> listOf(expression)
            }
        }.mapNotNull { expression ->
            when (expression) {
                is ExecutionExpression.Pada -> expression.value
                is ExecutionExpression.TypedOperand -> expression.value
                else -> null
            }
        }.filterIsInstance<SanskritValue.Sankhya>().map { it.value }
        assertEquals(listOf(1L, 2L), values)
    }

    @Test
    fun `numeric value leaf lowers to arithmetic and stores LastResult`() {
        val plan = requireNotNull(ResolvedLeafPlanner.planAny(
            "एक + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।",
        ))

        val instructions = CompilerIrLowering.lowerLeafValues(plan)

        assertIs<CompilerInstruction.Constant>(instructions.first())
        assertEquals(CompilerInstruction.Arithmetic(ArithmeticOperator.ADD), instructions[2])
        assertEquals(CompilerInstruction.Store("LastResult"), instructions.last())
        CompilerIrVerifier.verify(instructions)
    }

    @Test
    fun `scale and exact square root lower to unary numeric IR`() {
        val scale = requireNotNull(ResolvedLeafPlanner.planAny(
            "पञ्चन् + शस् एध् + णिच् + लोट् + सिप् ।",
        ))
        val squareRoot = requireNotNull(ResolvedLeafPlanner.planAny(
            "नवन् + शस् मूल् + णिच् + लोट् + सिप् ।",
        ))

        val scaleInstructions = CompilerIrLowering.lowerLeafValues(scale)
        val rootInstructions = CompilerIrLowering.lowerLeafValues(squareRoot)

        assertTrue(
            CompilerInstruction.NumericUnary(NumericUnaryOperator.SCALE_DOUBLE) in scaleInstructions,
        )
        assertTrue(
            CompilerInstruction.NumericUnary(NumericUnaryOperator.EXACT_SQUARE_ROOT) in rootInstructions,
        )
        assertEquals(10L, (CompilerValueOperations.scaleDouble(SanskritValue.Sankhya(5, "पञ्च")) as SanskritValue.Sankhya).value)
        assertEquals(3L, (CompilerValueOperations.exactSquareRoot(SanskritValue.Sankhya(9, "नव")) as SanskritValue.Sankhya).value)
        assertFailsWith<CompiledPaniniExecutionException> {
            CompilerValueOperations.exactSquareRoot(SanskritValue.Sankhya(2, "द्वि"))
        }
    }

    @Test
    fun `numeric condition lowers operands and comparison without a runtime call`() {
        val greater = requireNotNull(ResolvedLeafPlanner.planAny(
            "द्वि + औट् एक + अम् च विद् + लोट् + थास् ।",
        ))
        val less = requireNotNull(ResolvedLeafPlanner.planAny(
            "एक + अम् द्वि + औट् च नि + विद् + लोट् + थास् ।",
        ))

        val greaterInstructions = CompilerIrLowering.lowerCondition(greater)
        val lessInstructions = CompilerIrLowering.lowerCondition(less)

        assertEquals(CompilerInstruction.Compare(ComparisonOperator.GREATER_THAN), greaterInstructions.last())
        assertEquals(CompilerInstruction.Compare(ComparisonOperator.LESS_THAN), lessInstructions.last())
        assertTrue(greaterInstructions.none { it is CompilerInstruction.Call })
        assertTrue(lessInstructions.none { it is CompilerInstruction.Call })
    }

    @Test
    fun `locative collection membership lowers from its karaka frame`() {
        val plan = requireNotNull(
            ResolvedLeafPlanner.planAny(
                "द्वि + औ सूची + ङि असँ + लट् + तस् ।",
                ValueEnvironment(
                    mapOf(
                        "सूची" to SanskritValue.Suchi(
                            listOf(SanskritValue.Sankhya(2, "द्वि")),
                        ),
                    ),
                ),
            ),
        )

        val instructions = CompilerIrLowering.lowerCondition(plan)

        assertTrue(
            CompilerInstruction.Collection(CollectionOperator.CONTAINS) in instructions,
            instructions.toString(),
        )
        assertTrue(instructions.none { it is CompilerInstruction.Call }, instructions.toString())
    }

    @Test
    fun `boolean and loop target behavior lowers to ordinary value IR`() {
        val condition = requireNotNull(ResolvedLeafPlanner.planAny(
            "द्वि + औट् एक + अम् च विद् + लोट् + थास् ।",
        ))
        val target = requireNotNull(ResolvedLeafPlanner.planAny(
            "चक्रफल + अम् मुद्र् + लोट् + सिप् ।",
        ))

        val conditionInstructions = CompilerIrLowering.lowerCondition(condition)
        assertEquals(CompilerInstruction.Compare(ComparisonOperator.GREATER_THAN), conditionInstructions.last())

        val targetInstructions = CompilerIrLowering.lowerLoopTarget(target)
        assertTrue(targetInstructions.contains(CompilerInstruction.LoadField("अवस्था")))
        assertTrue(targetInstructions.contains(CompilerInstruction.Store("चक्रफल")))
        assertTrue(targetInstructions.contains(CompilerInstruction.Pop))
        assertEquals(CompilerInstruction.Store("LastResult"), targetInstructions.last())
    }


    private fun booleanCall(name: String) = CompilerInstruction.Call(
        dhatuUpadesha = name,
        operationName = name,
        requiredSanadi = "",
        bindings = emptyMap(),
    )

    private fun valueCall(name: String) = CompilerInstruction.Call(
        dhatuUpadesha = name,
        operationName = name,
        requiredSanadi = "",
        bindings = emptyMap(),
    )

    private fun valueInstructions(name: String) = listOf(
        valueCall(name),
        CompilerInstruction.Store("LastResult"),
    )

    private fun numericConstant(value: Long) = CompilerInstruction.Constant(
        SanskritValue.Sankhya(value, renderSankhyaResult(value) ?: value.toString()),
    )
}
