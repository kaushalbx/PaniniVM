package dev.panini.execution

import dev.panini.execution.external.ExternalCapabilityDispatcher
import dev.panini.execution.memory.FileKriyaMemoryStore
import dev.panini.execution.persistence.FileStateStore
import dev.panini.execution.persistence.StateStore
import java.io.File
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.core.Karaka

/**
 * Optional host safeguards for PVM execution.
 *
 * A null loop budget gives `yāvat ... tāvat` its language-level, condition-controlled
 * semantics: it continues until its condition becomes false or the program breaks.
 * Embedders that execute untrusted programs may install a finite budget without making
 * that budget part of the PVM language definition.
 */
data class ExecutionLimits(
    val maxConditionIterations: Long? = null,
    // Recursion is unbounded in the language; a host may cap the depth of active procedure calls.
    val maxCallDepth: Int? = null,
) {
    init {
        require(maxConditionIterations == null || maxConditionIterations > 0L) {
            "The condition-loop execution budget must be positive when specified."
        }
        require(maxCallDepth == null || maxCallDepth > 0) {
            "The procedure call depth limit must be positive when specified."
        }
    }
}

/**
 * Top-level execution facade and API for PaniniVM.
 * Provides simplified evaluation, session persistence, external capability registration,
 * and capability-based security.
 */
class PaniniVM(
    /** Where sessions are kept. Left out, a temporary folder is used and removed when the program exits. */
    storageDir: File? = null,
    val executionLimits: ExecutionLimits = ExecutionLimits(),
    val defaultScope: ExecutionScope = ExecutionScope(
        capabilities = setOf(
            ExecutionEffect.PURE,
            ExecutionEffect.READ_MEMORY,
            ExecutionEffect.WRITE_MEMORY,
            ExecutionEffect.READ_RESOURCE,
            ExecutionEffect.WRITE_RESOURCE,
        ),
        linguisticServices = dev.panini.derivation.LinguisticActionsInitializer.services(),
        sankhyaRenderer = dev.panini.sankhya.SankhyaCountingFormRenderer(),
    ),
    val executionMetrics: ExecutionMetrics = ExecutionMetrics(),
) {
    private val sessionDir: File = storageDir ?: TemporarySessionFolders.next()
    val store: StateStore = FileStateStore(sessionDir)
    private val kriyaMemoryStore = FileKriyaMemoryStore(sessionDir)
    private val externalDispatcher = ExternalCapabilityDispatcher()

    init {
        dev.panini.dhatupatha.DhatuPathaRegistration.ensureRegistered()
    }

    private val sessionRuntime by lazy {
        SessionRuntime(store, kriyaMemoryStore, externalDispatcher)
    }

    /** Kriyā-centred memory accumulated automatically for this VM session. */
    fun kriyaMemory(sessionKey: String) = sessionRuntime.kriyaMemory(sessionKey)

    fun eval(
        utterance: String,
        sessionKey: String? = null,
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
        isExecutingScript: Boolean = false,
    ): ExecutionResult {
        val kind = if (isExecutingScript) null else try { PvmScript.classify(utterance) }
            // The session reports what the grammar could not read, as a failure with its place.
            catch (_: dev.panini.vyakaranam.parser.PaniniParseException) { null }
        if (kind == PvmSourceKind.SCRIPT) {
            val scriptResults = evalScript(utterance, sessionKey, scope, speaker, listener)
            return scriptResults.lastOrNull()
                ?: ExecutionResult.Success(operation = "panini.evalScript", value = "संसिद्धम्")
        }
        return sessionRuntime.eval(utterance, sessionKey, scope, speaker, listener)
    }

    /** Evaluates a grammatical, pure, truth-valued declarative proposition as a condition. */
    internal fun evalCondition(
        utterance: String,
        sessionKey: String? = null,
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
    ): ExecutionResult = sessionRuntime.eval(
        utterance, sessionKey, scope, speaker, listener, evaluateCondition = true,
    )

    /** Internal AST-native entry point used by the script interpreter. */
    internal fun evalParsed(
        ukti: Ukti,
        sessionKey: String? = null,
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
        evaluateCondition: Boolean = false,
        injectedBindings: Map<Karaka, ExecutionExpression> = emptyMap(),
        persistSession: Boolean = true,
    ): ExecutionResult {
        fun structured(node: dev.panini.vyakaranam.ast.ProgramNode): Boolean = when (node) {
            is dev.panini.vyakaranam.ast.Conditional, is dev.panini.vyakaranam.ast.WhileLoop,
            is dev.panini.vyakaranam.ast.ForEach,
            is dev.panini.vyakaranam.ast.CollectionRelativeAction,
            is dev.panini.vyakaranam.ast.RelativeSelection -> true
            is dev.panini.vyakaranam.ast.Scope -> true
            is dev.panini.vyakaranam.ast.Sequence -> node.statements.any(::structured)
            else -> false
        }
        if (!evaluateCondition && injectedBindings.isEmpty() && structured(ukti.body)) {
            return scriptExecutor.evalProgram(ukti.body, sessionKey, scope, speaker, listener, persistSession)
                .lastOrNull() ?: ExecutionResult.Success("संसिद्धम्", "panini.evalParsed")
        }
        return sessionRuntime.eval(ukti, sessionKey, scope, speaker, listener,
            evaluateCondition, injectedBindings, persistSession)
    }

    /** Executes an utterance in a script's shared discourse without forcing disk persistence. */
    internal fun evalScriptUtterance(
        utterance: String,
        sessionKey: String,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        persistSession: Boolean,
    ): ExecutionResult = sessionRuntime.eval(
        utterance,
        sessionKey,
        scope,
        speaker,
        listener,
        persistSession = persistSession,
    )

    fun resume(
        continuation: Any,
        sessionKey: String? = null,
        scope: ExecutionScope = defaultScope,
    ): ExecutionResult = sessionRuntime.resume(continuation, sessionKey, scope)

    private val scriptExecutor by lazy { PvmScriptExecutor(this) }

    fun evalScript(
        scriptContent: String,
        sessionKey: String? = null,
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
        prakriyaRegistry: PrakriyaRegistry? = null,
        onResult: ((ExecutionResult) -> Unit)? = null,
    ): List<ExecutionResult> = scriptExecutor.evalScript(
        scriptContent, sessionKey = sessionKey, scope = scope, speaker = speaker, listener = listener,
        prakriyaRegistry = prakriyaRegistry, onResult = onResult,
    )

    fun evalProject(
        entryFile: File,
        sessionKey: String? = null,
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
        onResult: ((ExecutionResult) -> Unit)? = null,
    ): List<ExecutionResult> = scriptExecutor.evalProject(entryFile, sessionKey, scope, speaker, listener, onResult)

    internal fun executePrakriyaInvocation(
        invocation: PrakriyaInvocation,
        sessionKey: String,
        scope: ExecutionScope,
        speaker: String,
        listener: String,
        registry: PrakriyaRegistry,
        callerSourceFile: String? = null,
        onResult: ((ExecutionResult) -> Unit)? = null,
        persistSession: Boolean = true,
    ): List<ExecutionResult> = scriptExecutor.executePrakriyaInvocation(
        invocation, sessionKey, scope, speaker, listener, registry, callerSourceFile, onResult, persistSession,
    )

    private val granthaExecutor by lazy { GranthaExecutor(store, externalDispatcher) }

    /**
     * Evaluates canonical, evaluator-free sūtra-grantha source through the
     * public VM facade.
     */
    fun evalGrantha(
        source: String,
        sourceName: String = "grantha",
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
    ): ExecutionResult = granthaExecutor.eval(source, sourceName, scope, speaker, listener)

    fun evalGranthaFile(
        file: File,
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
    ): ExecutionResult = granthaExecutor.evalFile(file, scope, speaker, listener)

    fun evalFile(
        file: File,
        sessionKey: String? = null,
        scope: ExecutionScope = defaultScope,
        speaker: String = "प्रयोक्ता",
        listener: String = "यन्त्रम्",
        onResult: ((ExecutionResult) -> Unit)? = null,
        persistSession: Boolean = sessionKey != null,
    ): List<ExecutionResult> = Documents.within(file.absoluteFile.parentFile) {
        // लेख: a program reads and writes documents beside itself.
        scriptExecutor.evalFile(file, sessionKey, scope, speaker, listener, onResult, persistSession)
    }

    fun loadSession(sessionKey: String): SambhashanaContext? = sessionRuntime.load(sessionKey)

    internal fun runtimeValue(sessionKey: String, name: String): SanskritValue? =
        sessionRuntime.value(sessionKey, name)

    internal fun forkSession(parentKey: String, childKey: String) = sessionRuntime.fork(parentKey, childKey)

    internal fun discardSession(sessionKey: String) = sessionRuntime.discard(sessionKey)

    internal fun returnFromCall(childKey: String, parentKey: String, program: Set<String>) =
        sessionRuntime.returnFromCall(childKey, parentKey, program)

    internal fun sessionNames(sessionKey: String): Set<String> = sessionRuntime.names(sessionKey)

    internal fun <T> withRestoredBinding(sessionKey: String, name: String, persistSession: Boolean, body: () -> T): T =
        sessionRuntime.withRestoredBinding(sessionKey, name, persistSession, body)

    internal fun retainActionResult(sessionKey: String, ukti: dev.panini.vyakaranam.ast.Ukti, value: SanskritValue,
        speaker: String, listener: String, persistSession: Boolean) =
        sessionRuntime.retainActionResult(sessionKey, ukti, value, speaker, listener, persistSession)

    internal fun retainStructuredResult(sessionKey: String, value: SanskritValue, speaker: String,
        listener: String, persistSession: Boolean) =
        sessionRuntime.retainStructuredResult(sessionKey, value, speaker, listener, persistSession)

    fun listSessions(): List<String> = sessionRuntime.listKeys()

    fun checkpointSession(sessionKey: String): SessionCheckpoint = sessionRuntime.checkpoint(sessionKey)

    fun restoreSession(sessionKey: String, checkpoint: SessionCheckpoint) =
        sessionRuntime.restore(sessionKey, checkpoint)

    fun registerExternalCapability(effect: ExecutionEffect, handler: ExternalCapabilityDispatcher.CapabilityHandler) {
        externalDispatcher.register(effect, handler)
    }

}

/** The temporary session folders of VMs given no folder of their own; whichever were made are removed at exit. */
internal object TemporarySessionFolders {
    private val folders = java.util.concurrent.ConcurrentLinkedQueue<File>()

    init {
        Runtime.getRuntime().addShutdownHook(Thread { folders.forEach { runCatching { it.deleteRecursively() } } })
    }

    fun next(): File = File(System.getProperty("java.io.tmpdir"), "paninivm_sessions_" + java.util.UUID.randomUUID())
        .also(folders::add)
}
