package dev.panini.plugin.edit

import com.intellij.openapi.ui.TestDialogManager
import com.intellij.openapi.ui.TestInputDialog
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import dev.panini.plugin.PvmFile
import dev.panini.plugin.PvmFileType
import dev.panini.plugin.PvmGotoDeclarationHandler
import dev.panini.plugin.PvmSutraElement
import dev.panini.plugin.PvmSutraLinks

class PvmEditActionsFixtureTest : BasePlatformTestCase() {
    private val place = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\n"
    private val print = "अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।"

    override fun tearDown() {
        try { TestDialogManager.setTestInputDialog(TestInputDialog.DEFAULT) } finally { super.tearDown() }
    }

    private fun open(text: String) = myFixture.configureByText(PvmFileType.INSTANCE, text) as PvmFile
    private fun answer(vararg texts: String) { val left = texts.toMutableList(); TestDialogManager.setTestInputDialog { left.removeAt(0) } }

    fun testVoiceIsOfferedAndUndoneAsOneStep() {
        open("राम + सुँ फ<caret>ल + अम् दा + लट् + तिप् ।")
        myFixture.launchAction(myFixture.findSingleIntention("Make this sentence passive"))
        myFixture.checkResult("राम + टा फल + सुँ दा + यक् + लट् + त ।")
        myFixture.launchAction(myFixture.findSingleIntention("Make this sentence active"))
        myFixture.checkResult("राम + सुँ फल + अम् दा + लट् + तिप् ।")
    }

    fun testFormsAndNeedsAreOfferedWhereTheyApply() {
        open("राम + सुँ फ<caret>ल + अम् दा + लट् + तिप् ।")
        assertSize(1, myFixture.filterAvailableIntentions("Change the form of this word"))
        assertEmpty(myFixture.filterAvailableIntentions("Add what this verb takes"))
        open("राम + सुँ फल + अम् द<caret>ा + लट् + तिप् ।")
        assertSize(1, myFixture.filterAvailableIntentions("Add what this verb takes"))
        open("# फ<caret>ल\n")
        assertEmpty(myFixture.filterAvailableIntentions("Change the form of this word"))
    }

    fun testAPurposeIsOfferedForACommand() {
        open("अङ्क + अम् एक + टा वृ<caret>धुँ + णिच् + लोट् + सिप् ।")
        assertSize(1, myFixture.filterAvailableIntentions("Say what this is for"))
        open("राम + सुँ फल + अम् द<caret>ा + लट् + तिप् ।")
        assertEmpty(myFixture.filterAvailableIntentions("Say what this is for"))
    }

    fun testTwoEvenNominativesAreSaidByTheCases() {
        val set = "पञ्चन् + शस् भाजक + ङि स्था + णिच् + लोट् + सिप् ।\nद्वि + औट् शेष + ङि स्था + णिच् + लोट् + सिप् ।\n"
        open(set + "भाजक + सुँ शे<caret>ष + सुँ भू + लोट् + तिप् ।")
        myFixture.doHighlighting()
        myFixture.launchAction(myFixture.findSingleIntention("Apply grammatical fix"))
        myFixture.checkResult(set + "शेष + अम् भाजक + ङि स्था + णिच् + लोट् + सिप् ।")
    }

    fun testExtractAndInline() {
        val file = open("$place<selection>$print</selection>\n")
        answer("दर्शन", "")
        PvmExtractProcedureHandler().invoke(project, myFixture.editor, file, null)
        val call = "दर्शन + टा कृ + लोट् + सिप् ।"
        val declared = "${place}दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    ${print.dropLast(1)}॥\n\n$call\n"
        assertEquals(declared, myFixture.editor.document.text)
        myFixture.editor.caretModel.moveToOffset(declared.lastIndexOf("दर्शन") + 1)
        PvmInlineProcedureHandler().inlineElement(project, myFixture.editor, file)
        myFixture.checkResult("$place$print\n")
    }

    fun testExtractWithAnInput() {
        val file = open("$place<selection>$print</selection>\n")
        answer("दर्शन", "अङ्क सङ्ख्या")
        PvmExtractProcedureHandler().invoke(project, myFixture.editor, file, null)
        myFixture.checkResult("${place}दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    अङ्क + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "    ${print.dropLast(1)}॥\n\nअङ्क + अम् दर्शन + टा कृ + लोट् + सिप् ।\n")
    }

    fun testRenameAValue() {
        val file = open("$place<caret>$print\n")
        val handler = PvmRenameValueHandler()
        assertEquals("अङ्क", handler.target(file, myFixture.caretOffset))
        answer("राशि")
        handler.invoke(project, myFixture.editor, file, null)
        myFixture.checkResult((place + print + "\n").replace("अङ्क", "राशि"))
        assertNull(handler.target(file, file.text.indexOf("मुद्र्")))
    }

    fun testImportNamesTheFileOfAProcedure() {
        myFixture.addFileToProject("ganita.pvm", "दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n    शून्य + सुँ असँ + लट् + तिप् ॥\n")
        open("दर्श<caret>न + टा कृ + लोट् + सिप् ।\n")
        answer("गणित")
        myFixture.launchAction(myFixture.findSingleIntention("Import this procedure"))
        myFixture.checkResult("गणित + ङसिँ दर्शन + अम् आङ् + णीञ् + लोट् + सिप् ।\nदर्शन + टा कृ + लोट् + सिप् ।\n")
        assertEmpty(myFixture.filterAvailableIntentions("Import this procedure"))
    }

    fun testASutraNumberInACommentLeadsToItsText() {
        val file = open("# by ६.१.७७ and 9.9.9\n$place")
        val offset = file.text.indexOf("६") + 2
        val target = PvmGotoDeclarationHandler().getGotoDeclarationTargets(file.findElementAt(offset), offset, myFixture.editor)?.single() as PvmSutraElement
        assertEquals("6.1.77", target.number)
        assertTrue(PvmSutraLinks.html("6.1.77")!!.contains("इको यणचि"))
        assertEquals(listOf("3.4.69"), PvmSutraLinks.all("3.4.69 लः, 1.2.3.4 and 0.3.0, 3.4.6999").map { it.second })
    }
}
