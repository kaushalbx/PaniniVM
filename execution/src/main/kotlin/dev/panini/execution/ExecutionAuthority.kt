package dev.panini.execution

import dev.panini.execution.external.ExternalCapabilityDispatcher
import dev.panini.execution.persistence.StateStore
import dev.panini.sutra.runtime.GranthaId
import dev.panini.sutra.runtime.SutraGranthaRegistry


/** Capabilities and trusted identities supplied by the host. */
data class ExecutionScope(
    val capabilities: Set<ExecutionEffect> = setOf(ExecutionEffect.PURE),
    val environment: ValueEnvironment = ValueEnvironment(),
    val stateStore: StateStore? = null,
    val externalDispatcher: ExternalCapabilityDispatcher? = null,
    val sutraRegistry: SutraGranthaRegistry? = null,
    val currentGrantha: GranthaId? = null,
    val operationCatalog: OperationCatalog = dev.panini.dhatupatha.DhatuPathaRegistration.operationCatalog,
    val linguisticServices: LinguisticServices = LinguisticServices(),
    val sankhyaRenderer: SankhyaResultRenderer = SankhyaResultRenderer { value ->
        SankhyaResultRenderer.defaultRenderer.render(value)
    },
    val authorizedSpeakers: Set<String> = emptySet(),
    val acceptedInvocations: Set<String> = emptySet(),
    val prakriyaRegistry: PrakriyaRegistry? = null,
    val procedureBindings: ProcedureLocalBindings? = null,
    /** Completed actions of this session, read by a past-tense statement (RECALL). */
    val memory: dev.panini.execution.memory.KriyaMemory = dev.panini.execution.memory.KriyaMemory(),
    /** The names the program stores into ([StoredNames]): reading one before it holds a value fails. */
    val storedNames: Set<String> = emptySet(),
    /**
     * Asks the host to permit a suspended action where it stands: the scope to go on with, or null to refuse. The
     * action then completes in its own sentence, so the loop or procedure around it goes on too. Without it, the
     * suspension is returned as a result.
     */
    val requestAuthority: ((ExecutionResult) -> ExecutionScope?)? = null,
    /** Watches the program run, for a debugger or a test runner. */
    val observer: ExecutionObserver? = null,
)

sealed interface AuthorityDecision {
    data object Authorized : AuthorityDecision
    data class NeedsApproval(val effects: Set<ExecutionEffect>) : AuthorityDecision
    data object NeedsAcceptance : AuthorityDecision
    data class Denied(val reason: String) : AuthorityDecision
}

object AuthorityPolicy {
    fun authorize(plan: ExecutionPlan, scope: ExecutionScope): AuthorityDecision {
        when (plan.disposition) {
            ExecutionDisposition.EXECUTE ->
                if (scope.authorizedSpeakers.isNotEmpty() && plan.speaker !in scope.authorizedSpeakers) {
                    return AuthorityDecision.Denied(
                        "Speaker ${plan.speaker} is not authorized to command listener ${plan.listener}.",
                    )
                }
            ExecutionDisposition.REQUEST_EXECUTION ->
                if (plan.invocationId !in scope.acceptedInvocations) return AuthorityDecision.NeedsAcceptance
            else -> Unit
        }
        val missing = plan.requiredEffects - scope.capabilities
        return if (missing.isEmpty()) AuthorityDecision.Authorized else AuthorityDecision.NeedsApproval(missing)
    }
}
