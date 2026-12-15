package dev.panini.vyakaranam.ast

interface ProgramNodeVisitor<out R> {
    fun visitInvocation(node: Invocation): R
    fun visitSequence(node: Sequence): R
    fun visitConditional(node: Conditional): R
    fun visitQuotation(node: Quotation): R
    fun visitRepeat(node: Repeat): R
    fun visitRecurrence(node: Recurrence): R
    fun visitWhileLoop(node: WhileLoop): R
    fun visitForEach(node: ForEach): R
    fun visitCollectionRelativeAction(node: CollectionRelativeAction): R
    fun visitQuantifiedCollectionPredicate(node: QuantifiedCollectionPredicate): R
    fun visitRelativeSelection(node: RelativeSelection): R
    fun visitPipeline(node: Pipeline): R
    fun visitPrakriya(node: Prakriya): R
    fun visitScope(node: Scope): R
}

fun <R> ProgramNode.accept(visitor: ProgramNodeVisitor<R>): R = when (this) {
    is Invocation -> visitor.visitInvocation(this)
    is Sequence -> visitor.visitSequence(this)
    is Conditional -> visitor.visitConditional(this)
    is Quotation -> visitor.visitQuotation(this)
    is Repeat -> visitor.visitRepeat(this)
    is Recurrence -> visitor.visitRecurrence(this)
    is WhileLoop -> visitor.visitWhileLoop(this)
    is ForEach -> visitor.visitForEach(this)
    is CollectionRelativeAction -> visitor.visitCollectionRelativeAction(this)
    is QuantifiedCollectionPredicate -> visitor.visitQuantifiedCollectionPredicate(this)
    is RelativeSelection -> visitor.visitRelativeSelection(this)
    is Pipeline -> visitor.visitPipeline(this)
    is Prakriya -> visitor.visitPrakriya(this)
    is Scope -> visitor.visitScope(this)
}

/** Direct structural children in source order. */
fun ProgramNode.children(): List<ProgramNode> = accept(ProgramNodeChildren)

/**
 * Visits this node and all of its descendants in depth-first source order.
 *
 * When [expandRepeats] is true, a repeat body is visited once per iteration.
 * Conditional alternatives remain structural alternatives; choosing a branch
 * is an execution concern rather than an AST traversal concern.
 * [includeLoopConditions] includes tests for grammatical analysis. The default
 * binding projection leaves tests to the loop orchestrator, as before.
 */
fun ProgramNode.depthFirst(
    expandRepeats: Boolean = false,
    includeLoopConditions: Boolean = false,
): kotlin.sequences.Sequence<ProgramNode> = sequence {
    yield(this@depthFirst)
    val structuralChildren = if (includeLoopConditions && this@depthFirst is WhileLoop)
        listOf(condition) + conjuncts + children() else children()
    if (expandRepeats && this@depthFirst is Repeat) {
        repeat(count) {
            yieldAll(body.depthFirst(expandRepeats = true, includeLoopConditions = includeLoopConditions))
        }
    } else {
        structuralChildren.forEach { child ->
            yieldAll(child.depthFirst(expandRepeats, includeLoopConditions))
        }
    }
}

private object ProgramNodeChildren : ProgramNodeVisitor<List<ProgramNode>> {
    override fun visitInvocation(node: Invocation): List<ProgramNode> = emptyList()
    override fun visitSequence(node: Sequence): List<ProgramNode> = node.statements
    override fun visitConditional(node: Conditional): List<ProgramNode> =
        if (node.relation == ConditionalRelation.FALLBACK) listOfNotNull(node.consequent, node.alternate)
        else listOf(node.condition) + node.conjuncts + listOfNotNull(node.consequent, node.alternate)
    override fun visitQuotation(node: Quotation): List<ProgramNode> = listOf(node.reporting)
    override fun visitRepeat(node: Repeat): List<ProgramNode> = listOf(node.body)
    override fun visitRecurrence(node: Recurrence): List<ProgramNode> = listOf(node.body)
    override fun visitForEach(node: ForEach): List<ProgramNode> = listOf(node.body)
    override fun visitCollectionRelativeAction(node: CollectionRelativeAction): List<ProgramNode> =
        listOfNotNull(node.actionInvocation(), node.continuation)
    override fun visitQuantifiedCollectionPredicate(node: QuantifiedCollectionPredicate): List<ProgramNode> =
        listOf(node.predicate)
    override fun visitRelativeSelection(node: RelativeSelection): List<ProgramNode> = node.predicates + node.main
    override fun visitWhileLoop(node: WhileLoop): List<ProgramNode> =
        listOfNotNull(node.body, node.exhausted, node.resultTarget)
    override fun visitPipeline(node: Pipeline): List<ProgramNode> = emptyList()
    override fun visitPrakriya(node: Prakriya): List<ProgramNode> = node.body
    override fun visitScope(node: Scope): List<ProgramNode> = node.body
}

open class ProgramNodeTransformer : ProgramNodeVisitor<ProgramNode> {
    fun transform(node: ProgramNode): ProgramNode = node.accept(this)

    override fun visitInvocation(node: Invocation): ProgramNode = node

    override fun visitSequence(node: Sequence): ProgramNode =
        node.statements.map(::transform).let { if (same(it, node.statements)) node else node.copy(statements = it) }

    override fun visitConditional(node: Conditional): ProgramNode = if (node.relation == ConditionalRelation.FALLBACK) {
        // The attempt is both condition and consequent: transform it once.
        transform(node.consequent).let { attempt ->
            val alternate = node.alternate?.let(::transform)
            if (attempt === node.consequent && attempt === node.condition && alternate === node.alternate) node
            else node.copy(condition = attempt, consequent = attempt, alternate = alternate)
        }
    } else {
        val condition = transform(node.condition)
        val conjuncts = node.conjuncts.map { transform(it) as Invocation }
        val consequent = transform(node.consequent)
        val alternate = node.alternate?.let(::transform)
        if (condition === node.condition && same(conjuncts, node.conjuncts) && consequent === node.consequent && alternate === node.alternate) node
        else node.copy(condition = condition, conjuncts = conjuncts, consequent = consequent, alternate = alternate)
    }

    override fun visitQuotation(node: Quotation): ProgramNode =
        transform(node.reporting).let { if (it === node.reporting) node else node.copy(reporting = it) }

    override fun visitRepeat(node: Repeat): ProgramNode =
        transform(node.body).let { if (it === node.body) node else node.copy(body = it) }

    override fun visitRecurrence(node: Recurrence): ProgramNode =
        transform(node.body).let { if (it === node.body) node else node.copy(body = it) }

    override fun visitForEach(node: ForEach): ProgramNode =
        transform(node.body).let { if (it === node.body) node else node.copy(body = it) }

    override fun visitCollectionRelativeAction(node: CollectionRelativeAction): ProgramNode =
        node.continuation?.let(::transform).let { if (it === node.continuation) node else node.copy(continuation = it) }

    override fun visitQuantifiedCollectionPredicate(node: QuantifiedCollectionPredicate): ProgramNode =
        (transform(node.predicate) as Invocation).let { if (it === node.predicate) node else node.copy(predicate = it) }

    override fun visitRelativeSelection(node: RelativeSelection): ProgramNode {
        val predicates = node.predicates.map { transform(it) as Invocation }
        val main = transform(node.main)
        return if (same(predicates, node.predicates) && main === node.main) node
        else node.copy(predicates = predicates, main = main)
    }

    override fun visitWhileLoop(node: WhileLoop): ProgramNode {
        val body = transform(node.body)
        val exhausted = node.exhausted?.let(::transform)
        val resultTarget = node.resultTarget?.let(::transform)
        return if (body === node.body && exhausted === node.exhausted && resultTarget === node.resultTarget) node
        else node.copy(body = body, exhausted = exhausted, resultTarget = resultTarget)
    }

    override fun visitPipeline(node: Pipeline): ProgramNode = node

    override fun visitPrakriya(node: Prakriya): ProgramNode =
        node.body.map(::transform).let { if (same(it, node.body)) node else node.copy(body = it) }

    override fun visitScope(node: Scope): ProgramNode =
        node.body.map(::transform).let { if (same(it, node.body)) node else node.copy(body = it) }

    /** An unchanged subtree keeps its identity, so identity-keyed caches (the sentence analysis) still hit. */
    private fun same(a: List<*>, b: List<*>) = a.size == b.size && a.indices.all { a[it] === b[it] }
}
