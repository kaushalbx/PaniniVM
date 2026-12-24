package dev.panini.compiler

import dev.panini.execution.semanticallyEquals

import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionDiagnostic
import dev.panini.execution.SanskritValue
import dev.panini.vyakaranam.ast.DocumentSourceSpan

/** Backend helper for explicit value IR comparisons. */
internal object CompilerValueOperations {
    @JvmStatic
    fun foldNumericOperands(values: Array<SanskritValue>, groups: String, operator: String,
        minimumOperands: Int = 1): SanskritValue {
        require(minimumOperands > 0) { "Numeric folding requires a positive operand minimum." }
        require(values.size == groups.length && groups.all { it == '0' || it == '1' }) { "Invalid operand group flags." }
        val operands = values.flatMapIndexed { index, value -> expandParticipant(value, groups[index] == '1') }
        if (operands.size < minimumOperands) throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
            "Numeric folding requires at least $minimumOperands number operands.")
        val operation = ArithmeticOperator.valueOf(operator)
        // Every input is a number, a single remembered participant too.
        operands.forEach { if (it !is SanskritValue.Rational) wholeNumber(it) }
        return operands.drop(1).fold(operands.first()) { left, right ->
            when (operation) {
                ArithmeticOperator.ADD -> add(left, right)
                ArithmeticOperator.SUBTRACT -> subtract(left, right)
                ArithmeticOperator.MULTIPLY -> multiply(left, right)
                // One fraction among the operands makes every division exact.
                ArithmeticOperator.DIVIDE -> if (operands.any { it is SanskritValue.Rational }) divideExactly(left, right) else divide(left, right)
                ArithmeticOperator.REMAINDER -> remainder(left, right)
                else -> throw IllegalArgumentException("Unsupported numeric-fold operator: $operation")
            }
        }
    }

    @JvmStatic
    fun packOperands(values: Array<SanskritValue>, groups: String): SanskritValue {
        val operands = packParticipantGroup(values, groups).elements
        return if (operands.size == 1) operands.single() else SanskritValue.Suchi(operands)
    }

    @JvmStatic
    fun packParticipantGroup(values: Array<SanskritValue>, groups: String): SanskritValue.Gana {
        require(values.size == groups.length && groups.all { it == '0' || it == '1' }) { "Invalid operand group flags." }
        val operands = values.flatMapIndexed { index, value -> expandParticipant(value, groups[index] == '1') }
        if (operands.isEmpty()) throw CompiledPaniniExecutionException(dev.panini.execution.ExecutionError.INVALID_VALUE,
            "Operand packing requires at least one participant.")
        return SanskritValue.Gana(operands)
    }

    fun expandParticipant(value: SanskritValue, group: Boolean): List<SanskritValue> =
        if (!group) listOf(value) else (value as? SanskritValue.Gana)?.elements
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "Participant expansion requires a grammatical group wrapper.")
    @JvmStatic
    fun listSnapshot(written: SanskritValue): SanskritValue = dev.panini.execution.membersOf(written)
        ?: throw collectionError(dev.panini.execution.CollectionDiagnostics.notACollection())
    @JvmStatic
    fun checkNumericProhibition(left: SanskritValue, right: SanskritValue) {
        if (left is SanskritValue.Sankhya && right is SanskritValue.Sankhya && left.value == right.value) {
            throw CompiledPaniniExecutionException(ExecutionError.ACTION_FAILED,
                "निषेध-प्रतिषेधः: Numeric procedure prohibition triggered.")
        }
    }

    @JvmStatic
    fun requireArgumentKind(value: SanskritValue, kind: String) {
        requireValueKind(value, kind, "argument")
    }

    @JvmStatic
    fun requireArgumentKind(
        value: SanskritValue,
        kind: String,
        diagnosticCode: String,
        diagnosticMessage: String,
        spanStart: Int,
        spanEndExclusive: Int,
        offendingText: String,
    ) {
        val diagnostic = diagnosticCode.takeIf { it.isNotEmpty() }?.let {
            ExecutionDiagnostic(
                code = it,
                message = diagnosticMessage,
                span = if (spanStart >= 0 && spanEndExclusive >= spanStart)
                    DocumentSourceSpan(spanStart, spanEndExclusive) else null,
                offendingText = offendingText,
            )
        }
        requireValueKind(value, kind, "argument", diagnostic)
    }

    @JvmStatic
    fun requireResultKind(value: SanskritValue, kind: String) {
        requireValueKind(value, kind, "result")
    }

    private fun requireValueKind(
        value: SanskritValue,
        kind: String,
        role: String,
        diagnostic: ExecutionDiagnostic? = null,
    ) {
        val valid = when (CompilerValueKind.valueOf(kind)) {
            CompilerValueKind.VALUE, CompilerValueKind.UNKNOWN -> true
            CompilerValueKind.NUMBER -> dev.panini.execution.OperationValueType.NUMBER.accepts(value)
            CompilerValueKind.ORDINAL -> value is SanskritValue.Purana
            CompilerValueKind.BOOLEAN -> value is SanskritValue.Satya
            CompilerValueKind.TEXT -> value is SanskritValue.Shabda
            CompilerValueKind.LIST -> dev.panini.execution.OperationValueType.COLLECTION.accepts(value)
            CompilerValueKind.RECORD -> value is SanskritValue.Rupa
            CompilerValueKind.RANGE -> value is SanskritValue.Range
        }
        if (!valid) throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE,
            diagnostic?.message ?: "Procedure $role requires $kind, not ${value::class.simpleName}.",
            diagnostic = diagnostic,
        )
    }

    @JvmStatic
    fun randomActiveRange(value: SanskritValue, excluded: SanskritValue?): SanskritValue {
        val range = value as? SanskritValue.Range ?: throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE, "Choice requires a preceding सीमा declaration.")
        return if (excluded == null) PaniniRuntime.randomRange(range.minimum.value, range.maximum.value)
            else PaniniRuntime.randomRangeExcluding(excluded, range.minimum.value, range.maximum.value)
    }

    @JvmStatic
    fun listSum(value: SanskritValue): SanskritValue {
        return dev.panini.execution.sumNumericCollection(value) { dev.panini.execution.renderSankhyaResult(it) }
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "Member summation requires valid numeric members and a representable result.")
    }

    /** What a यद् clause tests for one member of [source] (a kośa key tests its value). */
    @JvmStatic
    fun memberValue(source: SanskritValue, member: SanskritValue): SanskritValue = dev.panini.execution.testedMember(source, member)

    @JvmStatic
    fun valueUnderKey(member: SanskritValue, key: SanskritValue): SanskritValue =
        dev.panini.execution.valueUnderKey(member, key.toDisplayText())

    /** सूच्याः घातः: the product of a list's numbers. */
    @JvmStatic
    fun listProduct(value: SanskritValue): SanskritValue {
        val items = dev.panini.execution.membersOf(value)?.items ?: throw collectionError(dev.panini.execution.CollectionDiagnostics.notACollection())
        return items.fold(numeric(1L) as SanskritValue) { acc, item -> multiply(acc, item) }
    }

    @JvmStatic
    fun listNumberMemberSum(value: SanskritValue): SanskritValue {
        if (value is SanskritValue.Range) return listNumberMemberSum(requireNotNull(dev.panini.execution.membersOf(value)))
        if (value !is SanskritValue.Suchi) throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE, "Member summation requires one list as its genitive whole.")
        return listSum(value)
    }

    @JvmStatic
    fun renderText(values: Array<SanskritValue>): SanskritValue =
        SanskritValue.Shabda(values.joinToString(" ") { it.toDisplayText() }).also { PaniniRuntime.emitConsole(it.text) }

    @JvmStatic
    fun isEven(value: SanskritValue): SanskritValue = SanskritValue.Satya(number(value) % 2L == 0L)

    @JvmStatic
    fun booleanize(value: SanskritValue): Boolean = (value as? SanskritValue.Satya)?.boolean
        ?: throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE,
            "A compiled condition must produce सत्य/असत्य.",
        )

    @JvmStatic
    fun cardinalize(value: SanskritValue): SanskritValue {
        val number = number(value)
        val word = dev.panini.sankhya.SankhyaGenerator().cardinal(number).final.surface
        return SanskritValue.Sankhya(number, word)
    }

    private fun fraction(operation: dev.panini.execution.Fractions.Operation, left: SanskritValue, right: SanskritValue): SanskritValue {
        if (dev.panini.execution.Fractions.parts(left) == null || dev.panini.execution.Fractions.parts(right) == null)
            throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "सङ्ख्या अपेक्षिता। (A sum or product is of numbers.)")
        if (operation == dev.panini.execution.Fractions.Operation.DIVIDE && dev.panini.execution.Fractions.parts(right)!!.first.signum() == 0)
            throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "शून्येन भागः न सम्भवति। (Division by zero.)")
        return dev.panini.execution.Fractions.combine(operation, left, right)
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "सङ्ख्या अतिमहती। (The number is too large.)")
    }

    /** भिन्न: the exact fraction, whole numbers included. */
    @JvmStatic
    fun divideExactly(left: SanskritValue, right: SanskritValue): SanskritValue =
        fraction(dev.panini.execution.Fractions.Operation.DIVIDE, left, right)

    @JvmStatic
    fun add(left: SanskritValue, right: SanskritValue): SanskritValue = combined(dev.panini.execution.Fractions.Operation.ADD, left, right)

    @JvmStatic
    fun subtract(left: SanskritValue, right: SanskritValue): SanskritValue = combined(dev.panini.execution.Fractions.Operation.SUBTRACT, left, right)

    @JvmStatic
    fun multiply(left: SanskritValue, right: SanskritValue): SanskritValue = combined(dev.panini.execution.Fractions.Operation.MULTIPLY, left, right)

    /** Small whole numbers, nearly all there are, in machine arithmetic; past its range, and for a fraction (भिन्न), exactly. */
    private fun combined(operation: dev.panini.execution.Fractions.Operation, left: SanskritValue, right: SanskritValue): SanskritValue {
        if (left is SanskritValue.Sankhya && right is SanskritValue.Sankhya) {
            val small = try {
                when (operation) {
                    dev.panini.execution.Fractions.Operation.ADD -> Math.addExact(left.value, right.value)
                    dev.panini.execution.Fractions.Operation.SUBTRACT -> Math.subtractExact(left.value, right.value)
                    else -> Math.multiplyExact(left.value, right.value)
                }.takeIf { it != Long.MIN_VALUE }
            } catch (_: ArithmeticException) { null }
            if (small != null) return numeric(small)
        }
        return fraction(operation, left, right)
    }

    @JvmStatic
    fun divide(left: SanskritValue, right: SanskritValue): SanskritValue =
        if (left is SanskritValue.Rational || right is SanskritValue.Rational) divideExactly(left, right)
        else wholeDivision(left, right, remainder = false)

    @JvmStatic
    fun remainder(left: SanskritValue, right: SanskritValue): SanskritValue {
        if (left is SanskritValue.Rational || right is SanskritValue.Rational)
            throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "शेषः पूर्णसङ्ख्यानाम् एव। (A remainder is of whole numbers.)")
        return wholeDivision(left, right, remainder = true)
    }

    private fun wholeDivision(left: SanskritValue, right: SanskritValue, remainder: Boolean): SanskritValue {
        wholeNumber(left)
        if (wholeNumber(right).signum() == 0) throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
            if (remainder) "Modulo by zero (शून्य) is undefined." else "Division by zero (शून्य) is undefined.")
        return dev.panini.execution.Fractions.divide(left, right, remainder) ?: throw tooLarge()
    }

    private fun wholeNumber(value: SanskritValue): java.math.BigInteger = dev.panini.execution.Fractions.wholeOf(value)
        ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
            "Numeric operation requires an integer value, but received ${value::class.simpleName}.")

    private fun tooLarge() = CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "सङ्ख्या अतिमहती। (The number is too large.)")

    /** A whole number past the range of an operation that has no larger form is a failure a program can catch. */
    private inline fun whole(work: () -> Long): Long = try { work() } catch (_: ArithmeticException) { throw tooLarge() }

    @JvmStatic
    fun minimum(left: SanskritValue, right: SanskritValue): SanskritValue = numeric(minOf(number(left), number(right)))

    @JvmStatic
    fun power(left: SanskritValue, right: SanskritValue): SanskritValue {
        wholeNumber(left)
        val exponent = number(right)
        require(exponent in 0..Int.MAX_VALUE.toLong()) { "Compiler exponent is unsupported: $exponent" }
        return dev.panini.execution.Fractions.power(left, exponent) ?: throw tooLarge()
    }

    @JvmStatic
    fun scaleDouble(value: SanskritValue): SanskritValue = add(value, value)

    @JvmStatic
    fun exactSquareRoot(value: SanskritValue): SanskritValue {
        val number = number(value)
        if (number < 0L) {
            throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE,
                "Square root of negative number $number is undefined.",
            )
        }
        val root = kotlin.math.sqrt(number.toDouble()).toLong()
        if ((root > 0L && root > Long.MAX_VALUE / root) || root * root != number) {
            throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE,
                "Square root of $number is not an exact integer in the current Sanskrit number model.",
            )
        }
        return numeric(root)
    }

    @JvmStatic
    fun hypotenuse(left: SanskritValue, right: SanskritValue): SanskritValue {
        val first = number(left)
        val second = number(right)
        val squared = whole { Math.addExact(Math.multiplyExact(first, first), Math.multiplyExact(second, second)) }
        return exactSquareRoot(numeric(squared))
    }

    @JvmStatic
    fun equal(left: SanskritValue, right: SanskritValue): Boolean = left.semanticallyEquals(right)

    @JvmStatic
    fun notEqual(left: SanskritValue, right: SanskritValue): Boolean = !left.semanticallyEquals(right)

    @JvmStatic
    fun lessThan(left: SanskritValue, right: SanskritValue): Boolean = !absent(left, right) && numericOrder(left, right) < 0

    @JvmStatic
    fun lessThanOrEqual(left: SanskritValue, right: SanskritValue): Boolean = numericOrder(left, right) <= 0

    @JvmStatic
    fun greaterThan(left: SanskritValue, right: SanskritValue): Boolean = !absent(left, right) && numericOrder(left, right) > 0

    @JvmStatic
    fun greaterThanOrEqual(left: SanskritValue, right: SanskritValue): Boolean = numericOrder(left, right) >= 0

    /** लोप, the superlative of an empty group, stands in no order. */
    private fun absent(left: SanskritValue, right: SanskritValue) = left == SanskritValue.Lopa || right == SanskritValue.Lopa

    @JvmStatic
    fun listLeast(value: SanskritValue): SanskritValue =
        dev.panini.execution.superlativeOf(value, dev.panini.execution.CopularPredicate.LESS_THAN)

    @JvmStatic
    fun listGreatest(value: SanskritValue): SanskritValue =
        dev.panini.execution.superlativeOf(value, dev.panini.execution.CopularPredicate.GREATER_THAN)

    private fun numericOrder(left: SanskritValue, right: SanskritValue): Int =
        dev.panini.execution.compareNumericValues(left, right)
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
                "Ordering requires two defined numeric values.")

    @JvmStatic
    fun listEmptied(value: SanskritValue): SanskritValue = typedList(emptyList(), value)

    @JvmStatic
    fun listOnlyMember(value: SanskritValue): SanskritValue = selected(value, dev.panini.core.Vacana.EKAVACANA)

    @JvmStatic
    fun listOnlyPair(value: SanskritValue): SanskritValue = selected(value, dev.panini.core.Vacana.DVIVACANA)

    private fun selected(value: SanskritValue, number: dev.panini.core.Vacana): SanskritValue = try {
        dev.panini.execution.relativeSelection(typedList(collectionItems(value), value), number)
    } catch (error: dev.panini.execution.RelativeCountException) {
        throw collectionError(error.diagnostic)
    }

    @JvmStatic
    fun listLength(value: SanskritValue): SanskritValue =
        numeric(((value as? SanskritValue.Rupa)?.fields?.size ?: collectionItems(value).size).toLong())

    @JvmStatic
    fun listReverse(value: SanskritValue): SanskritValue = typedList(collectionItems(value).reversed(), value)

    private val wordSandhi by lazy { dev.panini.derivation.LinguisticActionsInitializer.services().joinSandhi }

    @JvmStatic
    fun varnaSamhita(value: SanskritValue): SanskritValue = try { dev.panini.execution.WordVarnas.join(value, wordSandhi) } catch (error: IllegalArgumentException) {
        throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, error.message.orEmpty())
    }

    @JvmStatic
    fun wordVarnas(value: SanskritValue): SanskritValue = try { dev.panini.execution.WordVarnas.of(value) } catch (error: IllegalArgumentException) {
        throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, error.message.orEmpty())
    }

    @JvmStatic
    fun listFlatten(value: SanskritValue): SanskritValue = typedList(
        collectionItems(value).flatMap { item ->
            if (item is SanskritValue.Suchi) item.items else listOf(item)
        }, value,
    )

    @JvmStatic
    fun listConcat(left: SanskritValue, right: SanskritValue): SanskritValue {
        val leftType = (left as? SanskritValue.Suchi)?.memberType
        val rightType = (right as? SanskritValue.Suchi)?.memberType
        if (leftType != null && rightType != null && leftType != rightType) throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE, "Cannot concatenate lists with incompatible declared member types.",
        )
        return typedList(collectionItems(left) + collectionItems(right), if (leftType != null) left else right)
    }

    @JvmStatic
    fun listIndex(list: SanskritValue, index: SanskritValue): SanskritValue {
        dev.panini.execution.Kosha.of(list)?.let { kosha -> return persistentListOperation { dev.panini.execution.Kosha.lookup(kosha, index) } }
        val items = collectionItems(list)
        val numericIndex = when (index) {
            is SanskritValue.Sankhya -> index.value
            is SanskritValue.Purana -> index.value
            else -> null
        }
            ?: throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE,
                "Index must be a cardinal or ordinal position.",
            )
        if (numericIndex !in 1L..items.size.toLong()) {
            throw collectionError(dev.panini.execution.CollectionDiagnostics.position(numericIndex, items.size))
        }
        return items[numericIndex.toInt() - 1]
    }

    @JvmStatic
    fun listIndexOf(list: SanskritValue, query: SanskritValue): SanskritValue {
        val index = collectionItems(list).indexOfFirst { it.semanticallyEquals(query) }
        if (index < 0) {
            throw collectionError(dev.panini.execution.CollectionDiagnostics.itemNotFound(query))
        }
        val position = index.toLong() + 1L
        val word = dev.panini.execution.renderSankhyaResult(position)
            ?: throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE,
                "The one-based position $position cannot be rendered as a Sanskrit number.",
            )
        return SanskritValue.Sankhya(position, word)
    }

    @JvmStatic
    fun listContains(list: SanskritValue, query: SanskritValue): SanskritValue = SanskritValue.Satya(
        if (list is SanskritValue.Rupa) dev.panini.execution.Kosha.hasKey(list, query)
        else if (list is SanskritValue.Shabda) try { dev.panini.execution.WordVarnas.contains(list, query) } catch (error: IllegalArgumentException) {
            throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        else collectionItems(list).any { item -> item.semanticallyEquals(query) },
    )

    @JvmStatic
    fun listAppend(list: SanskritValue, item: SanskritValue): SanskritValue = typedList(
        collectionItems(list) + item, list,
    )

    private fun collectionError(diagnostic: dev.panini.execution.ExecutionDiagnostic) =
        CompiledPaniniExecutionException.from(dev.panini.execution.CollectionDiagnostics.failure(diagnostic), "List operation")

    private inline fun persistentListOperation(block: () -> SanskritValue): SanskritValue = try {
        block()
    } catch (error: dev.panini.execution.PersistentListOperationException) {
        throw CompiledPaniniExecutionException.from(error.failure(), "List operation")
    }

    @JvmStatic
    fun listReplace(list: SanskritValue, index: SanskritValue, replacement: SanskritValue): SanskritValue =
        persistentListOperation {
            dev.panini.execution.Kosha.of(list)?.let { dev.panini.execution.Kosha.place(it, index, replacement) }
                ?: dev.panini.execution.replaceListMember(list, index, replacement)
        }

    @JvmStatic
    fun without(kosha: SanskritValue, key: SanskritValue): SanskritValue = try {
        dev.panini.execution.Kosha.without(kosha as? SanskritValue.Rupa
            ?: throw collectionError(dev.panini.execution.CollectionDiagnostics.notACollection()), key)
    } catch (error: dev.panini.execution.PersistentListOperationException) { throw CompiledPaniniExecutionException.from(error.failure(), "Kosha") }

    @JvmStatic
    fun placed(container: SanskritValue, key: SanskritValue, value: SanskritValue): SanskritValue = listReplace(container, key, value)

    @JvmStatic
    fun field(owner: SanskritValue, key: SanskritValue): SanskritValue = persistentListOperation { dev.panini.execution.fieldOf(owner, key, many = false) }

    @JvmStatic
    fun fields(owner: SanskritValue, key: SanskritValue): SanskritValue = persistentListOperation { dev.panini.execution.fieldOf(owner, key, many = true) }

    @JvmStatic
    fun listExchange(list: SanskritValue, first: SanskritValue, second: SanskritValue): SanskritValue =
        persistentListOperation { dev.panini.execution.exchangeListMembers(list, first, second) }

    @JvmStatic
    fun listInsertAt(list: SanskritValue, index: SanskritValue, inserted: SanskritValue): SanskritValue =
        persistentListOperation { dev.panini.execution.insertListMember(list, index, inserted) }

    @JvmStatic
    fun corresponding(first: SanskritValue, second: SanskritValue): SanskritValue = (listSnapshot(second) as SanskritValue.Suchi).also {
        val places = collectionItems(first).size
        if (it.items.size != places) throw collectionError(dev.panini.execution.CollectionDiagnostics.unequal(it.items.size, places))
    }

    @JvmStatic
    fun correspondingPart(value: SanskritValue, part: SanskritValue, count: SanskritValue): SanskritValue = persistentListOperation {
        dev.panini.execution.correspondingPart(value, number(part).toInt(), number(count).toInt())
    }

    @JvmStatic
    fun listRemoveAt(list: SanskritValue, index: SanskritValue): SanskritValue =
        persistentListOperation { dev.panini.execution.removeListMember(list, index) }

    @JvmStatic
    fun listPopPair(list: SanskritValue): SanskritValue =
        persistentListOperation { dev.panini.execution.removeFinalListMember(list) }

    @JvmStatic
    fun listPop(list: SanskritValue): SanskritValue {
        if (list !is SanskritValue.Suchi && list !is SanskritValue.Gana) {
            throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE, "Collection extraction requires a collection value.",
            )
        }
        val items = collectionItems(list)
        if (items.isEmpty()) {
            throw collectionError(dev.panini.execution.CollectionDiagnostics.empty())
        }
        return items.last()
    }

    @JvmStatic
    fun listSlice(list: SanskritValue, start: SanskritValue, end: SanskritValue): SanskritValue {
        val items = collectionItems(list)
        val startLong = (start as? SanskritValue.Sankhya)?.value
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "Start index must be a valid saṅkhyā value.")
        val endLong = (end as? SanskritValue.Sankhya)?.value
            ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "End index must be a valid saṅkhyā value.")
        if (startLong !in Int.MIN_VALUE.toLong()..Int.MAX_VALUE.toLong() ||
            endLong !in Int.MIN_VALUE.toLong()..Int.MAX_VALUE.toLong()
        ) {
            throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE, "Slice indices are outside the supported range.")
        }
        val from = (startLong - 1L).coerceAtLeast(0L).toInt()
        val to = endLong.toInt().coerceAtMost(items.size)
        return if (from > to || from >= items.size) {
            typedList(emptyList(), list)
        } else {
            typedList(items.subList(from, to), list)
        }
    }

    @JvmStatic
    fun recordField(record: SanskritValue, name: String): SanskritValue {
        val structured = record as? SanskritValue.Rupa
            ?: throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE,
                "Field access requires a structured value.",
            )
        return structured.fields[name] ?: SanskritValue.Lopa
    }

    private fun typedList(items: List<SanskritValue>, source: SanskritValue): SanskritValue.Suchi {
        val type = (source as? SanskritValue.Suchi)?.memberType
        if (type != null && items.any { !type.accepts(it) }) throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE, "List members must satisfy the declared $type type.",
        )
        return SanskritValue.Suchi(items, type)
    }

    @JvmStatic
    fun recordFieldOrLopa(record: SanskritValue, name: String): SanskritValue {
        val structured = record as? SanskritValue.Rupa
            ?: throw CompiledPaniniExecutionException(
                ExecutionError.INVALID_VALUE,
                "Field access requires a structured value.",
            )
        return structured.fields[name] ?: SanskritValue.Lopa
    }

    private fun number(value: SanskritValue): Long = (value as? SanskritValue.Sankhya)?.value
        ?: throw CompiledPaniniExecutionException(ExecutionError.INVALID_VALUE,
            "Numeric operation requires an integer value, but received ${value::class.simpleName}.")

    private fun numeric(value: Long): SanskritValue.Sankhya {
        val word = dev.panini.execution.renderSankhyaResult(value) ?: throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE,
            "The result $value is outside the supported Sanskrit number vocabulary.",
        )
        return SanskritValue.Sankhya(value, word)
    }

    private fun collectionItems(value: SanskritValue): List<SanskritValue> = when (value) {
        is SanskritValue.Suchi -> value.items
        is SanskritValue.Gana -> value.elements
        // A declared range is read as its numbers, as the interpreter reads it (withRangeAsMembers).
        is SanskritValue.Range -> dev.panini.execution.membersOf(value)?.items ?: emptyList()
        else -> throw CompiledPaniniExecutionException(
            ExecutionError.INVALID_VALUE,
            "Compiler collection operation requires a collection value, but received ${value::class.simpleName}.",
        )
    }

}
