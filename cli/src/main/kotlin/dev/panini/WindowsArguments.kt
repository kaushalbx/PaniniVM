package dev.panini

import java.lang.foreign.Arena
import java.lang.foreign.FunctionDescriptor
import java.lang.foreign.Linker
import java.lang.foreign.MemorySegment
import java.lang.foreign.SymbolLookup
import java.lang.foreign.ValueLayout
import java.nio.charset.StandardCharsets

/**
 * The arguments as they were typed. On Windows the Java launcher reads its command line in the code page of the system, which has no Devanagari: राम arrives
 * as `???`, and that is then taken for a file pattern. Windows itself keeps the line in Unicode, so it is asked for it again.
 */
internal object WindowsArguments {
    private const val MAIN_CLASS = "dev.panini.MainKt"

    fun asTyped(given: Array<String>): Array<String> {
        if (!System.getProperty("os.name").startsWith("Windows")) return given
        // Without the start script's permission for native calls Java would print a warning, so the arguments stay as they came.
        return try {
            if (!WindowsArguments::class.java.module.isNativeAccessEnabled) given else afterMainClass(commandLine()) ?: given
        } catch (_: LinkageError) {
            given
        }
    }

    /** What follows the main class on the whole command line of the process; null when it was started in another way. */
    internal fun afterMainClass(all: List<String>): Array<String>? =
        all.indexOf(MAIN_CLASS).takeIf { it >= 0 }?.let { all.drop(it + 1).toTypedArray() }

    /** The command line of this process, split by the rules every Windows program follows. */
    private fun commandLine(): List<String> = Arena.ofConfined().use { arena ->
        val linker = Linker.nativeLinker()
        fun function(library: String, name: String, form: FunctionDescriptor) = linker.downcallHandle(SymbolLookup.libraryLookup(library, arena).find(name).orElseThrow(), form)
        val pointer = ValueLayout.ADDRESS
        val line = function("kernel32", "GetCommandLineW", FunctionDescriptor.of(pointer)).invokeWithArguments() as MemorySegment
        val count = arena.allocate(ValueLayout.JAVA_INT)
        val words = function("shell32", "CommandLineToArgvW", FunctionDescriptor.of(pointer, pointer, pointer)).invokeWithArguments(line, count) as MemorySegment
        if (words == MemorySegment.NULL) return@use emptyList()
        val size = count.get(ValueLayout.JAVA_INT, 0)
        val table = words.reinterpret(pointer.byteSize() * size)
        val said = List(size) { table.getAtIndex(pointer, it.toLong()).reinterpret(Long.MAX_VALUE).getString(0, StandardCharsets.UTF_16LE) }
        function("kernel32", "LocalFree", FunctionDescriptor.of(pointer, pointer)).invokeWithArguments(words)
        said
    }
}
