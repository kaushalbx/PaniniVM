package dev.panini.execution

import dev.panini.dhatupatha.DhatuPathaRegistration
import dev.panini.sankhya.PrimitiveSankhya
import dev.panini.sankhya.SankhyaVacana
import dev.panini.core.Vacana

/**
 * Works out a condition or a value from what a held program knows, apart from that program: nothing the program has is changed, and
 * nothing outside is read or written. A debugger asks it for conditional breakpoints and for the values a person types.
 */
class HeldProgram {
    private val vm by lazy { PaniniVM() }
    private var asked = 0

    /** Whether [condition], written as after यदि, holds with [values]. Fails, with the reason, where it cannot be judged. */
    fun holds(condition: String, values: Map<String, SanskritValue>): Result<Boolean> = runCatching {
        var held: Boolean? = null
        val observer = object : ExecutionObserver {
            override fun conditionJudged(condition: JudgedCondition) { held = condition.held }
        }
        val written = condition.trim().removeSuffix("।").trim().removePrefix("यदि ").trim()
        require(written.isNotEmpty()) { "No condition is written." }
        val results = run("यदि $written तर्हि शून्य + सुँ असँ + लट् + तिप् ।", values, observer) { it }
        held ?: error(failure(results) ?: "This is not a condition.")
    }

    /** The value [text] stands for: a name, a word or number, digits, or a sentence that works something out. */
    fun value(text: String, values: Map<String, SanskritValue>): Result<SanskritValue> = runCatching {
        val asked = text.trim().removeSuffix("।").trim()
        require(asked.isNotEmpty()) { "No value is written." }
        val name = asked.substringBefore('+').trim()
        if ('+' !in asked || (asked.count { it == '+' } == 1 && name in values)) values[name]?.let { return@runCatching it }
        digits(asked)?.let { return@runCatching SanskritValue.Sankhya(it, renderSankhyaResult(it) ?: "$it") }
        if ('+' in asked) return@runCatching run("$asked ।", values) { results ->
            failure(results)?.let(::error)
            results.filterIsInstance<ExecutionResult.Success>().lastOrNull()?.typedValue ?: error("This gives no value.")
        }
        // A number below twenty takes its own number: त्रि + शस्.
        val ending = when (PrimitiveSankhya.fromAnnotatedPratipadika(asked)?.value?.let(SankhyaVacana::requiredFor)) {
            Vacana.DVIVACANA -> "औट्"
            Vacana.BAHUVACANA -> "शस्"
            else -> "अम्"
        }
        keyed(values) { key ->
            failure(vm.evalScript("$asked + $ending $PLACE + ङि स्था + णिच् + लोट् + सिप् ।", sessionKey = key, scope = quiet(null)))?.let(::error)
            vm.runtimeValue(key, PLACE) ?: error("$asked is not a value.")
        }
    }

    private fun digits(text: String): Long? = text.map { if (it in '०'..'९') '0' + (it - '०') else it }.joinToString("")
        .takeIf { shown -> shown.isNotEmpty() && shown.all { it in '0'..'9' } }?.toLongOrNull()

    private fun failure(results: List<ExecutionResult>): String? = results.firstNotNullOfOrNull {
        when (it) {
            is ExecutionResult.Failure -> it.message
            is ExecutionResult.Success -> null
            else -> "Only a condition or a value can be worked out here, not an action."
        }
    }

    private fun <T> run(source: String, values: Map<String, SanskritValue>, observer: ExecutionObserver? = null, read: (List<ExecutionResult>) -> T): T =
        keyed(values) { read(vm.evalScript(source, sessionKey = it, scope = quiet(observer))) }

    /** Nothing beyond pure operations is permitted, so a sentence that would ask for input or write a file is refused. */
    private fun quiet(observer: ExecutionObserver?) = ExecutionScope(capabilities = setOf(ExecutionEffect.PURE),
        operationCatalog = DhatuPathaRegistration.operationCatalog, observer = observer)

    @Synchronized private fun <T> keyed(values: Map<String, SanskritValue>, use: (String) -> T): T {
        val key = "held-${asked++}"
        try {
            values.forEach { (name, value) ->
                if (name == "फल") vm.retainStructuredResult(key, value, SPEAKER, LISTENER, false)
                else vm.keepValue(key, name, value, SPEAKER, LISTENER, false)
            }
            return use(key)
        } finally { vm.discardSession(key) }
    }

    private companion object {
        const val PLACE = "मान"
        const val SPEAKER = "प्रयोक्ता"
        const val LISTENER = "यन्त्रम्"
    }
}
