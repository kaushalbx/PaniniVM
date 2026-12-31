package dev.panini.plugin.view

import com.intellij.openapi.Disposable
import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.application.ModalityState
import com.intellij.openapi.application.ReadAction
import com.intellij.openapi.editor.Editor
import com.intellij.openapi.editor.EditorFactory
import com.intellij.openapi.editor.event.CaretEvent
import com.intellij.openapi.editor.event.CaretListener
import com.intellij.openapi.editor.event.DocumentEvent
import com.intellij.openapi.editor.event.DocumentListener
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.fileEditor.FileEditorManagerEvent
import com.intellij.openapi.fileEditor.FileEditorManagerListener
import com.intellij.openapi.fileEditor.OpenFileDescriptor
import com.intellij.openapi.project.DumbAware
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.ComboBox
import com.intellij.openapi.wm.ToolWindow
import com.intellij.openapi.wm.ToolWindowFactory
import com.intellij.psi.PsiDocumentManager
import com.intellij.ui.DocumentAdapter
import com.intellij.ui.JBColor
import com.intellij.ui.SearchTextField
import com.intellij.ui.components.JBCheckBox
import com.intellij.ui.components.JBLabel
import com.intellij.ui.components.JBScrollPane
import com.intellij.ui.components.JBTextArea
import com.intellij.ui.content.ContentManagerEvent
import com.intellij.ui.content.ContentManagerListener
import com.intellij.ui.table.JBTable
import com.intellij.util.Alarm
import com.intellij.util.concurrency.AppExecutorUtil
import com.intellij.ui.scale.JBUIScale
import com.intellij.util.ui.JBUI
import com.intellij.util.ui.UIUtil
import dev.panini.plugin.PvmFile
import dev.panini.plugin.PvmUiFonts
import dev.panini.vyakaranam.ast.TingantaPada
import java.awt.BasicStroke
import java.awt.BorderLayout
import java.awt.Color
import java.awt.Dimension
import java.awt.Font
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.Rectangle
import java.awt.RenderingHints
import java.awt.event.MouseAdapter
import java.awt.event.MouseEvent
import javax.swing.BoxLayout
import javax.swing.JComponent
import javax.swing.JPanel
import javax.swing.JTable
import javax.swing.event.DocumentEvent as SwingDocumentEvent
import javax.swing.table.DefaultTableCellRenderer
import javax.swing.table.DefaultTableModel

/** The PaniniVM tool window: how the word at the caret is formed, what the sentence does, and the program as it is spoken. */
class PvmToolWindowFactory : ToolWindowFactory, DumbAware {
    override fun createToolWindowContent(project: Project, toolWindow: ToolWindow) {
        val views = listOf(PvmDerivationView(), PvmKarakaView(project), PvmFormsView(), PvmReadingView())
        val contents = toolWindow.contentManager
        views.forEach { contents.addContent(contents.factory.createContent(it.component, it.title, false).apply { isCloseable = false }) }
        val sutras = PvmSutraView()
        contents.addContent(contents.factory.createContent(sutras.component, "Sūtras", false).apply { isCloseable = false; putUserData(PvmSutraView.KEY, sutras) })
        PvmCaretFollower(project, toolWindow, views, toolWindow.disposable)
    }
}

/** A view of the place at the caret. [compute] runs in the background; what it returns is shown on the editor's thread. */
internal abstract class PvmCaretView(val title: String) {
    abstract val component: JComponent
    abstract fun compute(source: String, place: PvmInsight.Place?, offset: Int): () -> Unit
}

/** Keeps the view in front up to date with the caret, after a short rest, and only while the tool window is open. */
private class PvmCaretFollower(private val project: Project, private val window: ToolWindow, private val views: List<PvmCaretView>, private val parent: Disposable) {
    private val alarm = Alarm(Alarm.ThreadToUse.SWING_THREAD, parent)

    init {
        val events = EditorFactory.getInstance().eventMulticaster
        events.addCaretListener(object : CaretListener {
            override fun caretPositionChanged(event: CaretEvent) { if (event.editor.project == project) later() }
        }, parent)
        events.addDocumentListener(object : DocumentListener { override fun documentChanged(event: DocumentEvent) = later() }, parent)
        project.messageBus.connect(parent).subscribe(FileEditorManagerListener.FILE_EDITOR_MANAGER, object : FileEditorManagerListener {
            override fun selectionChanged(event: FileEditorManagerEvent) = later()
        })
        window.contentManager.addContentManagerListener(object : ContentManagerListener { override fun selectionChanged(event: ContentManagerEvent) = later() })
        project.messageBus.connect(parent).subscribe(com.intellij.openapi.wm.ex.ToolWindowManagerListener.TOPIC,
            object : com.intellij.openapi.wm.ex.ToolWindowManagerListener { override fun toolWindowShown(shown: ToolWindow) { if (shown.id == window.id) later() } })
        later()
    }

    private fun later() {
        if (alarm.isDisposed) return
        alarm.cancelAllRequests()
        alarm.addRequest(::update, REST_MS)
    }

    private fun update() {
        if (project.isDisposed || !window.isVisible) return
        val view = views.getOrNull(window.contentManager.selectedContent?.let(window.contentManager::getIndexOfContent) ?: 0) ?: return
        val editor: Editor = FileEditorManager.getInstance(project).selectedTextEditor ?: return
        val offset = editor.caretModel.offset
        val stamp = editor.document.modificationStamp
        ReadAction.nonBlocking<Pair<String, PvmInsight.Place?>?> {
            (PsiDocumentManager.getInstance(project).getPsiFile(editor.document) as? PvmFile)?.let { it.text to PvmInsight.place(it, offset) }
        }.withDocumentsCommitted(project).expireWith(parent).coalesceBy(this).finishOnUiThread(ModalityState.any()) { read ->
            val (source, place) = read ?: return@finishOnUiThread
            // The grammar needs no lock on the program, so typing is never held up by it.
            AppExecutorUtil.getAppExecutorService().execute {
                val show = runCatching { view.compute(source, place, offset) }.getOrNull() ?: return@execute
                ApplicationManager.getApplication().invokeLater({
                    if (!editor.isDisposed && editor.document.modificationStamp == stamp && editor.caretModel.offset == offset) show()
                }, ModalityState.any())
            }
        }.submit(AppExecutorUtil.getAppExecutorService())
    }

    private companion object { const val REST_MS = 250 }
}

private const val WORD_SIZE = 18f

private fun label(text: String, size: Float = JBUI.Fonts.label().size2D, bold: Boolean = false) = JBLabel().apply { write(text, size, bold) }

private fun JBLabel.write(text: String, size: Float = font.size2D, bold: Boolean = false) {
    font = PvmUiFonts.forText(JBUI.Fonts.label().deriveFont(if (bold) Font.BOLD else Font.PLAIN), text, size)
    this.text = text
}

/** A table that shows Devanāgarī, wraps nothing and tells a long cell in full on hover. */
private fun table(vararg columns: String) = JBTable(object : DefaultTableModel(columns, 0) {
    override fun isCellEditable(row: Int, column: Int) = false
}).apply {
    setShowGrid(false)
    rowHeight = JBUI.scale(26)
    autoResizeMode = JTable.AUTO_RESIZE_LAST_COLUMN
    // Headings are Devanāgarī too.
    tableHeader.font = PvmUiFonts.forText(JBUI.Fonts.label(), columns.joinToString(""))
    emptyText.text = "Put the caret on a word of a PVM program"
    setDefaultRenderer(Any::class.java, object : DefaultTableCellRenderer() {
        override fun getTableCellRendererComponent(table: JTable, value: Any?, selected: Boolean, focused: Boolean, row: Int, column: Int) =
            super.getTableCellRendererComponent(table, value, selected, false, row, column).also {
                font = PvmUiFonts.forText(JBUI.Fonts.label(), value?.toString().orEmpty(), JBUI.Fonts.label().size2D + 1)
                toolTipText = value?.toString()
            }
    })
}

private fun JBTable.fill(rows: List<List<String>>) = (model as DefaultTableModel).run { rowCount = 0; rows.forEach { addRow(it.toTypedArray()) } }

private fun JBTable.widths(vararg widths: Int) = apply { widths.forEachIndexed { index, width -> columnModel.getColumn(index).preferredWidth = JBUI.scale(width) } }

internal class PvmDerivationView : PvmCaretView("Derivation") {
    private val word = label("", WORD_SIZE, true)
    private val also = label("")
    private val onlyChanges = JBCheckBox("Only steps that change the word", true)
    private var derivation: PvmInsight.Derivation? = null
    private val steps = table("Sūtra", "Text", "Form", "Why").widths(70, 220, 160, 400)
    override val component = JPanel(BorderLayout()).apply {
        add(JPanel(BorderLayout()).apply { border = JBUI.Borders.empty(8, 10); add(word, BorderLayout.NORTH); add(also, BorderLayout.CENTER); add(onlyChanges, BorderLayout.SOUTH) }, BorderLayout.NORTH)
        add(JBScrollPane(steps), BorderLayout.CENTER)
    }

    init { onlyChanges.addActionListener { fill() } }

    override fun compute(source: String, place: PvmInsight.Place?, offset: Int): () -> Unit {
        val derivation = place?.let(PvmInsight::derivation)
        return {
            this.derivation = derivation
            word.write(derivation?.let { "${it.surface}   (${it.source})" }.orEmpty(), WORD_SIZE, true)
            also.write(derivation?.alternatives?.takeIf { it.isNotEmpty() }?.let { "Also allowed: ${it.joinToString()}" }.orEmpty())
            fill()
        }
    }

    private fun fill() = steps.fill(derivation?.steps.orEmpty().filter { it.changesForm || !onlyChanges.isSelected }
        .map { listOf(it.sutra, it.text, it.form, it.reason) })
}

internal class PvmFormsView : PvmCaretView("Forms") {
    private val lakaras = ComboBox(PvmInsight.lakaras.map { it.first }.toTypedArray()).apply {
        isVisible = false
        font = PvmUiFonts.forText(JBUI.Fonts.label(), PvmInsight.lakaras.joinToString("") { it.first })
    }
    private val tables = JPanel().apply { layout = BoxLayout(this, BoxLayout.Y_AXIS); border = JBUI.Borders.empty(4, 10) }
    private var word: TingantaPada? = null
    private var filling = false
    override val component = JPanel(BorderLayout()).apply {
        add(JPanel(BorderLayout()).apply { border = JBUI.Borders.empty(4, 10); add(lakaras, BorderLayout.WEST) }, BorderLayout.NORTH)
        add(JBScrollPane(tables), BorderLayout.CENTER)
    }

    init {
        lakaras.addActionListener {
            val asked = word.takeUnless { filling } ?: return@addActionListener
            val lakara = lakaras.selectedItem as String
            AppExecutorUtil.getAppExecutorService().execute {
                val forms = PvmInsight.forms(asked, lakara)
                ApplicationManager.getApplication().invokeLater({ if (word === asked) show(forms) }, ModalityState.any())
            }
        }
    }

    override fun compute(source: String, place: PvmInsight.Place?, offset: Int): () -> Unit {
        val pada = place?.word
        val forms = PvmInsight.forms(pada, null)
        return {
            word = pada as? TingantaPada
            lakaras.isVisible = word != null
            filling = true
            word?.let { lakaras.selectedItem = PvmInsight.lakaraName(it) }
            filling = false
            show(forms)
        }
    }

    private fun show(forms: List<PvmInsight.Forms>) {
        tables.removeAll()
        if (forms.isEmpty()) tables.add(label("Put the caret on a noun or a verb"))
        forms.forEach { form ->
            tables.add(label(form.title, JBUI.Fonts.label().size2D + 2, true).apply { border = JBUI.Borders.emptyTop(8); alignmentX = 0f })
            if (form.note.isNotEmpty()) tables.add(label(form.note).apply { foreground = UIUtil.getContextHelpForeground(); alignmentX = 0f })
            val table = table("", "एकवचनम्", "द्विवचनम्", "बहुवचनम्")
            table.fill(form.rows.map { (heading, cells) -> listOf(heading) + cells })
            tables.add(table.tableHeader.apply { alignmentX = 0f })
            tables.add(table.apply { alignmentX = 0f })
        }
        tables.revalidate()
        tables.repaint()
    }
}

internal class PvmReadingView : PvmCaretView("Reading") {
    private val area = JBTextArea().apply { isEditable = false; lineWrap = true; wrapStyleWord = true; border = JBUI.Borders.empty(8, 10) }
    override val component = JBScrollPane(area)

    @Volatile private var shown: Pair<String, String>? = null

    override fun compute(source: String, place: PvmInsight.Place?, offset: Int): () -> Unit {
        // Moving the caret does not change how the program reads.
        val text = shown?.takeIf { it.first == source }?.second ?: (runCatching { PvmInsight.reading(source) }
            .getOrElse { "The program cannot be read yet: ${it.message}" }).also { shown = source to it }
        return {
            if (area.text != text) {
                area.font = PvmUiFonts.forText(JBUI.Fonts.label(), text, WORD_SIZE - 2)
                area.text = text
                area.caretPosition = 0
            }
        }
    }
}

/** The sentence as Pāṇini describes it: an action, and what takes part in it. */
internal class PvmKarakaView(private val project: Project) : PvmCaretView("Kāraka") {
    private val picture = PvmKarakaPicture { start ->
        FileEditorManager.getInstance(project).selectedTextEditor?.virtualFile?.let { OpenFileDescriptor(project, it, start).navigate(true) }
    }
    override val component = JBScrollPane(picture)

    override fun compute(source: String, place: PvmInsight.Place?, offset: Int): () -> Unit {
        val actions = place?.let { PvmInsight.actions(it, offset) }.orEmpty()
        return { picture.show(actions) }
    }
}

internal class PvmKarakaPicture(private val open: (Int) -> Unit) : JComponent() {
    private class Box(val area: Rectangle, val role: PvmInsight.Role)

    private var actions: List<PvmInsight.Action> = emptyList()
    private var boxes: List<Box> = emptyList()

    init {
        toolTipText = ""
        addMouseListener(object : MouseAdapter() {
            override fun mouseClicked(event: MouseEvent) { boxes.firstOrNull { event.point in it.area }?.role?.start?.let(open) }
        })
    }

    fun show(actions: List<PvmInsight.Action>) {
        this.actions = actions
        revalidate()
        repaint()
    }

    override fun getToolTipText(event: MouseEvent): String? = boxes.firstOrNull { event.point in it.area }?.role?.evidence
        ?.takeIf { it.isNotEmpty() }?.joinToString("\n")

    /** A row of roles under each action, as many to a row as fit. */
    private fun perRow() = ((visibleWidth() - GAP) / (BOX_WIDTH + GAP)).coerceAtLeast(1)
    private fun visibleWidth() = (parent?.width?.takeIf { it > 0 } ?: width).coerceAtLeast(BOX_WIDTH + 2 * GAP)
    private fun rows(action: PvmInsight.Action) = (action.roles.size + perRow() - 1) / perRow()
    private fun height(action: PvmInsight.Action) = BOX_HEIGHT + rows(action) * (BOX_HEIGHT + LINE) + GAP

    override fun getPreferredSize(): Dimension = Dimension(BOX_WIDTH + 2 * GAP, GAP + actions.sumOf(::height).coerceAtLeast(BOX_HEIGHT))

    override fun paintComponent(graphics: Graphics) {
        val g = graphics.create() as Graphics2D
        try {
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
            g.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON)
            val drawn = mutableListOf<Box>()
            if (actions.isEmpty()) text(g, "Put the caret in a sentence with a verb", Rectangle(GAP, GAP, visibleWidth() - 2 * GAP, BOX_HEIGHT), UIUtil.getContextHelpForeground(), 13f)
            var top = GAP
            for (action in actions) {
                val verb = Rectangle((visibleWidth() - BOX_WIDTH) / 2, top, BOX_WIDTH, BOX_HEIGHT)
                action.roles.chunked(perRow()).forEachIndexed { row, roles ->
                    val left = (visibleWidth() - roles.size * BOX_WIDTH - (roles.size - 1) * GAP) / 2
                    roles.forEachIndexed { column, role ->
                        val area = Rectangle(left + column * (BOX_WIDTH + GAP), top + (row + 1) * (BOX_HEIGHT + LINE), BOX_WIDTH, BOX_HEIGHT)
                        g.color = JBColor.border()
                        g.stroke = BasicStroke(JBUI.scale(1).toFloat())
                        // Later rows start their lines at the row above, so no line crosses a box.
                        if (row == 0) g.drawLine(verb.centerX.toInt(), verb.y + verb.height, area.centerX.toInt(), area.y)
                        box(g, area, role.word, role.role, ROLE)
                        drawn += Box(area, role)
                    }
                }
                box(g, verb, action.verb, listOf(action.meaning, action.prayoga).filter(String::isNotBlank).joinToString(", "), ACTION)
                top += height(action)
            }
            boxes = drawn
        } finally {
            g.dispose()
        }
    }

    private fun box(g: Graphics2D, area: Rectangle, word: String, caption: String, fill: Color) {
        g.color = fill
        g.fillRoundRect(area.x, area.y, area.width, area.height, GAP, GAP)
        g.color = JBColor.border()
        g.drawRoundRect(area.x, area.y, area.width, area.height, GAP, GAP)
        text(g, word, Rectangle(area.x, area.y, area.width, area.height / 2), UIUtil.getLabelForeground(), 14f)
        text(g, caption, Rectangle(area.x, area.y + area.height / 2, area.width, area.height / 2), UIUtil.getContextHelpForeground(), 12f)
    }

    /** One centred line, made smaller where it would not fit. */
    private fun text(g: Graphics2D, text: String, area: Rectangle, color: Color, size: Float) {
        var font = PvmUiFonts.forText(JBUI.Fonts.label(), text, JBUI.scale(size))
        while (font.size2D > JBUIScale.scale(8f) && g.getFontMetrics(font).stringWidth(text) > area.width - JBUI.scale(8)) font = font.deriveFont(font.size2D - 1)
        g.font = font
        g.color = color
        val metrics = g.fontMetrics
        g.drawString(text, area.x + (area.width - metrics.stringWidth(text)) / 2, area.y + (area.height - metrics.height) / 2 + metrics.ascent)
    }

    private companion object {
        val BOX_WIDTH = JBUI.scale(190)
        val BOX_HEIGHT = JBUI.scale(52)
        val GAP = JBUI.scale(12)
        val LINE = JBUI.scale(34)
        val ACTION = JBColor(Color(0xDCE9FB), Color(0x2F4460))
        val ROLE = JBColor(Color(0xEAF5E6), Color(0x34482F))
    }
}

/** Finds a sūtra by its number, a word of it, or what it says. */
internal class PvmSutraView {
    private val rows = table("Number", "Sūtra", "Meaning").widths(70, 260, 500).apply { emptyText.text = "Type a number such as 6.1.77, or a word" }
    private val alarm = Alarm(Alarm.ThreadToUse.SWING_THREAD)
    private val field = SearchTextField().apply {
        textEditor.document.addDocumentListener(object : DocumentAdapter() {
            override fun textChanged(event: SwingDocumentEvent) {
                alarm.cancelAllRequests()
                alarm.addRequest({ rows.fill(PvmInsight.sutras(text)) }, 200)
            }
        })
    }
    val component: JComponent = JPanel(BorderLayout()).apply { add(field, BorderLayout.NORTH); add(JBScrollPane(rows), BorderLayout.CENTER) }

    fun show(number: String) { field.text = number }

    companion object { val KEY: com.intellij.openapi.util.Key<PvmSutraView> = com.intellij.openapi.util.Key.create("dev.panini.sutras") }
}
