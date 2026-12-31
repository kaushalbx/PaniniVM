package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** The features of the 2026-12-14 plan, each run in the interpreter and the compiler. */
class LanguageFeaturesTest {
    private fun interpreted(source: String): String {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.all { it is ExecutionResult.Success }, results.toString())
        return (results.last() as ExecutionResult.Success).value
    }

    private fun compiled(source: String, name: String): String {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return values.getValue("LastResult").toDisplayText()
    }

    private fun both(source: String, name: String, expected: String) {
        assertEquals(expected, interpreted(source), "interpreter")
        assertEquals(expected, compiled(source, name), "compiler")
    }

    private fun failure(source: String): ExecutionResult.Failure =
        PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Failure>().first()

    private val seven = "सप्तन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"

    @Test fun `a locative absolute guards its sentence`() {
        both(seven + "अङ्क + ङि पञ्चन् + भ्यस् अधिक + ङि अङ्क + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।", "GuardHolds", "नव")
        both(seven + "अङ्क + ङि दशन् + भ्यस् अधिक + ङि अङ्क + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।", "GuardFails", "असत्यम्")
        val staged = "त्रि + शस् द्वि + औट् च गुण + णिच् + लोट् + सिप् ततः अङ्क + ङि %s + भ्यस् अधिक + ङि द्वि + औट् च गुण + णिच् + लोट् + सिप् ।"
        both(seven + staged.format("पञ्चन्"), "GuardInStage", "द्वादश")
        both(seven + staged.format("दशन्"), "GuardInStageFails", "असत्यम्")
    }

    private val contracted = """
        योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        प्रथम + टाप् + सुँ सङ्ख्या + सुँ शून्य + ङसिँ अधिक + सुँ भू + लिङ् + तिप् ।
        प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ।
        फल + सुँ दशन् + भ्यस् न्यून + सुँ भू + लिङ् + तिप् ॥
    """.trimIndent() + "\n"

    @Test fun `a procedure's leading and trailing tests are its contract`() {
        both(contracted + "द्वि + औट् त्रि + शस् च योग + टा डुकृञ् + उ + लोट् + सिप् ।", "ContractHolds", "पञ्च")
        assertEquals("PRECONDITION", failure(contracted + "शून्य + अम् त्रि + शस् च योग + टा डुकृञ् + उ + लोट् + सिप् ।").diagnostic?.code)
        assertEquals("POSTCONDITION", failure(contracted + "षष् + शस् सप्तन् + शस् च योग + टा डुकृञ् + उ + लोट् + सिप् ।").diagnostic?.code)
        val compiledFailure = runCatching { compiled(contracted + "षष् + शस् सप्तन् + शस् च योग + टा डुकृञ् + उ + लोट् + सिप् ।", "ContractBroken") }
        assertEquals("POSTCONDITION", (compiledFailure.exceptionOrNull()?.cause as? CompiledPaniniExecutionException)?.diagnostic?.code, compiledFailure.exceptionOrNull()?.cause.toString())
    }

    @Test fun `a krtya sentence runs when its place is first read`() {
        val deferred = "द्वि + औट् त्रि + शस् च युज् + णिच् + क्त्वा फल + सुँ मूल्य + ङि स्था + णिच् + तव्यत् + सुँ ।\n" +
            "दशन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\nमूल्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        both(deferred, "DeferredValue", "पञ्च")
        val order = dev.panini.execution.PvmScript.parse(deferred).map { it.text.trim().take(4) }
        assertEquals(listOf("दशन्", "द्वि", "मूल्"), order)
    }

    @Test fun `a deferred procedure call fills its place when it is read`() {
        val deferred = contracted + "द्वि + औ त्रि + जस् च योग + टा मूल्य + ङि डुकृञ् + तव्यत् + सुँ ।\n" +
            "दशन् + शस् मुद्र् + णिच् + लोट् + सिप् ।\nमूल्य + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।"
        both(deferred, "DeferredCall", "षट्")
    }

    @Test fun `a krtya sentence nothing reads is a warning`() {
        val source = "द्वि + औट् त्रि + शस् च युज् + णिच् + क्त्वा फल + सुँ मूल्य + ङि स्था + णिच् + तव्यत् + सुँ ।\nदशन् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        assertTrue(dev.panini.execution.PrakriyaScriptValidator.validate(source).any { it.code == "UNREAD_DEFERRED" })
    }

    @Test fun `a prefix the root does not have names the forms it has`() {
        val message = failure("चतुर् + शस् एक + अम् च सम् + क्रम् + णिच् + लोट् + सिप् ।").message
        assertTrue("अनु + क्रमुँ + णिच्" in message && "प्रति + क्रमुँ + णिच्" in message, message)
    }

    @Test fun `the editor offers the roots taught with the prefixes typed`() {
        val forms = dev.panini.dhatupatha.DhatuPathaRegistration.operationCatalog.prefixedForms(listOf("अनु")).map { it.second }
        assertTrue("अनु + क्रमुँ + णिच्" in forms, forms.toString())
        assertTrue(forms.none { it.startsWith("प्रति") }, forms.toString())
    }

    @Test fun `a word made with an affix tells its sutra and its sense`() {
        both("गर्ग + यञ् + ङस् सूत्र + अम् मुद्र् + णिच् + लोट् + सिप् ।", "AffixSutra", "4.1.105 गर्गादिभ्यो यञ्")
        both("संस्कृत + ङि अर्थ + ङि दधि + ठक् + ङस् अर्थ + अम् मुद्र् + णिच् + लोट् + सिप् ।", "AffixSense", "संस्कृत")
    }

    @Test fun `eva restricts and changes nothing, iva is refused`() {
        both("द्वि + ओस् त्रि + आम् च योग + सुँ पञ्चन् + भिस् सम + सुँ एव भू + लिङ् + तिप् ।\n" +
            "द्वि + औट् त्रि + शस् च एव युज् + णिच् + लोट् + सिप् ।", "EvaParticle", "पञ्च")
        assertEquals("PARTICLE_WITHOUT_OPERATION", failure("द्वि + औट् त्रि + शस् च इव युज् + णिच् + लोट् + सिप् ।").diagnostic?.code)
    }

    private val one = "एक + सुँ इति सूची + सुँ असँ + लट् + तिप् ।\n"
    private val second = "सूची + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् अन्यथा"

    @Test fun `an alternate that names a cause handles only that cause`() {
        both(one + "$second अभाव + ङसिँ शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।", "CauseHandled", "शून्य")
        assertEquals("POSITION_OUT_OF_RANGE", failure(one + "$second रिक्तत्व + ङसिँ शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।").diagnostic?.code)
        val compiledFailure = runCatching { compiled(one + "$second रिक्तत्व + ङसिँ शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।", "CausePassed") }
        assertEquals("POSITION_OUT_OF_RANGE", (compiledFailure.exceptionOrNull()?.cause as? CompiledPaniniExecutionException)?.diagnostic?.code,
            compiledFailure.toString())
    }

    @Test fun `a sentence in lrng runs on a copy and keeps only its result`() {
        both(seven + "दशन् + शस् अङ्क + ङि स्था + णिच् + लृङ् + तिप् ।\nअङ्क + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।", "TrialKeepsNothing", "नव")
        both("द्वि + औट् त्रि + शस् च युज् + णिच् + लृङ् + तिप् ।", "TrialResult", "पञ्च")
        val spoiling = """
            बिगाड + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            दशन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
            फल + सुँ शून्य + ङसिँ न्यून + सुँ भू + लिङ् + तिप् ॥
        """.trimIndent() + "\n"
        both(seven + spoiling + "बिगाड + टा डुकृञ् + लृङ् + त अन्यथा असिद्धत्व + ङसिँ एक + अम् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "अङ्क + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ।", "TrialFailsRestores", "नव")
        assertEquals("TRIAL_OUTPUT", failure("एक + अम् मुद्र् + णिच् + लृङ् + तिप् ।").diagnostic?.code)
    }

    private val lessen = """
        ह्रास + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        यदि प्रथम + टाप् + सुँ सङ्ख्या + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि प्रथम + टाप् + अम् सङ्ख्या + अम् एक + अम् च वि + युज् + णिच् + लोट् + सिप् अन्यथा फल + सुँ शून्य + सुँ असँ + लट् + तिप् ॥
    """.trimIndent() + "\n"

    @Test fun `yang on kr applies a procedure until its result stops changing`() {
        both(lessen + "पञ्चन् + शस् ह्रास + टा डुकृञ् + यङ् + लोट् + थास् ।", "UntilUnchanged", "शून्य")
    }

    private val numbers = "त्रि + जस् अष्टन् + जस् षष् + जस् नवन् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"

    @Test fun `san on jna seeks the first member that fits`() {
        both(numbers + "सूची + ङि पञ्चन् + भ्यस् अधिक + अम् ज्ञा + सन् + लोट् + थास् ।", "SeekFirst", "अष्टन्")
        both(numbers + "सूची + ङि दशन् + भ्यस् अधिक + अम् ज्ञा + सन् + लोट् + थास् अन्यथा अभाव + ङसिँ शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।",
            "SeekNone", "शून्य")
        val more = "द्वि + औ चतुर् + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" + numbers
        both(more + "राशि + ङि सूची + ङि च पञ्चन् + भ्यस् अधिक + अम् ज्ञा + सन् + लोट् + थास् ।", "SeekSeveral", "अष्टन्")
    }

    private val domains = """
        गणित + ङस् योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ॥
        विपरीत + ङस् योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च वि + युज् + णिच् + लोट् + सिप् ॥
    """.trimIndent() + "\n"

    @Test fun `a vocative sends the call to the procedure of the domain it addresses`() {
        both(domains + "हे गणित + सुँ , पञ्चन् + शस् द्वि + औट् च योजन + टा डुकृञ् + उ + लोट् + सिप् ।", "AddressedSum", "सप्त")
        both(domains + "हे विपरीत + सुँ , पञ्चन् + शस् द्वि + औट् च योजन + टा डुकृञ् + उ + लोट् + सिप् ।", "AddressedDifference", "त्रीणि")
        both(domains + "हे गणित + सुँ विपरीत + सुँ च , पञ्चन् + शस् द्वि + औट् च योजन + टा डुकृञ् + उ + लोट् + सिप् ।", "AddressedBoth",
            "[सप्त, त्रीणि]")
    }

    private val steps = """
        वृद्धि + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        प्रथम + टाप् + अम् सङ्ख्या + अम् च एक + अम् च युज् + णिच् + लोट् + सिप् ॥
        द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वि + औट् च गुण + णिच् + लोट् + सिप् ॥
    """.trimIndent() + "\n"

    @Test fun `a tatpurusha of two procedures runs one after the other`() {
        both(steps + "त्रि + शस् वृद्धि-द्विगुण + टा डुकृञ् + उ + लोट् + सिप् ।", "Composed", "अष्ट")
        both(steps + "त्रि + शस् वृद्धि-द्विगुण-वृद्धि + टा डुकृञ् + उ + लोट् + सिप् ।", "ComposedThree", "नव")
    }

    @Test fun `a compound may name procedures of another file of the module`() {
        val (library, main) = steps.trim().lines().chunked(2).map { it.joinToString("\n") + "\n" }
        val descriptor = PaniniModuleDescriptor("CrossFileCompound", listOf(
            PaniniModuleSource("ganita.pvm", library, isEntryPoint = false),
            PaniniModuleSource("mukhya.pvm", main + "त्रि + शस् वृद्धि-द्विगुण + टा डुकृञ् + उ + लोट् + सिप् ।\n")))
        val bytes = BytecodeCompiler.compileModule(descriptor, "CrossFileCompound").bytecode
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes("CrossFileCompound", bytes)
            .getMethod("execute").invoke(null) as Map<String, SanskritValue>
        assertEquals("अष्ट", values.getValue("LastResult").toDisplayText())
    }

    @Test fun `an import brings a procedure from the file it names`() {
        val increase = { by: String -> "वृद्धि + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "प्रथम + टाप् + अम् सङ्ख्या + अम् च $by च युज् + णिच् + लोट् + सिप् ॥\n" }
        val folder = kotlin.io.path.createTempDirectory("pvm-import").toFile()
        try {
            java.io.File(folder, "ganita.pvm").writeText(increase("एक + अम्"))
            java.io.File(folder, "uttara.pvm").writeText(increase("द्वि + औट्"))
            val call = "त्रि + शस् वृद्धि + टा डुकृञ् + उ + लोट् + सिप् ।\nफल + अम् मुद्र् + णिच् + लोट् + सिप् ।\n"
            fun run(source: String): List<ExecutionResult> =
                java.io.File(folder, "mukhya.pvm").apply { writeText(source) }.let { PaniniVM().evalFile(it) }
            assertTrue(run(call).any { it is ExecutionResult.Failure }, "two files define वृद्धि: ambiguous without an import")
            assertEquals("चत्वारि", (run("गणित + ङसिँ वृद्धि + अम् आङ् + णीञ् + लोट् + सिप् ।\n" + call).last() as ExecutionResult.Success).value)
            for (wrong in listOf("गणित + ङसिँ ह्रास + अम् आङ् + णीञ् + लोट् + सिप् ।\n", "कोश + ङसिँ वृद्धि + अम् आङ् + णीञ् + लोट् + सिप् ।\n")) {
                assertEquals("IMPORT_NOT_FOUND", (run(wrong + call).first() as ExecutionResult.Failure).diagnostic?.code)
            }
        } finally { folder.deleteRecursively() }
        assertEquals("IMPORT_NOT_FOUND", failure("गणित + ङसिँ वृद्धि + अम् आङ् + णीञ् + लोट् + सिप् ।\nएक + अम् मुद्र् + णिच् + लोट् + सिप् ।").diagnostic?.code)
        val module = { main: String -> PaniniModuleDescriptor("Imported", listOf(
            PaniniModuleSource("ganita.pvm", increase("एक + अम्"), isEntryPoint = false), PaniniModuleSource("mukhya.pvm", main))) }
        val bytes = BytecodeCompiler.compileModule(module("गणित + ङसिँ वृद्धि + अम् आङ् + णीञ् + लोट् + सिप् ।\nत्रि + शस् वृद्धि + टा डुकृञ् + उ + लोट् + सिप् ।\n"), "Imported").bytecode
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes("Imported", bytes)
            .getMethod("execute").invoke(null) as Map<String, SanskritValue>
        assertEquals("चत्वारि", values.getValue("LastResult").toDisplayText())
        val refused = runCatching { BytecodeCompiler.compileModule(module("गणित + ङसिँ ह्रास + अम् आङ् + णीञ् + लोट् + सिप् ।\n"), "NotImported") }
        assertTrue("IMPORT_NOT_FOUND" in refused.exceptionOrNull().toString() ||
            (refused.exceptionOrNull() as? dev.panini.execution.PvmSemanticException)?.diagnostic?.code == "IMPORT_NOT_FOUND", refused.toString())
    }

    @Test fun `a dvandva of procedures runs each on the same inputs`() {
        both(steps + "त्रि + शस् वृद्धि-द्विगुण + भ्याम् डुकृञ् + उ + लोट् + सिप् ।", "Dvandva", "[चत्वारि, षट्]")
    }

    @Test fun `a bahuvrihi names a procedure by its steps`() {
        both(steps + "उन्नति + सुँ वृद्धि-द्विगुण + सुँ प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "त्रि + शस् उन्नति + टा डुकृञ् + उ + लोट् + सिप् ।", "Bahuvrihi", "अष्ट")
    }

    private val measures = "हस्त + सुँ मान + सुँ असँ + लट् + तिप् ।\nअङ्गुल + सुँ मान + सुँ असँ + लट् + तिप् ।\n"

    @Test fun `quantities carry their measure and different measures are not joined`() {
        both(measures + "पञ्चन् + शस् हस्त + शस् द्वि + औट् हस्त + औट् च युज् + णिच् + लोट् + सिप् ।", "SameMeasure", "सप्त")
        assertEquals("UNIT_MISMATCH", failure(measures + seven +
            "पञ्चन् + शस् अङ्गुल + शस् दीर्घ + ङि स्था + णिच् + लोट् + सिप् ।\nदीर्घ + अम् द्वि + औट् हस्त + औट् च युज् + णिच् + लोट् + सिप् ।").diagnostic?.code)
    }

    @Test fun `the kosha's measures of time need no declaration and convert step by step`() {
        both("एक + अम् अहोरात्र + अम् काल + ङि स्था + णिच् + लोट् + सिप् ।\nकाल + अम् क्षण + ङि परि + णीञ् + लोट् + सिप् ।",
            "DayInKshanas", "षष्ट्यधिकत्रिशतम्")
        both("द्वि + औट् मास + औट् अवधि + ङि स्था + णिच् + लोट् + सिप् ।\nअवधि + अम् पक्ष + ङि परि + णीञ् + लोट् + सिप् ।",
            "MonthsInPakshas", "चत्वारि")
        assertEquals("UNIT_MISMATCH", failure("द्वि + औट् मास + औट् एक + अम् पक्ष + अम् च युज् + णिच् + लोट् + सिप् ।").diagnostic?.code)
    }

    @Test fun `measures are read inside branches and converted by a declared ratio`() {
        val ratio = measures + "हस्त + सुँ षष् + जस् अङ्गुल + जस् असँ + लट् + तिप् ।\n"
        both(ratio + "द्वि + औट् हस्त + औट् दीर्घ + ङि स्था + णिच् + लोट् + सिप् ।\nदीर्घ + अम् अङ्गुल + ङि परि + णीञ् + लोट् + सिप् ।",
            "ToSmaller", "द्वादश")
        both(ratio + "षष् + शस् अङ्गुल + शस् दीर्घ + ङि स्था + णिच् + लोट् + सिप् ।\nदीर्घ + अम् हस्त + ङि परि + णीञ् + लोट् + सिप् ।",
            "ToLarger", "एकम्")
        both(measures + seven + "यदि अङ्क + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि पञ्चन् + शस् हस्त + शस् द्वि + औट् हस्त + औट् च युज् + णिच् + लोट् + सिप् ।",
            "MeasureInBranch", "सप्त")
        assertEquals("UNIT_MISMATCH", failure(measures + seven +
            "यदि अङ्क + सुँ शून्य + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि पञ्चन् + शस् हस्त + शस् द्वि + औट् अङ्गुल + औट् च युज् + णिच् + लोट् + सिप् ।").diagnostic?.code)
        assertEquals("UNIT_CONVERSION", failure(measures + seven +
            "द्वि + औट् हस्त + औट् दीर्घ + ङि स्था + णिच् + लोट् + सिप् ।\nदीर्घ + अम् अङ्गुल + ङि परि + णीञ् + लोट् + सिप् ।").diagnostic?.code)
    }

    private val sets = "एक + सुँ द्वि + औ त्रि + जस् चतुर् + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
        "द्वि + औ चतुर् + जस् इति वर्जित + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"

    @Test fun `ऋते and अन्य take the members not in another list`() {
        both(sets + "राशि + अम् वर्जित + ङसिँ ऋते मुद्र् + णिच् + लोट् + सिप् ।", "SetExcept", "[एक, त्रि]")
        both(sets + "राशि + ङि यद् + जस् वर्जित + ङसिँ अन्य + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।", "SetOther", "[एक, त्रि]")
        both(sets + "राशि + ङि यद् + जस् वर्जित + ङि न असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।", "SetNotIn", "[एक, त्रि]")
        both(sets + "राशि + ङि यद् + जस् वर्जित + ङि असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।", "SetBoth", "[द्वि, चतुर्]")
    }

    private val two = seven + "त्रि + शस् भाग + ङि स्था + णिच् + लोट् + सिप् ।\n"

    @Test fun `तरप् chooses between two`() {
        both(two + "अङ्क-भाग + ओस् अधिक + तरप् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "Greater", "सप्तन्")
        both(two + "अङ्क-भाग + ओस् न्यून + तरप् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "Lesser", "त्रि")
        val more = runCatching { PaniniVM().evalScript(two + "अङ्क-भाग-अङ्क + सुप् अधिक + तरप् + अम् मुद्र् + णिच् + लोट् + सिप् ।") }
        assertEquals("COMPARATIVE_OF_TWO", ((more.exceptionOrNull() as? dev.panini.execution.PvmSemanticException)?.diagnostic?.code
            ?: failure(two + "अङ्क-भाग-अङ्क + सुप् अधिक + तरप् + अम् मुद्र् + णिच् + लोट् + सिप् ।").diagnostic?.code))
    }

    @Test fun `मा with लुङ् is checked after each sentence that names it`() {
        val rule = seven + "मा अङ्क + सुँ शून्य + ङसिँ न्यून + सुँ भू + लुङ् + तिप् ।\n"
        both(rule + "अङ्क + ङसिँ द्वि + औट् अप + णीञ् + लोट् + सिप् ।\nफल + अम् मुद्र् + णिच् + लोट् + सिप् ।", "Allowed", "पञ्च")
        assertEquals("PROHIBITED", failure(rule + "अङ्क + ङसिँ दशन् + शस् अप + णीञ् + लोट् + सिप् ।").diagnostic?.code)
    }

    @Test fun `वि + अति runs a procedure on every pair`() {
        val pairs = "मेलन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ॥\n" +
            "एक + सुँ द्वि + औ त्रि + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
            "राशि + अम् मेलन + टा वि + अति + डुकृञ् + लोट् + थास् ।"
        both(pairs, "Pairs", "[त्रीणि, चत्वारि, पञ्च]")
    }

    @Test fun `a conversion or a pairs sentence goes on with ततः`() {
        both("एक + अम् अहोरात्र + अम् काल + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "काल + अम् क्षण + ङि परि + णीञ् + लोट् + सिप् ततः द्वि + औट् च वि + भज् + णिच् + लोट् + सिप् ।", "ConvertThen", "अशीत्यधिकशतम्")
        val pairs = "मेलन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च युज् + णिच् + लोट् + सिप् ॥\n" +
            "एक + सुँ द्वि + औ त्रि + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
            "राशि + अम् मेलन + टा वि + अति + डुकृञ् + लोट् + थास् ततः गण् + णिच् + लोट् + सिप् ।"
        both(pairs, "PairsThen", "त्रीणि")
    }

    private val five = "एक + सुँ द्वि + औ त्रि + जस् चतुर् + जस् पञ्चन् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"

    @Test fun `धा divides a list into parts and शस् into groups`() {
        both(five + "सूची + अम् त्रि + धा वि + भज् + लोट् + सिप् ।", "Tridha", "[[एक, द्वि], [त्रि, चतुर्], [पञ्चन्]]")
        both(five + "सूची + अम् द्वि + धा वि + भज् + लोट् + सिप् ।", "Dvidha", "[[एक, द्वि, त्रि], [चतुर्, पञ्चन्]]")
        both(five + "सूची + अम् द्वि + शस् + सुँ वि + भज् + लोट् + सिप् ।", "Dvishah", "[[एक, द्वि], [त्रि, चतुर्], [पञ्चन्]]")
        both(five + "सूची + अम् त्रि + शस् + सुँ वि + भज् + लोट् + सिप् ।", "Trishah", "[[एक, द्वि, त्रि], [चतुर्, पञ्चन्]]")
        // The result is a list of lists: counted, and a member taken out, like any list.
        both(five + "सूची + अम् द्वि + शस् + सुँ वि + भज् + लोट् + सिप् ततः गण् + णिच् + लोट् + सिप् ।", "GroupsCounted", "त्रीणि")
        both(five + "सूची + अम् द्वि + शस् + सुँ वि + भज् + लोट् + सिप् ।\nफल + अम् वर्ग + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "वर्ग + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "GroupTaken", "[त्रि, चतुर्]")
        // धा is a division, not a count of repetitions: the action runs once.
        assertEquals("[[एक], [द्वि], [त्रि], [चतुर्], [पञ्चन्]]", interpreted(five + "सूची + अम् पञ्चन् + धा वि + भज् + लोट् + सिप् ।"))
        assertTrue(failure(five + "सूची + अम् षष् + धा वि + भज् + लोट् + सिप् ।").message.contains("cannot make 6 parts"))
        assertEquals("DIVISION_STATED_TWICE", failure(five + "सूची + अम् द्वि + धा त्रि + धा वि + भज् + लोट् + सिप् ।").diagnostic?.code)
    }

    private val range = "एक + ङसिँ पञ्चन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n"

    @Test fun `a declared range is read as its numbers by list operations`() {
        both(range + "सीमा + अम् गण् + णिच् + लोट् + सिप् ।", "RangeCounted", "पञ्च")
        both(range + "सीमा + ङस् सङ्ख्या + शस् युज् + णिच् + लोट् + सिप् ।", "RangeSummed", "पञ्चदश")
        both(range + "सीमा + अम् प्रति + क्रमुँ + णिच् + लोट् + सिप् ।", "RangeSorted", "[पञ्च, चत्वारि, त्रीणि, द्वे, एकम्]")
        both(range + "सीमा + अम् द्वि + शस् + सुँ वि + भज् + लोट् + सिप् ।", "RangeDivided", "[[एकम्, द्वे], [त्रीणि, चत्वारि], [पञ्च]]")
        both(range + "सीमा + ङसिँ द्वि + तीय + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "RangeMember", "द्वे")
        // Anything else keeps the range itself.
        both(range + "सीमा + अम् मुद्र् + णिच् + लोट् + सिप् ।", "RangePrinted", "एकतः पञ्चपर्यन्तम्")
    }

    @Test fun `a list of words is joined by sandhi as coordinated words are`() {
        val words = "राम + सुँ अवतार + सुँ इति पद + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n"
        both(words + "पद + अम् सम् + डुधाञ् + लोट् + सिप् ।", "WordsJoined", "रामावतार")
        both("राम + अम् अवतार + अम् च सम् + डुधाञ् + लोट् + सिप् ।", "CoordinatedJoined", "रामावतार")
        // Varṇas alone are still joined without sandhi (1.4.109).
        both("र् + सुँ आ + सुँ म् + सुँ अ + सुँ इति वर्ण + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\nवर्ण + अम् सम् + डुधाञ् + लोट् + सिप् ।", "VarnasJoined", "राम")
    }

    @Test fun `the standard library is imported like a project file`() {
        val program = "गणित + ङसिँ मध्यमान + अम् आङ् + णीञ् + लोट् + सिप् ।\n" +
            "चतुर् + शस् अष्टन् + शस् च मध्यमान + टा डुकृञ् + उ + लोट् + सिप् ।\n"
        assertEquals("षट्", interpreted(program))
        val bytes = BytecodeCompiler.compileModule(PaniniModuleDescriptor("Library", listOf(PaniniModuleSource("mukhya.pvm", program))), "Library").bytecode
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.PaniniClassLoader(javaClass.classLoader).loadFromBytes("Library", bytes)
            .getMethod("execute").invoke(null) as Map<String, SanskritValue>
        assertEquals("षट्", values.getValue("LastResult").toDisplayText())
        assertEquals("IMPORT_NOT_FOUND", failure("गणित + ङसिँ ह्रास + अम् आङ् + णीञ् + लोट् + सिप् ।\n").diagnostic?.code)
    }

    @Test fun `ईयसुन् chooses between two as तरप् does`() {
        both(two + "अङ्क-भाग + ओस् बहु + ईयसुन् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "Bhuyas", "सप्तन्")
        both(two + "अङ्क-भाग + ओस् अल्प + ईयसुन् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "Kaniyas", "त्रि")
    }

    @Test fun `a prohibition is checked inside a procedure and has its own code`() {
        val program = seven + "मा अङ्क + सुँ शून्य + ङसिँ न्यून + सुँ भू + लुङ् + तिप् ।\n" +
            "ह्रास + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "अङ्क + ङसिँ दशन् + शस् अप + णीञ् + लोट् + सिप् ॥\n" +
            "ह्रास + टा डुकृञ् + उ + लोट् + सिप् ।\n"
        assertEquals("PROHIBITED", failure(program).diagnostic?.code)
        val compiledFailure = runCatching { compiled(program, "ProhibitedInProcedure") }
        assertEquals("PROHIBITED", (compiledFailure.exceptionOrNull()?.cause as? CompiledPaniniExecutionException)?.diagnostic?.code,
            compiledFailure.exceptionOrNull()?.cause.toString())
    }

    @Test fun `pairs may give results of another kind`() {
        val pairs = "युगल + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च सम् + ग्रहँ + श्ना + लोट् + सिप् ॥\n" +
            "एक + सुँ द्वि + औ त्रि + जस् इति राशि + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।\n" +
            "राशि + अम् युगल + टा वि + अति + डुकृञ् + लोट् + थास् ।"
        both(pairs, "PairLists", "[[एक, द्वि], [एक, त्रि], [द्वि, त्रि]]")
    }

    @Test fun `the library sums two squares`() {
        assertEquals("पञ्चविंशतिः", interpreted("गणित + ङसिँ वर्गयोग + अम् आङ् + णीञ् + लोट् + सिप् ।\n" +
            "त्रि + शस् चतुर् + शस् च वर्गयोग + टा डुकृञ् + उ + लोट् + सिप् ।\n"))
    }
}
