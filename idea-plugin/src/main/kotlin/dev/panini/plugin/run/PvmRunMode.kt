package dev.panini.plugin.run

/** How a run configuration runs its program. */
enum class PvmRunMode(val label: String, private val suffix: String) {
    VM("Interpreter, inside the IDE", ""),
    CLI("Interpreter, in a process of its own", " (separate process)"),
    COMPILED("Compiled to bytecode, in a process of its own", " (compiled)"),
    TEST("Tests: judge the भवेत् checks of a file or folder", " (tests)");

    fun name(target: String): String = target + suffix

    override fun toString(): String = label
}
