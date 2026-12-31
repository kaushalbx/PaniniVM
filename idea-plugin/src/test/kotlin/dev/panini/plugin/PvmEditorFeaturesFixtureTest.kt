package dev.panini.plugin

import com.intellij.codeInsight.template.impl.TemplateSettings
import com.intellij.ide.fileTemplates.FileTemplateManager
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.navigation.NavigationItem
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.intellij.util.indexing.FindSymbolParameters
import dev.panini.execution.PvmScript
import dev.panini.plugin.run.PvmErrorLineFilter
import dev.panini.plugin.run.PvmLauncher
import dev.panini.plugin.run.PvmRunLineMarkerContributor
import dev.panini.plugin.run.PvmRunMode
import dev.panini.plugin.run.PvmTestReport
import java.io.File
import kotlin.io.path.createTempDirectory

class PvmEditorFeaturesFixtureTest : BasePlatformTestCase() {
    fun testAWarningCanBeSettledInTheCommentAboveItsSentence() {
        val source = "नौ + भिस् वस्त्र + जस् आङ् + नी + यक् + लोट् + झ ।"
        myFixture.configureByText(PvmFileType.INSTANCE, "<caret>$source")
        fun warnings() = myFixture.doHighlighting().filter { it.severity == HighlightSeverity.WARNING && "न निश्चितम्" in it.description.orEmpty() }
        assertEquals(1, warnings().size)
        val fix = myFixture.availableIntentions.first { it.text.startsWith("Suppress ") }
        myFixture.launchAction(fix)
        assertTrue(myFixture.file.text, myFixture.file.text.startsWith("# noinspection ") && myFixture.file.text.endsWith(source))
        assertEquals(0, warnings().size)
    }

    fun testAnErrorExplainsItsCode() {
        myFixture.configureByText(PvmFileType.INSTANCE, "<caret>राम + + ।")
        val error = myFixture.doHighlighting().first { it.severity == HighlightSeverity.ERROR }
        assertTrue(error.toolTip.orEmpty(), PvmErrorLinkHandler.PREFIX in error.toolTip.orEmpty())
        assertTrue(myFixture.availableIntentions.any { it.text.startsWith("Explain ") })
        val handler = PvmErrorLinkHandler()
        assertTrue("SYNTAX_ERROR" in handler.getDescription("SYNTAX_ERROR", myFixture.editor).orEmpty())
    }

    fun testAMissingProcedureCanBeDeclared() {
        for (domain in listOf(null, "गणित")) {
            val declared = PvmScript.parse(PvmCreateProcedureFix.declaration("गण+ल्युट्", domain))
            assertEquals(1, declared.size)
        }
    }

    fun testEveryTemplateGivesAProgramThatParses() {
        val templates = TemplateSettings.getInstance().templates.filter { it.groupName == "PaniniVM" }
        assertEquals(20, templates.size)
        for (template in templates) {
            val written = template.variables.fold(template.string) { text, variable -> text.replace("$${variable.name}$", variable.defaultValueString.trim('"')) }
                .replace("\$END$", "")
            val results = dev.panini.execution.PaniniVM().evalScript(
                "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nएक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\n".let {
                    if (template.key in setOf("list", "सूची")) "" else it } + written)
            assertTrue("${template.key}: $results", results.none { it is dev.panini.execution.ExecutionResult.Failure })
        }
        for (name in listOf("PVM Program", "PVM Procedure")) {
            val text = FileTemplateManager.getInstance(project).getInternalTemplate(name).text.replace("\${NAME}", "x")
            val results = dev.panini.execution.PaniniVM().evalScript(text)
            assertTrue("$name: $results", results.isNotEmpty() && results.none { it is dev.panini.execution.ExecutionResult.Failure })
        }
    }

    fun testLoopsAndCommentsFold() {
        val source = "# one\n# two\nयावत् अङ्क + सुँ दशन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ\n    अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\nइति ।\n"
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source)
        val folds = PvmFoldingBuilder().buildFoldRegions(file, myFixture.editor.document, false)
        assertEquals(setOf(0, source.indexOf("यावत्")), folds.map { it.range.startOffset }.toSet())
    }

    fun testGoToSymbolFindsAProcedureInEitherScript() {
        myFixture.addFileToProject("lib.pvm", "परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    शून्य + सुँ असँ + लट् + तिप् ॥\n")
        val scope = GlobalSearchScope.projectScope(project)
        val names = mutableListOf<String>()
        val contributor = PvmGotoSymbolContributor()
        contributor.processNames({ names += it; true }, scope, null)
        assertTrue("$names", names.containsAll(listOf("परीक्षण", "pariksana")))
        val found = mutableListOf<NavigationItem>()
        contributor.processElementsWithName("pariksana", { found += it; true }, FindSymbolParameters.wrap("pariksana", scope))
        assertEquals(1, found.size)
    }

    fun testOneConfigurationServesEveryRunOfAFile() {
        val file = myFixture.addFileToProject("run.pvm", "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ।").virtualFile
        val first = PvmLauncher.settings(project, file.path, PvmRunMode.VM)
        assertSame(first, PvmLauncher.settings(project, file.path, PvmRunMode.VM))
        assertNotSame(first, PvmLauncher.settings(project, file.path, PvmRunMode.COMPILED))
    }

    fun testChecksAreMarkedAndReportedOneByOne() {
        val place = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"
        fun check(number: String) = "अङ्क + सुँ $number + भिस् सम + सुँ भू + लिङ् + तिप् ।\n"
        val source = place + check("षष्") + check("पञ्चन्")
        val psi = myFixture.configureByText(PvmFileType.INSTANCE, source) as PvmFile
        assertEquals(setOf(place.length, place.length + check("षष्").length), PvmRunLineMarkerContributor.checkStarts(psi))
        val folder = createTempDirectory("pvm-report").toFile()
        try {
            File(folder, "p.pvm").writeText(source)
            File(folder, "plain.pvm").writeText(place)
            val sent = mutableListOf<String>()
            assertTrue(PvmTestReport.run(folder, { false }, send = sent::add))
            assertEquals(2, sent.count { "testStarted " in it })
            assertEquals(1, sent.count { "testFailed " in it })
            assertEquals(1, sent.count { "testSuiteStarted " in it })
            assertTrue(sent.any { it == "Coverage of p.pvm: 3 of 3 sentences ran." })
            File(folder, "p.pvm").writeText(place + "यदि अङ्क + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि\n    अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।\n" + check("पञ्चन्"))
            var covered = emptyList<dev.panini.plugin.run.PvmFileCoverage>()
            PvmTestReport.run(folder, { false }, { covered = it }) {}
            assertEquals("Coverage of p.pvm: 3 of 4 sentences ran. Not reached: line 3.", covered.single().summary())
        } finally { folder.deleteRecursively() }
    }

    fun testAnErrorLineInTheConsoleIsALink() {
        assertEquals(0..6 to 12, PvmErrorLineFilter.place("Line 12 Error: x"))
        assertNull(PvmErrorLineFilter.place("The Line 12"))
    }
}
