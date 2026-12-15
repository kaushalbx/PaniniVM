package dev.panini

import dev.panini.compiler.BytecodeCompiler
import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import dev.panini.execution.PvmReadableSanskrit
import java.io.File

internal object ScriptCliCommands {
    fun renderReadable(args: List<String>): List<String> {
        val sourcePath = args.getOrNull(0) ?: error("Usage: --render-readable path/to/file.pvm|directory")
        val unsourced = linkedMapOf<File, Set<String>>()
        val generated = PvmReadableSanskrit.renderPath(File(sourcePath)) { file, stems -> if (stems.isNotEmpty()) unsourced[file] = stems }
        // A stem with no sourced gender was declined as masculine by default and may be wrong.
        return listOf("Generated ${generated.size} readable Sanskrit file(s).") + generated.map { "  ${it.path}" } +
            unsourced.map { (file, stems) -> "  warning: ${file.path}: no sourced gender for ${stems.joinToString()}" }
    }

    /** Each word of a .pvm program as written, its derived form, and the sūtras behind it. */
    fun certify(args: List<String>): List<String> {
        val file = File(args.getOrNull(0) ?: error("Usage: --certify path/to/file.pvm"))
        return dev.panini.execution.PvmUktiSadhaka().certify(dev.panini.execution.HostDiagnostics.readProgram(file)).flatMap { word ->
            buildList {
                add("${word.source} → ${word.surface}")
                if (word.alternatives.isNotEmpty()) add("  विकल्पः (also allowed): ${word.alternatives.joinToString(", ")}")
                word.derivations.forEach { DerivationTraceRenderer.appendTo(this, it) }
                add("")
            }
        }
    }

    fun compile(args: List<String>): List<String> {
        val filePath = args.getOrNull(0) ?: error("Usage: --compile path/to/file.pvm [ClassName] [OutputDir]")
        val className = args.getOrNull(1) ?: "CompiledProgram"
        val outputPath = args.getOrNull(2) ?: "build/classes/panini"
        val file = File(filePath)
        dev.panini.execution.ScriptWarnings.of(file).forEach(System.err::println)
        BytecodeCompiler.compileFile(file, className, File(outputPath))
        return listOf("Compiled ${file.name} to $outputPath/$className.class successfully.")
    }

    fun evaluate(args: List<String>): List<String> {
        val filePath = args.getOrNull(0) ?: error("Usage: --eval path/to/file.pvm")
        val file = File(filePath)
        dev.panini.execution.ScriptWarnings.of(file).forEach(System.err::println)
        val results = PaniniVM().evalFile(
            file,
            sessionKey = "session_${file.nameWithoutExtension}_${System.currentTimeMillis()}",
        )
        return buildList {
            results.forEach { result ->
                when (result) {
                    is ExecutionResult.Success -> if (result.value.isNotBlank() && result.outputKind != OutputKind.INTERNAL) add(result.value)
                    is ExecutionResult.Failure -> add("Error: ${result.message}")
                    is ExecutionResult.NeedsInput -> add("Needs input: ${result.message} (missing: ${result.missingKarakas})")
                    is ExecutionResult.Ambiguous -> add("Ambiguous: ${result.message} (matches: ${result.matchingOperations})")
                    is ExecutionResult.NeedsApproval -> add("Needs approval: ID: ${result.invocationId} (effects: ${result.requiredEffects})")
                    is ExecutionResult.NeedsAcceptance -> add("Needs acceptance: ID: ${result.invocationId} (from ${result.speaker} to ${result.listener})")
                }
            }
        }
    }
}
