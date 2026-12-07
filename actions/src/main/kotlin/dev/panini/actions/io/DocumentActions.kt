package dev.panini.actions.io

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.Documents
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult

/** दत्त-लेखं पठ: the document (karman) read as a list of its lines. */
object DocumentReadAction : DhatuAction("लेखपठनम्", "लेखस्य पङ्क्तीनां पठनम्") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val name = context.bindings[Karaka.KARMAN]?.let(context::resolveValues)?.singleOrNull()
            ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "पठनाय एकः लेखः कर्मरूपेण अपेक्षितः: दत्त-लेखं पठ।")
        val lines = try { Documents.read(name) } catch (error: Exception) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        return ExecutionResult.Success(lines.toDisplayText(), operation.name,
            listOf("Read ${lines.items.size} line(s) from ${name.toDisplayText()}."), lines)
    }
}

/** फलं दत्त-लेखे लिख: the karman written in the document (locative), replacing it; अनु + लिख adds after its end. */
class DocumentWriteAction(private val append: Boolean) :
    DhatuAction(if (append) "लेखानुलेखनम्" else "लेखलेखनम्", if (append) "लेखस्य अन्ते लेखनम्" else "लेखे लेखनम्") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val content = context.bindings[Karaka.KARMAN]?.let(context::resolveValues)?.singleOrNull()
        val name = context.bindings[Karaka.ADHIKARANA]?.let(context::resolveValues)?.singleOrNull()
        if (content == null || name == null) return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
            "लेखनाय विषयः द्वितीयया लेखः सप्तम्या च अपेक्षितौ: फलं दत्त-लेखे लिख।")
        val written = try { Documents.write(name, content, append) } catch (error: Exception) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        return ExecutionResult.Success(written.text, operation.name,
            listOf("${if (append) "Appended" else "Wrote"} ${content.toDisplayText()} to ${written.text}."), written,
            outputKind = dev.panini.execution.OutputKind.INTERNAL)
    }

    companion object {
        val WRITE = DocumentWriteAction(append = false)
        val APPEND = DocumentWriteAction(append = true)
    }
}
