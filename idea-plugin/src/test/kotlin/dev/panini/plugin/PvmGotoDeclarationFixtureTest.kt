package dev.panini.plugin

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.intellij.psi.PsiPolyVariantReference
import com.intellij.psi.PsiNamedElement
import com.intellij.psi.search.searches.ReferencesSearch
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.search.LocalSearchScope
import com.intellij.util.indexing.FileBasedIndex
import com.intellij.lang.annotation.HighlightSeverity
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.psi.codeStyle.CodeStyleManager
import com.intellij.psi.PsiDocumentManager
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNotNull
import kotlin.test.assertNotSame
import kotlin.test.assertSame
import kotlin.test.assertNull
import kotlin.test.assertTrue

class PvmGotoDeclarationFixtureTest : BasePlatformTestCase() {

    fun testCanonicalDocumentCacheInvalidatesOnlyForItsOwnSourceFile() {
        val file = myFixture.addFileToProject(
            "cache-target.pvm",
            "राम + सुँ फल + अम् मुद्र् + णिच् + लोट् + सिप् ।",
        ) as PvmFile
        val unrelated = myFixture.addFileToProject(
            "cache-unrelated.pvm",
            "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ।",
        ) as PvmFile
        val original = requireNotNull(file.canonicalDocument())

        WriteCommandAction.runWriteCommandAction(project) {
            unrelated.viewProvider.document!!.insertString(0, "# अन्यः\n")
            PsiDocumentManager.getInstance(project).commitDocument(unrelated.viewProvider.document!!)
        }
        assertSame(original, file.canonicalDocument())

        WriteCommandAction.runWriteCommandAction(project) {
            file.viewProvider.document!!.insertString(0, "# स्वकीयः\n")
            PsiDocumentManager.getInstance(project).commitDocument(file.viewProvider.document!!)
        }
        assertNotSame(original, file.canonicalDocument())
    }

    fun testCanonicalGrammarAnalysisIsSharedAndSourceStampInvalidated() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            "राम + सुँ फल + अम् मुद्र् + णिच् + लोट् + सिप् ।",
        ) as PvmFile
        val original = file.canonicalGrammarAnalyses()
        assertEquals(1, original.size)
        assertSame(original, file.canonicalGrammarAnalyses())

        val document = requireNotNull(file.viewProvider.document)
        WriteCommandAction.runWriteCommandAction(project) {
            document.insertString(0, "देव + सुँ फल + अम् मुद्र् + णिच् + लोट् + सिप् ।\n")
        }
        PsiDocumentManager.getInstance(project).commitDocument(document)

        val updated = file.canonicalGrammarAnalyses()
        assertNotSame(original, updated)
        assertEquals(2, updated.size)
    }

    fun testIndexedFilesShareOneInvalidatingCanonicalPrakriyaRegistry() {
        val declaration = myFixture.addFileToProject(
            "registry-declaration.pvm",
            """
            योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            वाम + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile
        val caller = myFixture.addFileToProject(
            "registry-caller.pvm",
            "द्वि + औट् योजन + टा कृ + लोट् + सिप् ।",
        ) as PvmFile
        val unrelated = myFixture.addFileToProject("registry-unrelated.txt", "plain text")

        val shared = PvmProjectFileIndex.registry(declaration)
        assertSame(shared, PvmProjectFileIndex.registry(caller))

        WriteCommandAction.runWriteCommandAction(project) {
            unrelated.viewProvider.document!!.insertString(0, "changed ")
            PsiDocumentManager.getInstance(project).commitDocument(unrelated.viewProvider.document!!)
        }
        assertSame(shared, PvmProjectFileIndex.registry(caller))

        WriteCommandAction.runWriteCommandAction(project) {
            declaration.viewProvider.document!!.insertString(0, "# परिवर्तनम्\n")
            PsiDocumentManager.getInstance(project).commitDocument(declaration.viewProvider.document!!)
        }
        assertNotSame(shared, PvmProjectFileIndex.registry(caller))
    }

    fun testResolvedCallBindingsIgnoreUnrelatedLanguageEditsAndTrackPvmChanges() {
        val declaration = myFixture.addFileToProject(
            "binding-declaration.pvm",
            """
            योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            वाम + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile
        val caller = myFixture.addFileToProject(
            "binding-caller.pvm",
            "द्वि + औट् योजन + टा कृ + लोट् + सिप् ।",
        ) as PvmFile
        val unrelated = myFixture.addFileToProject("binding-unrelated.txt", "plain text")
        val argument = com.intellij.psi.util.PsiTreeUtil.findChildrenOfType(
            caller,
            PvmInvocationArgumentPsi::class.java,
        ).single { it.resolvedPrakriyaArgument()?.parameter?.nameStem == "वाम" }
        val original = requireNotNull(argument.resolvedPrakriyaArgument())

        WriteCommandAction.runWriteCommandAction(project) {
            unrelated.viewProvider.document!!.insertString(0, "changed ")
            PsiDocumentManager.getInstance(project).commitDocument(unrelated.viewProvider.document!!)
        }
        assertSame(original, argument.resolvedPrakriyaArgument())

        WriteCommandAction.runWriteCommandAction(project) {
            declaration.viewProvider.document!!.insertString(0, "# परिवर्तनम्\n")
            PsiDocumentManager.getInstance(project).commitDocument(declaration.viewProvider.document!!)
        }
        assertNotSame(original, argument.resolvedPrakriyaArgument())
    }

    fun testParameterRenameUpdatesDeclarationBodyAndNamedSlotsButNotPositionalValues() {
        val library = myFixture.addFileToProject(
            "rename-library.pvm",
            """
            व्यवकलन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            परिणाम + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            वाम + अम् दक्षिण + अम् च वि + युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile
        val namedCall = myFixture.addFileToProject(
            "rename-named.pvm",
            "दक्षिण + ङि द्वि + औट् वाम + ङि पञ्चन् + शस् व्यवकलन + टा कृ + लोट् + सिप् ।",
        ) as PvmFile
        val positionalCall = myFixture.addFileToProject(
            "rename-positional.pvm",
            "पञ्चन् + शस् द्वि + औट् च व्यवकलन + टा कृ + लोट् + सिप् ।",
        ) as PvmFile
        val parameter = com.intellij.psi.util.PsiTreeUtil.findChildrenOfType(
            library,
            PvmPrakriyaParameterPsi::class.java,
        ).single { it.name == "वाम" }

        assertFailsWith<com.intellij.util.IncorrectOperationException> {
            WriteCommandAction.runWriteCommandAction(project) { parameter.setName("दक्षिण") }
        }

        myFixture.renameElement(parameter, "पूर्व")

        assertTrue(library.text.contains("पूर्व + सुँ नाम मान"))
        assertTrue(library.text.contains("पूर्व + अम् दक्षिण + अम्"))
        assertTrue(namedCall.text.contains("पूर्व + ङि पञ्चन् + शस्"))
        assertEquals(
            "पञ्चन् + शस् द्वि + औट् च व्यवकलन + टा कृ + लोट् + सिप् ।",
            positionalCall.text,
        )
        assertNotNull(library.canonicalDocument())
        assertNotNull(namedCall.canonicalDocument())
        assertNotNull(positionalCall.canonicalDocument())
    }

    fun testRenameChangesOnlyLexicalRootAndKeepsCanonicalGrammar() {
        val library = myFixture.addFileToProject(
            "library.pvm",
            """
            गणित + ङस् युज् + णिच् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् द्वि + औट् च मुद्र् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile
        val main = myFixture.configureByText(
            "main.pvm",
            "पञ्चन् + शस् द्वि + औट् च गणित + ङस् युज् + णिच् + ल्युट् + टा ततः " +
                "गणित + ङस् युज् + णिच् + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।",
        ) as PvmFile
        val declarationOffset = requireNotNull(library.canonicalDocument())
            .prakriyaNameSpans.values.single().start
        val declaration = generateSequence(requireNotNull(library.findElementAt(declarationOffset))) { it.parent }
            .filterIsInstance<PvmPsiElement>()
            .single { it.node.elementType == PvmTokenTypes.PRAKRIYA_HEADER }

        myFixture.renameElement(declaration, "गम्")

        assertTrue(library.text.contains("गम् + णिच् + ल्युट् + सुँ"))
        assertTrue(!library.text.contains("युज् + णिच् + ल्युट् + सुँ"))
        assertEquals(2, Regex("गम् \\+ णिच् \\+ ल्युट् \\+ टा").findAll(main.text).count())
        assertNotNull(library.canonicalDocument())
        assertNotNull(main.canonicalDocument())

        val renamedOffset = library.text.indexOf("गम्")
        val renamed = generateSequence(requireNotNull(library.findElementAt(renamedOffset))) { it.parent }
            .filterIsInstance<PvmPsiElement>()
            .single { it.node.elementType == PvmTokenTypes.PRAKRIYA_HEADER }
        assertFailsWith<com.intellij.util.IncorrectOperationException> {
            WriteCommandAction.runWriteCommandAction(project) { renamed.setName("गम् + ल्युट्") }
        }
    }

    fun testFormatterNormalizesSeparatorsWithoutChangingGrammar() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            "पञ्चन्+शस् मुद्र्+णिच्+लोट्+सिप् । द्वि+औट् वद्+लोट्+सिप् ।",
        )
        val beforeKinds = requireNotNull((file as PvmFile).canonicalDocument()).items.map { it::class }

        WriteCommandAction.runWriteCommandAction(project) {
            CodeStyleManager.getInstance(project).reformat(file)
        }

        assertEquals(
            "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् । द्वि + औट् वद् + लोट् + सिप् ।",
            file.text,
        )
        val canonical = requireNotNull(file.canonicalDocument())
        assertEquals(beforeKinds, canonical.items.map { it::class })
    }

    fun testPersistentPrakriyaIndexStoresCanonicalIdentityAndDomain() {
        val library = myFixture.addFileToProject(
            "library.pvm",
            """
            गणित + सुँ इति अधिकार + सुँ असँ + लट् + तिप् ।
            गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        val unrelated = myFixture.addFileToProject(
            "unrelated.pvm",
            "मुद्र् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥",
        )
        val plain = myFixture.addFileToProject(
            "plain.pvm",
            "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ।",
        )
        val anchor = myFixture.configureByText(
            "main.pvm",
            "पञ्चन् + शस् द्वि + औट् च गणित + ङस् गण + ल्युट् + टा कृ + लोट् + सिप् ।",
        ) as PvmFile

        val files = FileBasedIndex.getInstance().getContainingFiles(
            PvmPrakriyaIndex.NAME,
            PvmPrakriyaIndex.key("गण + ल्युट्", "गणित"),
            GlobalSearchScope.projectScope(project),
        )

        assertTrue(requireNotNull(library.virtualFile) in files)
        assertTrue(requireNotNull(unrelated.virtualFile) !in files)
        val declarationFiles = FileBasedIndex.getInstance().getContainingFiles(
            PvmPrakriyaIndex.NAME,
            PvmPrakriyaIndex.ALL_DECLARATIONS,
            GlobalSearchScope.projectScope(project),
        )
        assertTrue(requireNotNull(library.virtualFile) in declarationFiles)
        assertTrue(requireNotNull(unrelated.virtualFile) in declarationFiles)
        assertTrue(requireNotNull(plain.virtualFile) !in declarationFiles)
        assertTrue("गण + ल्युट्" in PvmProjectFileIndex.knownOperationStems(anchor))
        assertEquals(
            listOf("library.pvm"),
            PvmProjectFileIndex.documentsForIdentity(anchor, "गण + ल्युट्" to "गणित")
                .filter { (file, document) ->
                    document.items.filterIsInstance<dev.panini.vyakaranam.ast.Prakriya>().any {
                        it.nameIdentity == "गण + ल्युट्"
                    } && file != anchor
                }
                .map { it.first.name },
        )
        assertEquals(
            setOf("library.pvm", "unrelated.pvm"),
            PvmProjectFileIndex.declarationDocuments(anchor).mapTo(mutableSetOf()) { it.first.name },
        )
    }

    fun testIncompleteTailPreservesCanonicalPrefixPsi() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            """
            गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            राम +
            """.trimIndent(),
        ) as PvmFile

        assertNull(file.canonicalDocument())
        val topLevelTypes = file.children.map { it.node.elementType }
        assertTrue(PvmTokenTypes.PRAKRIYA_DECLARATION in topLevelTypes)
        assertTrue(PvmTokenTypes.UTTERANCE in topLevelTypes)

        val declaration = file.children.single {
            it.node.elementType == PvmTokenTypes.PRAKRIYA_DECLARATION
        }
        val header = declaration.children.single {
            it.node.elementType == PvmTokenTypes.PRAKRIYA_HEADER
        }
        assertTrue(header.children.any { it.node.elementType == PvmTokenTypes.PRAKRIYA_NAME })

        val recovery = file.children.single { it.node.elementType == PvmTokenTypes.UTTERANCE }
        assertTrue(recovery.text.contains("राम +"))
        val breadcrumbs = PvmBreadcrumbsProvider()
        assertTrue(breadcrumbs.acceptElement(recovery))
        assertTrue(breadcrumbs.getElementInfo(recovery).startsWith("अपूर्णम् "))
    }

    fun testBreadcrumbsUseCanonicalDeclarationAndPadaStructure() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            """
            गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        val provider = PvmBreadcrumbsProvider()
        val declaration = file.children.single {
            it.node.elementType == PvmTokenTypes.PRAKRIYA_DECLARATION
        }
        val header = declaration.children.single {
            it.node.elementType == PvmTokenTypes.PRAKRIYA_HEADER
        }
        val name = header.children.single { it.node.elementType == PvmTokenTypes.PRAKRIYA_NAME }
        val statement = declaration.children.single {
            it.node.elementType == PvmTokenTypes.PRAKRIYA_STATEMENT
        }
        val invocation = statement.children.single { it.node.elementType == PvmTokenTypes.INVOCATION }
        val subanta = com.intellij.psi.util.PsiTreeUtil.findChildOfType(
            invocation,
            PvmSubantaPsi::class.java,
        )!!
        val tinganta = com.intellij.psi.util.PsiTreeUtil.findChildOfType(
            invocation,
            PvmTingantaPsi::class.java,
        )!!

        assertTrue(provider.acceptElement(declaration))
        assertEquals("प्रक्रिया गण + ल्युट्", provider.getElementInfo(declaration))
        assertEquals("शीर्षकम् गण + ल्युट्", provider.getElementInfo(header))
        assertEquals("गण + ल्युट्", provider.getElementInfo(name))
        assertTrue(provider.getElementInfo(invocation).startsWith("क्रिया पञ्चन् + शस्"))
        assertTrue(provider.getElementInfo(subanta).startsWith("कर्मन् पञ्चन् + शस्"))
        assertTrue(provider.getElementInfo(tinganta).startsWith("क्रिया युज् + णिच्"))
    }

    fun testParameterInfoUsesCanonicalProjectPrakriyaSignature() {
        val library = myFixture.addFileToProject(
            "library.pvm",
            """
            योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            दक्षिण + सुँ नाम मान + सुँ शब्द + सुँ असँ + लट् + तिप् ।
            परिणाम + सुँ सूची + सुँ असँ + लट् + तिप् ।
            वाम + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile
        val file = myFixture.configureByText(
            "main.pvm",
            "<caret>द्वि + औट् राम + अम् च योजन + टा कृ + लोट् + सिप् ।",
        ) as PvmFile
        val handler = PvmParameterInfoHandler()

        val declarationParameters = com.intellij.psi.util.PsiTreeUtil.findChildrenOfType(
            library,
            PvmPrakriyaParameterPsi::class.java,
        )
        assertEquals(2, declarationParameters.size)

        val signatures = handler.signaturesAt(file, myFixture.editor.caretModel.offset)

        assertEquals(1, signatures.size)
        assertEquals(
            "वाम: सङ्ख्या, दक्षिण: शब्द → सूची",
            handler.renderSignature(signatures.single()),
        )
        assertEquals(0, handler.activeParameterAt(file, file.text.indexOf("द्वि")))
        assertEquals(1, handler.activeParameterAt(file, file.text.indexOf("राम")))
        assertNull(handler.activeParameterAt(file, file.text.indexOf("योजन")))
        assertEquals(1, handler.signaturesAt(file, file.text.indexOf("राम")).size)

        val argumentPsi = com.intellij.psi.util.PsiTreeUtil.findChildrenOfType(
            file,
            PvmInvocationArgumentPsi::class.java,
        )
        val resolvedArguments = argumentPsi.mapNotNull { it.resolvedPrakriyaArgument() }
        assertEquals(listOf("वाम", "दक्षिण"), resolvedArguments.mapNotNull { it.parameter?.nameStem })
        val firstResolvedPsi = argumentPsi.first { it.resolvedPrakriyaArgument()?.parameter?.nameStem == "वाम" }
        val documentation = PvmDocumentationProvider().generateDoc(firstResolvedPsi, firstResolvedPsi)
        assertTrue(documentation?.contains("प्रक्रिया-मानम्: वाम") == true)
        assertTrue(documentation?.contains("सङ्ख्या") == true)
        val parameterTarget = firstResolvedPsi.references.single().resolve()
        assertTrue(parameterTarget is PvmPrakriyaParameterPsi)
        assertEquals("वाम + सुँ", parameterTarget?.text?.trim())
        assertEquals("वाम", (parameterTarget as PvmPrakriyaParameterPsi).name)
        assertEquals(
            dev.panini.execution.PrakriyaValueType.SANKHYA,
            parameterTarget.canonicalParameter()?.type,
        )
        val parameterDocumentation = requireNotNull(
            PvmDocumentationProvider().generateDoc(parameterTarget, parameterTarget),
        )
        assertTrue(parameterDocumentation.contains("प्रक्रिया-मानस्थानम्: वाम"))
        assertTrue(parameterDocumentation.contains("प्रकारः:</b> सङ्ख्या"))
        assertTrue(parameterDocumentation.contains("प्रक्रिया:</b> योजन"))
        assertEquals(
            "वाम: सङ्ख्या",
            PvmStructureViewElement(parameterTarget).presentableText,
        )
        val breadcrumbs = PvmBreadcrumbsProvider()
        assertEquals("मानस्थानम् वाम: सङ्ख्या", breadcrumbs.getElementInfo(parameterTarget))
        val argumentStructureLabel = PvmStructureViewElement(firstResolvedPsi).presentableText.orEmpty()
        assertTrue(argumentStructureLabel.startsWith("वाम = "))
        assertTrue(argumentStructureLabel.contains("द्वि"))
        assertTrue(breadcrumbs.getElementInfo(firstResolvedPsi).startsWith("मानम् वाम = "))
        assertTrue(myFixture.getReferenceAtCaretPositionWithAssertion().isReferenceTo(parameterTarget))
        val findUsages = PvmFindUsagesProvider()
        assertTrue(findUsages.canFindUsagesFor(parameterTarget))
        assertEquals("prakriyā parameter", findUsages.getType(parameterTarget))
        assertEquals("वाम", findUsages.getDescriptiveName(parameterTarget))
        val parameterUsages = ReferencesSearch.search(
            parameterTarget,
            LocalSearchScope(file),
            false,
        ).findAll()
        assertEquals(1, parameterUsages.size)
        assertTrue(parameterUsages.single().element.text.contains("द्वि"))

        val bodyUse = com.intellij.psi.util.PsiTreeUtil.findChildrenOfType(
            library,
            PvmInvocationArgumentPsi::class.java,
        ).single { it.resolvedBodyParameter()?.nameStem == "वाम" }
        assertTrue(bodyUse.references.single().isReferenceTo(parameterTarget))
        assertEquals(parameterTarget, bodyUse.references.single().resolve())
        val bodyDocumentation = PvmDocumentationProvider().generateDoc(bodyUse, bodyUse)
        assertTrue(bodyDocumentation?.contains("प्रक्रिया-मान-सन्दर्भः: वाम") == true)
        assertTrue(bodyDocumentation?.contains("सङ्ख्या") == true)
        assertEquals("वाम · सन्दर्भः", PvmStructureViewElement(bodyUse).presentableText)
        assertEquals("सन्दर्भः वाम", breadcrumbs.getElementInfo(bodyUse))

        val projectUsages = ReferencesSearch.search(
            parameterTarget,
            GlobalSearchScope.projectScope(project),
            false,
        ).findAll()
        assertEquals(2, projectUsages.size)
        assertTrue(projectUsages.any { it.element.containingFile == library })
        assertTrue(projectUsages.any { it.element.containingFile == file })
    }

    fun testPrakriyaNameOwnershipAndUseScopeFollowCanonicalVisibility() {
        val publicFile = myFixture.addFileToProject(
            "public.pvm",
            """
            गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile
        val internalFile = myFixture.configureByText(
            "internal.pvm",
            """
            गणित + ङस् गम् + ल्युट् + सुँ नाम अन्तरङ्ग + टाप् + सुँ प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile

        fun declarationHeader(file: PvmFile): PvmPsiElement {
            val declaration = file.children.single {
                it.node.elementType == PvmTokenTypes.PRAKRIYA_DECLARATION
            }
            return declaration.children.single {
                it.node.elementType == PvmTokenTypes.PRAKRIYA_HEADER
            } as PvmPsiElement
        }

        val publicHeader = declarationHeader(publicFile)
        val internalHeader = declarationHeader(internalFile)
        val publicName = requireNotNull(publicHeader.nameIdentifier)
        val internalName = requireNotNull(internalHeader.nameIdentifier)

        assertEquals(PvmTokenTypes.PRAKRIYA_NAME, publicName.node.elementType)
        assertEquals("गण + ल्युट् + सुँ", publicName.text.trim())
        assertEquals(PvmTokenTypes.PRAKRIYA_NAME, internalName.node.elementType)
        assertEquals("गम् + ल्युट् + सुँ", internalName.text.trim())

        assertTrue(publicHeader.useScope is GlobalSearchScope)
        assertTrue(publicHeader.useScope.contains(requireNotNull(publicFile.virtualFile)))
        assertTrue(publicHeader.useScope.contains(requireNotNull(internalFile.virtualFile)))
        assertTrue(internalHeader.useScope is LocalSearchScope)
        assertTrue(internalHeader.useScope.contains(requireNotNull(internalFile.virtualFile)))
        assertTrue(!internalHeader.useScope.contains(requireNotNull(publicFile.virtualFile)))
    }

    fun testPsiProjectsCanonicalTopLevelAndPrakriyaBodyStructure() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            """
            गणित + सुँ इति अधिकार + सुँ असँ + लट् + तिप् ।
            युज् + णिच् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            प्रथम + अम् द्वितीय + टा युज् + णिच् + लोट् + सिप् ॥
            एक + ङसिँ दशन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
            त्रि + शस् सम् + ग्रहँ + श्ना + लोट् + सिप् ।
            """.trimIndent(),
        )

        val topLevelTypes = file.children.map { it.node.elementType }
        assertTrue(PvmTokenTypes.SCOPE_DECLARATION in topLevelTypes)
        assertTrue(PvmTokenTypes.PRAKRIYA_DECLARATION in topLevelTypes)
        assertTrue(PvmTokenTypes.RANGE_DECLARATION in topLevelTypes)
        assertTrue(PvmTokenTypes.UKTI in topLevelTypes)
        val range = file.children.single { it.node.elementType == PvmTokenTypes.RANGE_DECLARATION }
        assertTrue(range is PvmRangeDeclarationPsi)
        val canonicalRange = requireNotNull((range as PvmRangeDeclarationPsi).canonicalDeclaration())
        assertEquals("एक+ङसिँदशन्+शस्परि+अन्त+अम्", canonicalRange.boundary.sourceText)
        assertEquals("सीमा+सुँ", canonicalRange.marker.sourceText)
        val ukti = file.children.single { it.node.elementType == PvmTokenTypes.UKTI }
        assertTrue(ukti is PvmUktiPsi)
        val canonicalUkti = requireNotNull((ukti as PvmUktiPsi).canonicalUkti())
        assertEquals("त्रि+शस्सम्+ग्रहँ+श्ना+लोट्+सिप्", canonicalUkti.sourceText)
        assertEquals(1, canonicalUkti.grammaticalVakyas().size)

        val prakriya = file.children.single { it.node.elementType == PvmTokenTypes.PRAKRIYA_DECLARATION }
        val header = prakriya.children.single { it.node.elementType == PvmTokenTypes.PRAKRIYA_HEADER }
        val name = header.children.single { it.node.elementType == PvmTokenTypes.PRAKRIYA_NAME }
        assertTrue(name.text.contains("युज्"))

        val statement = prakriya.children.single { it.node.elementType == PvmTokenTypes.PRAKRIYA_STATEMENT }
        val invocation = statement.children.single { it.node.elementType == PvmTokenTypes.INVOCATION }
        val grammaticalNodes = com.intellij.psi.util.PsiTreeUtil.collectElements(invocation) {
            it.node.elementType == PvmTokenTypes.SUBANTA || it.node.elementType == PvmTokenTypes.TINGANTA
        }.toList()
        assertEquals(2, grammaticalNodes.count { it.node.elementType == PvmTokenTypes.SUBANTA })
        assertEquals(1, grammaticalNodes.count { it.node.elementType == PvmTokenTypes.TINGANTA })
        assertEquals("युज् + णिच् + लोट् + सिप्", grammaticalNodes.last().text.trim())

        val statementStructure = PvmStructureViewElement(statement)
        val invocationStructure = statementStructure.children.single() as PvmStructureViewElement
        assertEquals(PvmTokenTypes.INVOCATION, (invocationStructure.value as com.intellij.psi.PsiElement).node.elementType)
        assertEquals(3, invocationStructure.children.size)

        val scope = file.children.single { it.node.elementType == PvmTokenTypes.SCOPE_DECLARATION }
        val domain = scope.children.single { it.node.elementType == PvmTokenTypes.SCOPE_DOMAIN }
        assertEquals("गणित + सुँ", domain.text.trim())
        assertNotNull((file as PvmFile).canonicalItemAt(prakriya.textRange.startOffset))
    }

    fun testCanonicalPrakriyaReferenceResolvesThroughPsiReferenceApi() {
        myFixture.addFileToProject(
            "library.pvm",
            """
            गणित + सुँ इति अधिकार + सुँ असँ + लट् + तिप् ।
            युज् + णिच् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            प्रथम + अम् द्वितीय + टा युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        myFixture.configureByText(
            PvmFileType.INSTANCE,
            "पञ्चन् + शस् द्वि + औट् च गणित + ङस् <caret>युज् + णिच् + ल्युट् + टा ततः गणित + ङस् युज् + णिच् + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।",
        )

        val caretOffset = myFixture.editor.caretModel.offset
        val leaf = requireNotNull(myFixture.file.findElementAt(caretOffset))
        assertEquals(PvmTokenTypes.DHATU, leaf.node.elementType)
        assertEquals(PvmLanguage.INSTANCE, leaf.language)
        val current = myFixture.file as PvmFile
        val documents = PvmProjectFileIndex.documents(current)
        val knownNames = documents.flatMapTo(mutableSetOf()) { (_, document) ->
            document.items.filterIsInstance<dev.panini.vyakaranam.ast.Prakriya>()
                .map(dev.panini.vyakaranam.ast.Prakriya::nameIdentity)
        }
        val canonicalIdentity = requireNotNull(PvmSymbolResolver.prakriyaReferenceIdentityAt(
            requireNotNull(current.canonicalDocument()), caretOffset, knownNames,
        )) { "Canonical resolver did not recognize '$knownNames' at $caretOffset" }
        assertEquals("युज् + णिच् + ल्युट्" to "गणित", canonicalIdentity)
        val reference = myFixture.getReferenceAtCaretPositionWithAssertion()
        val targets = (reference as PsiPolyVariantReference).multiResolve(false).mapNotNull { it.element }
        val target = targets.singleOrNull { it.containingFile.name == "library.pvm" }
            ?: error("Resolved targets: ${targets.map { it.containingFile.name to it.text }}")
        assertEquals("library.pvm", target.containingFile.name)
        assertEquals("युज्", (target as PsiNamedElement).name)
    }

    fun testNonOperationTokenInPipelineIsNotAPrakriyaReference() {
        myFixture.addFileToProject(
            "library.pvm",
            "युज् + णिच् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nप्रथम + अम् द्वितीय + टा युज् + णिच् + लोट् + सिप् ॥",
        )
        myFixture.configureByText(
            PvmFileType.INSTANCE,
            "पञ्चन् + शस् द्वि + औट् च युज् + <caret>ल्युट् + टा ततः युज् + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।",
        )

        assertNull(myFixture.file.findReferenceAt(myFixture.editor.caretModel.offset))
    }

    fun testFindUsagesUsesCanonicalPrakriyaIdentityAndPsiReferences() {
        val library = myFixture.addFileToProject(
            "library.pvm",
            """
            गणित + सुँ इति अधिकार + सुँ असँ + लट् + तिप् ।
            युज् + णिच् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            प्रथम + अम् द्वितीय + टा युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        ) as PvmFile
        val main = myFixture.addFileToProject(
            "main.pvm",
            "पञ्चन् + शस् द्वि + औट् च गणित + ङस् युज् + णिच् + ल्युट् + टा ततः गणित + ङस् युज् + णिच् + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।",
        ) as PvmFile
        myFixture.configureFromExistingVirtualFile(requireNotNull(main.virtualFile))

        val declarationOffset = requireNotNull(library.canonicalDocument())
            .prakriyaNameSpans.values.single().start
        val declarationLeaf = requireNotNull(library.findElementAt(declarationOffset))
        val declaration = generateSequence(declarationLeaf) { it.parent }
            .filterIsInstance<PvmPsiElement>()
            .single { it.node.elementType == PvmTokenTypes.PRAKRIYA_HEADER }
        val provider = PvmFindUsagesProvider()
        assertTrue(provider.canFindUsagesFor(declaration))
        assertEquals("prakriyā declaration", provider.getType(declaration))
        assertEquals("गणित / युज् + णिच् + ल्युट्", provider.getDescriptiveName(declaration))

        val usages = ReferencesSearch.search(declaration, LocalSearchScope(main), false).findAll()
        assertEquals(2, usages.size)
        assertTrue(usages.all { it.element.containingFile == myFixture.file })
    }

    fun testCanonicalDiagnosticWarningRangeAndQuickFixReachEditor() {
        myFixture.configureByText(
            PvmFileType.INSTANCE,
            "<caret>पञ्च + शस् दश + शस् च मुद्र् + लोट् + सिप् ।",
        )

        val warnings = myFixture.doHighlighting().filter {
            it.severity == HighlightSeverity.ERROR &&
                it.description?.contains("canonical numeral stem") == true
        }
        assertEquals(2, warnings.size)
        assertEquals(setOf("पञ्च", "दश"), warnings.map {
            myFixture.file.text.substring(it.startOffset, it.endOffset)
        }.toSet())

        val fix = requireNotNull(myFixture.findSingleIntention("Apply grammatical fix: 'पञ्चन्'"))
        myFixture.launchAction(fix)
        assertTrue(myFixture.file.text.startsWith("पञ्चन् + शस्"))
        assertTrue(myFixture.doHighlighting().none {
            it.description?.contains("canonical numeral stem 'पञ्चन्'") == true
        })
    }

    fun testCanonicalKriyaFrameDiagnosticUsesParticipantSpan() {
        val source = "देव + भ्याम् मुद्र् + णिच् + लोट् + सिप् ।"
        myFixture.configureByText(PvmFileType.INSTANCE, source)

        val warning = myFixture.doHighlighting().single {
            it.severity == HighlightSeverity.WARNING &&
                it.description?.contains("सम्बन्धः सन्दर्भेण न निर्धारितः") == true
        }
        assertEquals("देव + भ्याम्", source.substring(warning.startOffset, warning.endOffset))
    }

    fun testQuickDocumentationShowsResolvedKarakaKriyaAndSutraEvidence() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            "राम + सुँ फल + अम् मुद्र् + णिच् + लोट् + सिप् ।",
        )
        val phala = com.intellij.psi.util.PsiTreeUtil.findChildrenOfType(file, PvmSubantaPsi::class.java)
            .single { it.canonicalPada()?.sourceText == "फल+अम्" }

        val documentation = requireNotNull(PvmDocumentationProvider().generateDoc(phala, phala))
        assertTrue(documentation.contains("कारकम्:</b> कर्मन्"), documentation)
        assertTrue(documentation.contains("क्रिया:</b> <code>मुद्र्+णिच्+लोट्+सिप्"), documentation)
        assertTrue(documentation.contains("अष्टाध्यायी-प्रमाणम्:"), documentation)
        assertTrue(documentation.contains("1.4.49"), documentation)
        assertTrue(documentation.contains("स्वरः:</b> फ"), documentation)
    }

    fun testOrdinaryUktiStructureAndBreadcrumbsShowResolvedSemanticRoles() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            "राम + सुँ फल + अम् मुद्र् + णिच् + लोट् + सिप् ।",
        )
        val ukti = file.children.single { it.node.elementType == PvmTokenTypes.UKTI }
        val invocation = (PvmStructureViewElement(ukti).children.single() as PvmStructureViewElement)
        assertEquals(PvmTokenTypes.INVOCATION, (invocation.value as com.intellij.psi.PsiElement).node.elementType)

        val subantas = com.intellij.psi.util.PsiTreeUtil.findChildrenOfType(file, PvmSubantaPsi::class.java)
        val kartr = subantas.single { it.canonicalPada()?.sourceText == "राम+सुँ" }
        val karman = subantas.single { it.canonicalPada()?.sourceText == "फल+अम्" }
        val tinganta = requireNotNull(
            com.intellij.psi.util.PsiTreeUtil.findChildOfType(file, PvmTingantaPsi::class.java),
        )
        assertEquals("कर्तृ · राम+सुँ", PvmStructureViewElement(kartr).presentableText)
        assertEquals("कर्मन् · फल+अम्", PvmStructureViewElement(karman).presentableText)
        assertTrue(PvmStructureViewElement(tinganta).presentableText.orEmpty().startsWith("क्रिया · मुद्र्"))

        val breadcrumbs = PvmBreadcrumbsProvider()
        assertEquals("कर्तृ राम + सुँ", breadcrumbs.getElementInfo(kartr))
        assertEquals("कर्मन् फल + अम्", breadcrumbs.getElementInfo(karman))
        assertTrue(breadcrumbs.getElementInfo(tinganta).startsWith("क्रिया मुद्र् + णिच्"))
    }

    fun testStructuralPsiUsesTypedCanonicalAstFacades() {
        val source = """
            गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            राम + अम् मुद्र् + णिच् + लोट् + सिप् ॥
        """.trimIndent()
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source)

        val declaration = requireNotNull(com.intellij.psi.util.PsiTreeUtil.findChildOfType(
            file,
            PvmPrakriyaDeclarationPsi::class.java,
        ))
        assertEquals("गण + ल्युट्", declaration.canonicalDeclaration()?.nameIdentity)

        val subanta = com.intellij.psi.util.PsiTreeUtil.findChildOfType(file, PvmSubantaPsi::class.java)
        assertNotNull(subanta?.canonicalPada())
        val tinganta = com.intellij.psi.util.PsiTreeUtil.findChildOfType(file, PvmTingantaPsi::class.java)
        assertNotNull(tinganta?.canonicalPada())

        val invocation = com.intellij.psi.util.PsiTreeUtil.findChildOfType(file, PvmInvocationPsi::class.java)
        assertNotNull(invocation?.canonicalInvocation())
        val argument = com.intellij.psi.util.PsiTreeUtil.findChildOfType(
            invocation,
            PvmInvocationArgumentPsi::class.java,
        )
        assertNotNull(argument?.canonicalArgument())
    }

    fun testMissingArgumentQuickFixBuildsCanonicalNamedSlotMorphology() {
        val parameter = dev.panini.execution.PrakriyaParameter(
            "दक्षिण",
            dev.panini.execution.PrakriyaValueType.SANKHYA,
        )
        val fix = PvmSupplyMissingArgumentQuickFix(0, parameter)
        assertEquals("Supply 'दक्षिण' value (सङ्ख्या)", fix.text)
        assertEquals(" दक्षिण + ङि त्रि + शस्", fix.insertion(" त्रि "))
    }

    fun testCanonicalSemanticErrorPreservesParserSpanInEditor() {
        val source = "सूची + ङस् एकैक + टाप् + अम् सङ्ख्या + अम् " +
            "तद् + ङस् + लुक् - उत्तर + टाप् + टा सङ्ख्या + भिस् " +
            "युज् + णिच् + लोट् + सिप् ।"
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source)

        val error = myFixture.doHighlighting().single {
            it.severity == HighlightSeverity.ERROR &&
                it.description?.contains("instrumental", ignoreCase = true) == true
        }
        assertEquals(
            "सङ्ख्या+भिस्",
            source.substring(error.startOffset, error.endOffset).filterNot(Char::isWhitespace),
        )
    }

    fun testCompletionUsesCanonicalNumeralStemsFromCore() {
        myFixture.configureByText(PvmFileType.INSTANCE, "पञ्<caret>")

        myFixture.completeBasic()
        val panchanSuggestions = myFixture.lookupElementStrings.orEmpty()
        assertTrue("पञ्चन्" in panchanSuggestions)
        assertTrue("पञ्च" !in panchanSuggestions)

        myFixture.configureByText(PvmFileType.INSTANCE, "को<caret>")
        myFixture.completeBasic()
        assertTrue("कोटि" in myFixture.lookupElementStrings.orEmpty())
    }

    fun testCompletionDoesNotOfferGanapathaCatalogHeadingsAsSourceTerms() {
        myFixture.configureByText(PvmFileType.INSTANCE, "भिक्षा<caret>")

        myFixture.completeBasic()

        assertTrue("भिक्षादिः" !in myFixture.lookupElementStrings.orEmpty())
    }

    fun testCompletionKeepsValueCatalogsOutOfSuffixPosition() {
        myFixture.configureByText(PvmFileType.INSTANCE, "भू + त<caret>")

        myFixture.completeBasic()
        val suggestions = myFixture.lookupElementStrings.orEmpty()
        assertTrue("तिप्" !in suggestions)
        assertTrue("त्रि" !in suggestions)
        assertTrue("तर्हि" !in suggestions)
        assertTrue("तृच्" in suggestions)
    }

    fun testEveryMorphologicalCompletionIsAcceptedByCanonicalParserContext() {
        for (prefix in listOf(
            "भू + ",
            "भू + शप् + ",
            "भू + लट् + ",
            "राम + ",
            "द्वि + ",
        )) {
            myFixture.configureByText(PvmFileType.INSTANCE, "${prefix}<caret>")
            myFixture.completeBasic()
            val expected = dev.panini.vyakaranam.parser.PaniniCompletionContext.expectedTokenNames(prefix)
            val rejected = myFixture.lookupElementStrings.orEmpty().filter { suggestion ->
                // उणादि(मनिन्) is several tokens: its first is judged here, and the whole is parsed below.
                !dev.panini.vyakaranam.parser.PaniniCompletionContext.acceptsNextToken(prefix, suggestion.substringBefore('('))
            }
            myFixture.lookupElementStrings.orEmpty().filter { '(' in it }.forEach { suggestion ->
                val file = myFixture.configureByText(PvmFileType.INSTANCE, "$prefix$suggestion + सुँ मुद्र् + णिच् + लोट् + सिप् ।")
                assertTrue(com.intellij.psi.util.PsiTreeUtil.findChildOfType(file, com.intellij.psi.PsiErrorElement::class.java) == null, "$prefix$suggestion does not parse")
            }
            assertTrue(rejected.isEmpty(), "$prefix rejected $rejected; expected $expected")
        }
    }

    fun testCompletionUsesCanonicalVikaranaAndStriAffixCatalogs() {
        myFixture.configureByText(PvmFileType.INSTANCE, "भू + श्<caret>")

        myFixture.completeBasic()
        val verbalSuggestions = myFixture.lookupElementStrings.orEmpty()
        assertTrue("शप्" in verbalSuggestions)
        assertTrue("श्यन्" in verbalSuggestions)

        myFixture.configureByText(PvmFileType.INSTANCE, "संख्या + ट<caret>")
        myFixture.completeBasic()
        assertTrue("टाप्" in myFixture.lookupElementStrings.orEmpty())
    }

    fun testCompletionAfterUpasargaOffersDhatusInsteadOfAffixes() {
        myFixture.configureByText(PvmFileType.INSTANCE, "वि + भ<caret>")

        myFixture.completeBasic()
        val suggestions = myFixture.lookupElementStrings.orEmpty()
        assertTrue("भज्" in suggestions)
        assertTrue("भिस्" !in suggestions)
    }

    fun testCompletionAfterLakaraOffersOnlyTingEndings() {
        myFixture.configureByText(PvmFileType.INSTANCE, "भू + लट् + त<caret>")

        myFixture.completeBasic()
        val suggestions = myFixture.lookupElementStrings.orEmpty()
        assertTrue("तिप्" in suggestions)
        assertTrue("तृच्" !in suggestions)
        assertTrue("टाप्" !in suggestions)
        assertTrue("शप्" !in suggestions)
    }

    fun testCompletionAfterVikaranaOffersLakaraInsteadOfTing() {
        myFixture.configureByText(PvmFileType.INSTANCE, "भू + शप् + ल<caret>")

        myFixture.completeBasic()
        val suggestions = myFixture.lookupElementStrings.orEmpty()
        assertTrue("लट्" in suggestions)
        assertTrue("तिप्" !in suggestions)
        assertTrue("घञ्" !in suggestions)
    }

    fun testCompletionUsesParserUṇadiSyntaxInsteadOfBareCatalogSuffixes() {
        myFixture.configureByText(PvmFileType.INSTANCE, "भू + उ<caret>")

        myFixture.completeBasic()
        val suggestions = myFixture.lookupElementStrings.orEmpty()
        assertTrue("उणादि" in suggestions)
    }

    fun testAffixesOfTheUnadipathaAreOfferedAfterTheirRoot() {
        myFixture.configureByText(PvmFileType.INSTANCE, "डुकृञ् + उणादि<caret>")
        myFixture.completeBasic()
        // One suggestion alone is written at once.
        val offered = myFixture.lookupElementStrings.orEmpty() + myFixture.editor.document.text
        assertTrue(offered.toString(), offered.any { "उणादि(मनिन्)" in it })
    }

    fun testAWordOfTheUnadipathaShowsItsSutraAndSense() {
        val file = myFixture.configureByText(PvmFileType.INSTANCE, "डुकृञ् + उणादि(मनिन्) + सुँ मुद्र् + णिच् + लोट् + सिप् ।")
        val docs = listOf("डुकृञ्", "मनिन्").map { word -> file.findElementAt(file.text.indexOf(word)).let { PvmDocumentationProvider().generateDoc(it, it).orEmpty() } }
        assertTrue(docs.toString(), docs.any { "4.144" in it })
        assertTrue(docs.toString(), docs.any { "कर्म" in it })
    }

    fun testAParticipleNamesTheUnadiWordOfTheSameRootAndAffix() {
        val file = myFixture.configureByText(PvmFileType.INSTANCE, "तनुँ + क्त + सुँ वन + अम् गमॢँ + लट् + तिप् ।")
        val doc = file.findElementAt(0).let { PvmDocumentationProvider().generateDoc(it, it).orEmpty() }
        assertTrue(doc, "तात" in doc && "तनुँ + उणादि(क्त)" in doc)
    }

    fun testFrequencyAffixesAreRestrictedToNumeralRepetitionRule() {
        myFixture.configureByText(PvmFileType.INSTANCE, "राम + क<caret>")
        myFixture.completeBasic()
        assertTrue("कृत्वसुच्" !in myFixture.lookupElementStrings.orEmpty())

        myFixture.configureByText(PvmFileType.INSTANCE, "द्वि + क<caret>")
        myFixture.completeBasic()
        assertTrue("कृत्वसुच्" in myFixture.lookupElementStrings.orEmpty())
    }
    fun testPipelineStageNavigatesThroughEditorPsiToCanonicalDeclaration() {
        val source = """
            गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            पञ्चन् + शस् द्वि + औट् च गणित + ङस् <caret>गण + ल्युट् + टा ततः गणित + ङस् गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source)
        val offset = myFixture.editor.caretModel.offset
        val sourceElement = requireNotNull(file.findElementAt(offset))

        val targets = requireNotNull(
            PvmGotoDeclarationHandler().getGotoDeclarationTargets(sourceElement, offset, myFixture.editor),
        )

        assertEquals(1, targets.size)
        assertEquals(file.text.indexOf("गण + ल्युट्"), targets.single().textOffset)
    }

    fun testCanonicalSemanticCategoriesProduceDistinctEditorHighlights() {
        val source = """
            गणित + सुँ इति अधि + कृ + घञ् + सुँ असँ + लट् + तिप् ।
            गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            राम + अम् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            पञ्चन् + शस् द्वि + औट् च गणित + ङस् गण + ल्युट् + टा ततः गणित + ङस् गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source)

        val semanticKeys = myFixture.doHighlighting().mapNotNull { it.forcedTextAttributesKey }.toSet()

        assertTrue(PvmSyntaxHighlighter.PRAKRIYA_DECLARATION in semanticKeys)
        assertTrue(PvmSyntaxHighlighter.PRAKRIYA_REFERENCE in semanticKeys)
        assertTrue(PvmSyntaxHighlighter.DOMAIN_DECLARATION in semanticKeys)
        assertTrue(PvmSyntaxHighlighter.DOMAIN_REFERENCE in semanticKeys)
        assertTrue(PvmSyntaxHighlighter.NOMINAL_STEM in semanticKeys, semanticKeys.toString())
    }

    fun testResolvedPrakriyaParametersAndArgumentsHaveDistinctSemanticColors() {
        val source = """
            योजन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            दक्षिण + सुँ नाम मान + सुँ शब्द + सुँ असँ + लट् + तिप् ।
            वाम + अम् मुद्र् + णिच् + लोट् + सिप् ॥
            द्वि + औट् राम + अम् च योजन + टा कृ + लोट् + सिप् ।
            वाम + ङि पञ्चन् + शस् दक्षिण + ङि राम + अम् योजन + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source)

        val semanticKeys = myFixture.doHighlighting().mapNotNull { it.forcedTextAttributesKey }.toSet()
        assertTrue(PvmSyntaxHighlighter.PRAKRIYA_PARAMETER in semanticKeys, semanticKeys.toString())
        assertTrue(PvmSyntaxHighlighter.PRAKRIYA_ARGUMENT in semanticKeys, semanticKeys.toString())
        assertTrue(PvmSyntaxHighlighter.PRAKRIYA_PARAMETER_REFERENCE in semanticKeys, semanticKeys.toString())
        assertTrue(
            PvmSyntaxHighlighter.PRAKRIYA_PARAMETER.defaultAttributes.foregroundColor !=
                PvmSyntaxHighlighter.PRAKRIYA_ARGUMENT.defaultAttributes.foregroundColor,
        )
        val namedCall = source.lastIndexOf("वाम + ङि")
        val slotReference = requireNotNull(file.findReferenceAt(namedCall))
        val slotTarget = requireNotNull(slotReference.resolve())
        assertTrue(slotTarget is PvmPrakriyaParameterPsi)
        assertEquals("वाम", (slotTarget as PvmPrakriyaParameterPsi).name)
        val slotPsi = generateSequence(requireNotNull(file.findElementAt(namedCall))) { it.parent }
            .filterIsInstance<PvmInvocationArgumentPsi>()
            .first()
        assertEquals("वाम", slotPsi.resolvedParameterReference()?.parameter?.nameStem)
        val slotDocumentation = PvmDocumentationProvider().generateDoc(slotPsi, slotPsi)
        assertTrue(slotDocumentation?.contains("प्रक्रिया-मानस्थानम्: वाम") == true)
        assertTrue(slotDocumentation?.contains("वाम+ङि") == true)
        assertNull(file.findReferenceAt(source.indexOf("पञ्चन् + शस्", namedCall)))
    }

    fun testPipelineStageNavigatesToPublicDeclarationInProjectFile() {
        myFixture.addFileToProject(
            "library.pvm",
            """
                गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        val source = "पञ्चन् + शस् द्वि + औट् च गणित + ङस् <caret>गण + ल्युट् + टा ततः गणित + ङस् गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।"
        val file = myFixture.configureByText("main.pvm", source)
        val offset = myFixture.editor.caretModel.offset
        val sourceElement = requireNotNull(file.findElementAt(offset))

        val targets = requireNotNull(
            PvmGotoDeclarationHandler().getGotoDeclarationTargets(sourceElement, offset, myFixture.editor),
        )

        assertEquals(listOf("library.pvm"), targets.map { it.containingFile.name })
    }

    fun testProjectNavigationDoesNotExposeInternalDeclarationFromAnotherFile() {
        myFixture.addFileToProject(
            "private.pvm",
            """
                गणित + ङस् गण + ल्युट् + सुँ नाम अन्तरङ्ग + टाप् + सुँ प्रक्रिया + सुँ असँ + लट् + तिप् ।
                पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        val source = "पञ्चन् + शस् द्वि + औट् च गणित + ङस् <caret>गण + ल्युट् + टा ततः गणित + ङस् गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।"
        val file = myFixture.configureByText("main.pvm", source)
        val offset = myFixture.editor.caretModel.offset
        val sourceElement = requireNotNull(file.findElementAt(offset))

        val targets = PvmGotoDeclarationHandler().getGotoDeclarationTargets(sourceElement, offset, myFixture.editor)

        assertNull(targets)
    }

    fun testOrdinaryPrakriyaInvocationUsesRuntimeIdentityForProjectNavigation() {
        myFixture.addFileToProject(
            "library.pvm",
            """
                गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        val source = "पञ्चन् + शस् द्वि + औट् च गणित + ङस् <caret>गण + ल्युट् + टा कृ + लोट् + सिप् ।"
        val file = myFixture.configureByText("main.pvm", source)
        val offset = myFixture.editor.caretModel.offset
        val sourceElement = requireNotNull(file.findElementAt(offset))

        val targets = requireNotNull(
            PvmGotoDeclarationHandler().getGotoDeclarationTargets(sourceElement, offset, myFixture.editor),
        )

        assertEquals(listOf("library.pvm"), targets.map { it.containingFile.name })
    }

    fun testCompletionOffersPublicProjectPrakriyaAndHidesForeignInternalOne() {
        myFixture.addFileToProject(
            "library.pvm",
            """
                गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        myFixture.addFileToProject(
            "private.pvm",
            """
                गणित + ङस् गम् + ल्युट् + सुँ नाम अन्तरङ्ग + टाप् + सुँ प्रक्रिया + सुँ असँ + लट् + तिप् ।
                पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        myFixture.configureByText("main.pvm", "ग<caret>")

        myFixture.completeBasic()
        val suggestions = myFixture.lookupElementStrings.orEmpty()

        assertTrue("गण + ल्युट्" in suggestions)
        assertTrue("गम् + ल्युट्" !in suggestions)
    }

    fun testQuickDocumentationUsesCanonicalProjectPrakriyaAndSignature() {
        myFixture.addFileToProject(
            "library.pvm",
            """
                गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                पञ्चन् + शस् द्वि + औट् च युज् + णिच् + लोट् + सिप् ॥
            """.trimIndent(),
        )
        val source = "पञ्चन् + शस् द्वि + औट् च गणित + ङस् <caret>गण + ल्युट् + टा कृ + लोट् + सिप् ।"
        val file = myFixture.configureByText("main.pvm", source)
        val target = requireNotNull(file.findElementAt(myFixture.editor.caretModel.offset))

        val documentation = requireNotNull(PvmDocumentationProvider().generateDoc(target, target))

        assertTrue(documentation.contains("Project Prakriyā: गण + ल्युट्"))
        assertTrue(documentation.contains("library.pvm"))
        assertTrue(documentation.contains("Domain:</b> गणित"))
        assertTrue(documentation.contains("Visibility:</b> public"))
        assertTrue(documentation.contains("Body statements:</b> 1"))
        assertTrue(documentation.contains("Parameters:</b>"))
        assertTrue(documentation.contains("Result:</b>"))
    }

    fun testQuickDocumentationUsesCanonicalSubantaMorphologyAndLinga() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            "<caret>सूची + अम् मुद्र् + णिच् + लोट् + सिप् ।",
        )
        val target = requireNotNull(file.findElementAt(myFixture.editor.caretModel.offset))

        val documentation = requireNotNull(PvmDocumentationProvider().generateDoc(target, target))

        assertTrue(documentation.contains("Subanta:"))
        assertTrue(documentation.contains("Prātipadika:</b> <code>सूची</code>"))
        assertTrue(documentation.contains("dvitiya ekavacana"))
        assertTrue(documentation.contains("Liṅga:</b> stri"))
    }

    fun testQuickDocumentationUsesCanonicalTingantaAndDhatupatha() {
        val file = myFixture.configureByText(
            PvmFileType.INSTANCE,
            "सूची + अम् <caret>मुद्र् + णिच् + लोट् + सिप् ।",
        )
        val target = requireNotNull(file.findElementAt(myFixture.editor.caretModel.offset))

        val documentation = requireNotNull(PvmDocumentationProvider().generateDoc(target, target))

        assertTrue(documentation.contains("Tiṅanta:"))
        assertTrue(documentation.contains("Dhātupāṭha:"))
        assertTrue(documentation.contains("curadi gaṇa"))
        assertTrue(documentation.contains("Sanādi:</b> णिच्"))
        assertTrue(documentation.contains("Lakāra:</b> लोट्"))
        assertTrue(documentation.contains("Tiṅ:</b> सिप्"))
    }

    fun testProjectDocumentCacheInvalidatesAfterPsiEdit() {
        val library = myFixture.addFileToProject(
            "library.pvm",
            "युज् + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥",
        ) as PvmFile
        val anchor = myFixture.configureByText("main.pvm", "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ।") as PvmFile

        fun projectNames() = PvmProjectFileIndex.documents(anchor)
            .flatMap { (_, document) -> document.items.filterIsInstance<dev.panini.vyakaranam.ast.Prakriya>() }
            .mapTo(mutableSetOf(), dev.panini.vyakaranam.ast.Prakriya::nameIdentity)

        assertTrue("युज् + ल्युट्" in projectNames())

        val document = requireNotNull(library.viewProvider.document)
        WriteCommandAction.runWriteCommandAction(project) {
            document.setText(
                "गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                    "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥",
            )
        }
        PsiDocumentManager.getInstance(project).commitDocument(document)

        val updatedNames = projectNames()
        assertTrue("गण + ल्युट्" in updatedNames)
        assertTrue("युज् + ल्युट्" !in updatedNames)
    }

    fun testProjectSemanticDiagnosticTracksUnresolvedAndResolvedPrakriya() {
        val call = "पञ्चन् + शस् द्वि + औट् च गणित + ङस् गण + ल्युट् + टा " +
            "ततः गणित + ङस् गण + ल्युट् + टा डुकृञ् + उ + लोट् + सिप् ।"
        myFixture.configureByText("main.pvm", call)

        val unresolved = myFixture.doHighlighting().filter {
            it.severity == HighlightSeverity.ERROR &&
                it.description?.contains("Unresolved PaniniVM prakriyā") == true
        }
        assertEquals(2, unresolved.size, myFixture.doHighlighting().joinToString { "${it.severity}:${it.description}" })
        assertTrue(unresolved.all {
            call.substring(it.startOffset, it.endOffset) == "गण + ल्युट्"
        })

        myFixture.addFileToProject(
            "library.pvm",
            "गणित + ङस् गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
                "पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥",
        )
        myFixture.configureByText("main.pvm", call)

        assertTrue(myFixture.doHighlighting().none {
            it.severity == HighlightSeverity.ERROR &&
                it.description?.contains("Unresolved PaniniVM prakriyā") == true
        })
    }

    fun testHoverShowsTheRoleOfADeclarationWord() {
        val source = "परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nद्वि + औट् मुद्र् + णिच् + लोट् + सिप् ॥"
        val file = myFixture.configureByText(PvmFileType.INSTANCE, source)
        val doc = PvmDocumentationProvider().generateDoc(file.findElementAt(0), file.findElementAt(0)).orEmpty()
        assertTrue(doc, "कर्तृ-समानाधिकरण: सञ्ज्ञा" in doc)
        val second = file.findElementAt(source.indexOf("प्रक्रिया"))
        val secondDoc = PvmDocumentationProvider().generateDoc(second, second).orEmpty()
        assertTrue(secondDoc, "कर्तृ" in secondDoc)
    }

    fun testAffixesOfAStemComeWithTheirSutra() {
        myFixture.configureByText("affixes.pvm", "गर्ग + <caret>")
        myFixture.completeBasic()
        val offered = myFixture.lookupElements.orEmpty().associate { element ->
            val shown = com.intellij.codeInsight.lookup.LookupElementPresentation().also(element::renderElement)
            element.lookupString to shown.typeText.orEmpty()
        }
        assertEquals("गार्ग्य · 4.1.105", offered["यञ्"])
        assertEquals("गर्गत्व · 5.1.119", offered["त्व"])
    }
}
