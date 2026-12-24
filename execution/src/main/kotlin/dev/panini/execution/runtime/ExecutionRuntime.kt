package dev.panini.execution

import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionExpression
import dev.panini.execution.ExecutionScope
import dev.panini.execution.SanskritValue
import dev.panini.execution.StoredNames
import dev.panini.execution.binding.PhalaReference
import dev.panini.shiksha.Samjna

object ExecutionRuntime {
    fun execute(
        planning: PlanningResult.Planned,
        scope: ExecutionScope,
        environment: ValueEnvironment = scope.environment,
        evaluateCondition: Boolean = false,
    ): Phala {
        val semanticProgram = planning.resolvedProgram
        val executableDisposition = semanticProgram.plans.all {
            it.disposition in setOf(ExecutionDisposition.EXECUTE, ExecutionDisposition.REQUEST_EXECUTION)
        }
        val grammaticalCondition = evaluateCondition && semanticProgram.plans.all {
            it.disposition == ExecutionDisposition.DECLARE &&
                it.requiredEffects == setOf(ExecutionEffect.PURE) &&
                Samjna.SATYA in it.resolved.operation.resultSamjnas
        }
        if (semanticProgram.plans.isNotEmpty() && semanticProgram.plans.all { it.disposition == ExecutionDisposition.RECALL }) {
            return recall(semanticProgram.plans, scope, environment)
        }
        if (!executableDisposition && !grammaticalCondition) {
            val disposition = requireNotNull(semanticProgram.plans.firstOrNull()?.disposition)
            return Phala.Avagata(
                disposition,
                semanticProgram.plans,
                listOf("Understood the utterance as $disposition; no task action was performed."),
            )
        }

        return resume(
            ExecutionContinuation(
                planning,
                nextPlanIndex = 0,
                environment = environment,
                trace = emptyList(),
                lastOutputKind = OutputKind.INTERNAL,
            ),
            scope,
        )
    }

    fun resume(continuation: ExecutionContinuation, scope: ExecutionScope): Phala {
        // The values it starts with, and over them those its own actions give.
        val held = scope.environment.mergedWith(continuation.environment).frozen()
        val values = linkedMapOf<String, SanskritValue>()
        fun current() = held.mergedWith(ValueEnvironment(values.toMap()))
        val localBindings = continuation.localBindings.toMutableMap()
        val participantValues = continuation.participantValues.toMutableMap()
        val trace = continuation.trace.toMutableList()
        var lastOutputKind = continuation.lastOutputKind
        var lastControlSignal: ExecutionControlSignal? = null
        val plans = continuation.planning.resolvedProgram.plans
        for (index in continuation.nextPlanIndex until plans.size) {
            val plan = plans[index]
            if (plan.resolved.operation.controlSignal == ExecutionControlSignal.RETURN_PROCEDURE &&
                scope.procedureBindings?.hasProcedureOwner != true) {
                return Phala.Asiddha(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                    "A procedure return requires an active procedure frame."), trace)
            }
            fun paused() = ExecutionContinuation(
                continuation.planning,
                index,
                current(),
                trace.toList(),
                lastOutputKind,
                localBindings.toMap(),
                participantValues.toMap(),
            )
            when (val authority = AuthorityPolicy.authorize(plan, scope)) {
                AuthorityDecision.Authorized -> Unit
                is AuthorityDecision.NeedsApproval -> return Phala.AnumatiApekshita(
                    plan.invocationId,
                    authority.effects,
                    paused(),
                )
                AuthorityDecision.NeedsAcceptance -> return Phala.SvikaraApekshita(
                    plan.invocationId,
                    plan.speaker,
                    plan.listener,
                    paused(),
                )
                is AuthorityDecision.Denied -> return Phala.Nirasta(plan.invocationId, authority.reason)
            }
            val refreshedContext = plan.resolved.context.copy(
                variables = current().without(setOf(plan.invocationId)).values,
                stateStore = scope.stateStore,
                externalDispatcher = scope.externalDispatcher,
                sutraRegistry = scope.sutraRegistry,
                currentGrantha = scope.currentGrantha,
                operationCatalog = scope.operationCatalog,
                linguisticServices = scope.linguisticServices,
                sankhyaRenderer = scope.sankhyaRenderer,
            )
            val participants = try {
                refreshedContext.historyParticipantValues().mapValues { (_, values) -> values.map { it.historySnapshot() } }
            } catch (failure: IllegalArgumentException) {
                return Phala.Asiddha(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                    failure.message ?: "Invalid action-history participant."), trace)
            }
            unsetStoredName(refreshedContext, scope)?.let { name ->
                return Phala.Asiddha(ExecutionResult.Failure(ExecutionError.INVALID_VALUE, StoredNames.unset(name)), trace)
            }
            when (val result = plan.resolved.operation.action.execute(refreshedContext.withRangeAsMembers(plan.resolved.operation), plan.resolved.operation)) {
                is ExecutionResult.Success -> {
                    if (result.controlSignal != plan.resolved.operation.controlSignal) {
                        val failure = ExecutionResult.Failure(ExecutionError.ACTION_FAILED,
                            "Operation '${plan.resolved.operation.name}' declared control effect " +
                                "${plan.resolved.operation.controlSignal}, but produced ${result.controlSignal}.",
                            result.trace)
                        return Phala.Asiddha(failure, trace + plan.resolved.resolutionTrace + result.trace)
                    }
                    participantValues[plan.invocationId] = participants
                    val typedResult = result.typedValue ?: SanskritValue.of(
                        result.value,
                        plan.resolved.operation.resultSamjnas,
                    )
                    val karmanExpr = plan.resolved.context.bindings[dev.panini.core.Karaka.KARMAN]
                    val sankhyaVals = karmanExpr?.let { plan.resolved.context.resolveSankhyaValues(it) }
                    val secondVal = if (sankhyaVals != null && sankhyaVals.size >= 2 && karmanExpr is dev.panini.execution.ExecutionExpression.Coordination) sankhyaVals[1] else null

                    val oldPhala = values[PhalaReference.KEY] ?: held.values[PhalaReference.KEY]
                    if (secondVal != null) {
                        val surf = scope.sankhyaRenderer.render(secondVal) ?: secondVal.toString()
                        values["पूर्वफल"] = dev.panini.execution.SanskritValue.Sankhya(secondVal, surf)
                    } else if (oldPhala != null) {
                        values["पूर्वफल"] = oldPhala
                    }
                    values[PhalaReference.KEY] = typedResult
                    values[plan.invocationId] = typedResult
                    val bindingKaraka = plan.resolved.operation.resultBindingKaraka
                    val bindingName = bindingKaraka
                        ?.let(plan.resolved.context.bindings::get)
                        ?.bindingName()
                    if (bindingName != null) {
                        values[bindingName] = typedResult
                        localBindings[bindingName] = typedResult
                        trace += "Bound result to local name '$bindingName'."
                    }
                    trace += plan.resolved.resolutionTrace + result.trace
                    lastOutputKind = result.outputKind
                    lastControlSignal = result.controlSignal
                    if (result.controlSignal != null) break
                }
                else -> return Phala.Asiddha(result, trace + result.trace)
            }
        }
        val invocationIds = continuation.planning.resolvedProgram.plans.mapTo(mutableSetOf()) { it.invocationId }
        val results = ValueEnvironment(buildMap { invocationIds.forEach { id -> (values[id] ?: held.values[id])?.let { put(id, it) } } })
        return Phala.Siddha(
            results.displayValues(),
            results.samjnas(),
            trace,
            results.values,
            localBindings,
            outputKind = lastOutputKind,
            controlSignal = lastControlSignal,
            participantValues = participantValues,
        )
    }
}

/**
 * A past-tense statement (लिट्, लङ्, लुङ्) asserts that an action was done. Nothing is computed: each clause finds the
 * latest remembered action with the same identity (dhātu, upasargas, sanādi) whose participants agree with every role the
 * statement names, and its
 * remembered phala is the result. A clause with no such action fails: the statement is not true of this session.
 */
private fun recall(plans: List<ExecutionPlan>, scope: ExecutionScope, environment: ValueEnvironment): Phala {
    val values = linkedMapOf<String, String>()
    val typed = linkedMapOf<String, SanskritValue>()
    val samjnas = linkedMapOf<String, Set<Samjna>>()
    val trace = mutableListOf<String>()
    for (plan in plans) {
        val context = plan.resolved.context.copy(variables = scope.environment.mergedWith(environment).values + typed)
        val participants = try {
            context.historyParticipantValues().mapValues { (_, list) -> list.map { it.historySnapshot() } }
        } catch (failure: IllegalArgumentException) {
            return Phala.Asiddha(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                failure.message ?: "Invalid participant of a recalled action."), trace)
        }
        val invocation = plan.resolved.invocation
        val match = scope.memory.entries.lastOrNull { entry ->
            val identity = entry.frame.kriya?.actionIdentity
            entry.phala != null && identity != null && identity.dhatupathaId == invocation.dhatu.id &&
                identity.upasargas.toSet() == invocation.grammaticalFeatures.upasargaIdentities &&
                identity.sanadi.toSet() == invocation.grammaticalFeatures.sanadiIdentities &&
                // Every role the statement names must match; a role it leaves unsaid (the listener as agent of a
                // लोट् command) is not contradicted.
                participants.all { (role, stated) -> entry.participants[role] == stated }
        } ?: return Phala.Asiddha(ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
            "एषा क्रिया पूर्वं न कृता। (No completed '${invocation.dhatu.upadesha}' action with these participants is remembered; " +
                "a past-tense statement only recalls (use लोट् to perform it))"), trace)
        val phala = requireNotNull(match.phala)
        typed[plan.invocationId] = phala
        values[plan.invocationId] = phala.toDisplayText()
        samjnas[plan.invocationId] = phala.samjnas
        trace += "Recalled ${match.frame.id.value} (turn ${match.turn}) for ${plan.invocationId}."
    }
    return Phala.Siddha(values, samjnas, trace, typed, metadata = mapOf(RECALL_METADATA to "true"))
}

/** Marks a result recalled from memory, which is not itself a new action to remember. */
const val RECALL_METADATA = "panini.recall"

/**
 * A participant that names a stored-into variable ([ExecutionScope.storedNames]) which holds nothing yet, and so stands
 * only as the text of its name. The locus is left out: it is where स्थापय puts the value.
 */
private fun unsetStoredName(context: ExecutionContext, scope: ExecutionScope): String? {
    if (scope.storedNames.isEmpty()) return null
    fun names(expression: ExecutionExpression): List<String> = when (expression) {
        is ExecutionExpression.Pada -> listOfNotNull(expression.prakriti.takeIf { name ->
            name in scope.storedNames && name !in context.variables &&
                (expression.value == null || (expression.value as? SanskritValue.Shabda)?.text == name)
        })
        is ExecutionExpression.Coordination -> expression.members.flatMap(::names)
        else -> emptyList()
    }
    return context.bindings.filterKeys { it != dev.panini.core.Karaka.ADHIKARANA }.values.flatMap(::names).firstOrNull()
}
