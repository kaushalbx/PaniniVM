package dev.panini.execution

import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.PadaType
import dev.panini.dhatupatha.Dhatu
import dev.panini.shiksha.Karmatva
import dev.panini.shiksha.Samjna

/**
 * Reading a value as another kind (§4.2): a stem with क्यङ् of 3.1.11 कर्तुः क्यङ् सलोपश्च, "behaves as" (श्येनायते). `पद + सुँ सङ्ख्या + क्यङ्
 * + लोट् + त` (पदं सङ्ख्यायताम्) is "let the word act as a number": its value read as a number. With `शब्द` it is the number's word.
 * Such a root is no entry of the Dhātupāṭha; it is a root by 3.1.32, made from the stem, ātmanepada by its ङ् (1.3.12).
 */
object DenominativeConversion {
    const val NOT_A_NUMBER: String = "NOT_A_NUMBER"
    const val NOT_AN_ENTRY: String = "NOT_AN_ENTRY"

    private class Denominative(stem: String, action: DhatuAction, result: Samjna) : Dhatu(
        id = "क्यङ्.$stem", krama = 0, upadesha = stem, sourceSurface = stem, artha = "आचारे", arthaHindi = "जैसा आचरण करना",
        arthaEnglish = "to behave as $stem", gana = DhatuGana.BHVADI, pada = PadaType.ATMANEPADA, karmatva = Karmatva.AKARMAKA,
        operations = listOf(action.op { requires(Karaka.KARTR, maximum = 1); returns(result) }),
    )

    /** The private root of a sentence that only gives its value ([ValuePhrases]). */
    internal const val AS_IT_IS: String = "यथास्थित"

    private val roots: Map<String, Dhatu> = mapOf(
        "सङ्ख्या" to Denominative("सङ्ख्या", AsNumber, Samjna.SANKHYA),
        "शब्द" to Denominative("शब्द", AsWord, Samjna.SHABDA),
        "सूची" to Denominative("सूची", AsList, Samjna.SANGRAHA),
        "गण" to Denominative("गण", AsGroup, Samjna.GANA),
        "कोश" to Denominative("कोश", AsKosha, Samjna.SANGRAHA),
        AS_IT_IS to Denominative(AS_IT_IS, AsItIs, Samjna.SHABDA),
        whole("सङ्ख्या") to Denominative(whole("सङ्ख्या"), Whole(AsNumber, ListMemberType.NUMBER), Samjna.SANGRAHA),
        whole("शब्द") to Denominative(whole("शब्द"), Whole(AsWord, ListMemberType.TEXT), Samjna.SANGRAHA),
    )

    /** The private root of `kind + साति` (5.4.52, [Becoming]): every member, not the value as one. */
    internal fun whole(kind: String): String = "साकल्य$kind"

    /** The conversion [operationName] of the root on [stem], for a compiled program that names it. */
    fun operation(stem: String, operationName: String): DhatuOperation? =
        (roots[stem] ?: byId(stem))?.operations?.firstOrNull { it.name == operationName }

    /** The root with [id] (`क्यङ्.सङ्ख्या`), for lookups by identity. */
    fun byId(id: String?): Dhatu? = roots.values.firstOrNull { it.id == id }

    /** The root `stem + क्यङ्` names, when it is one PVM reads as a conversion. */
    fun root(stem: String, sanadi: List<String>): Dhatu? = roots[stem].takeIf { sanadi == listOf("क्यङ्") }

    /** The number a word stands for: a numeral stem as PVM writes it (पञ्चन्), or a number's word as PVM prints it (पञ्च). Never a guess. */
    fun numberOf(text: String, render: (Long) -> String?): Long? {
        val word = text.trim()
        if (word.isEmpty()) return null
        runCatching { dev.panini.sankhya.SankhyaEvaluator().evaluateStems(listOf(word)) }.getOrNull()
            ?.takeIf { it::class.simpleName in setOf("Primitive", "Add", "Adhika", "Multiply", "Una") }?.let { return it.value } // a cardinal, not an ordinal or a count of times
        return (0L..1000L).firstOrNull { render(it) == word }
    }

    private interface Conversion {
        fun convert(value: SanskritValue, context: ExecutionContext, operation: DhatuOperation): ExecutionResult
    }

    /** सङ्ख्यासात् भवतु (5.4.52): the thing turns wholly into the kind, so every member does, and one that cannot fails with its place. */
    private class Whole(private val each: Conversion, private val type: ListMemberType) : DhatuAction("साकल्येन परिणामः", "सर्वेषां सदस्यानां रूपान्तरम्") {
        override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val value = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सात्: one value becomes another kind.")
            fun changed(place: String, member: SanskritValue): SanskritValue = when (val result = each.convert(member, context, operation)) {
                is ExecutionResult.Success -> requireNotNull(result.typedValue)
                is ExecutionResult.Failure -> throw MemberFailure(if (place.isEmpty()) result else result.copy(message = "$place: ${result.message}",
                    diagnostic = result.diagnostic?.let { it.copy(message = "$place: ${it.message}") }))
                else -> error("A conversion needs no approval.")
            }
            fun members(items: List<SanskritValue>) = items.mapIndexed { index, member -> changed("${index + 1}", member) }
            val whole = try { when (value) {
                is SanskritValue.Suchi -> SanskritValue.Suchi(members(value.items), type)
                is SanskritValue.Gana -> SanskritValue.Gana(members(value.elements))
                is SanskritValue.Rupa -> value.copy(fields = value.fields.mapValues { (key, member) -> changed(key, member) })
                else -> membersOf(value)?.let { SanskritValue.Suchi(members(it.items), type) } ?: changed("", value)
            } } catch (failed: MemberFailure) { return failed.result }
            return ExecutionResult.Success(whole.toDisplayText(), operation.name, typedValue = whole)
        }
    }

    private class MemberFailure(val result: ExecutionResult.Failure) : RuntimeException()

    /** The lines of a document as a kośa (कोशायताम्): each is `key: value`, as लिख् writes one. */
    private object AsKosha : DhatuAction("कोशायनम्", "पङ्क्तीनां कोशरूपेण ग्रहणम्") {
        override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val value = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "कोशायताम्: one value is read as a kośa.")
            if (value is SanskritValue.Rupa) return ExecutionResult.Success(value.toDisplayText(), operation.name, typedValue = value)
            val lines = (membersOf(value) ?: return notCollection(value)).items.map { it.toDisplayText() }
            var kosha = Kosha.EMPTY
            lines.forEachIndexed { index, line ->
                val key = line.substringBefore(": ", "").trim()
                val held = line.substringAfter(": ", "").trim()
                if (key.isEmpty() || held.isEmpty() || key in kosha.fields) return CollectionDiagnostics.failure(ExecutionDiagnostic(NOT_AN_ENTRY,
                    "${index + 1}: '$line' इति कोशस्य पङ्क्तिः न। (A kośa's line is 'key: value', and each key stands once.)"))
                kosha = Kosha.place(kosha, SanskritValue.Shabda(key), SanskritValue.Shabda(held))
            }
            return ExecutionResult.Success(kosha.toDisplayText(), operation.name, typedValue = kosha)
        }
    }

    private object AsNumber : DhatuAction("सङ्ख्यायनम्", "शब्दस्य सङ्ख्यारूपेण ग्रहणम्"), Conversion {
        override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val value = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सङ्ख्यायताम्: one value is read as a number.")
            return convert(value, context, operation)
        }

        override fun convert(value: SanskritValue, context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            if (value is SanskritValue.Sankhya || Fractions.parts(value) != null) return ExecutionResult.Success(value.toDisplayText(), operation.name, typedValue = value)
            val text = (value as? SanskritValue.Shabda)?.text ?: value.toDisplayText()
            val number = numberOf(text) { context.renderSankhyaResult(it) }
                ?: return CollectionDiagnostics.failure(ExecutionDiagnostic(NOT_A_NUMBER,
                    "'$text' इति सङ्ख्या न। ('$text' is no number word, so it cannot act as a number.)"))
            val word = context.renderSankhyaResult(number) ?: text
            return ExecutionResult.Success(word, operation.name, listOf("Read '$text' as $number."), SanskritValue.Sankhya(number, word))
        }
    }

    /** A group, a range or a kośa's keys as a list (सूचीयताम्): the members in order. */
    private object AsList : DhatuAction("सूचीयनम्", "गणस्य सूचीरूपेण ग्रहणम्") {
        override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val value = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सूचीयताम्: one value is read as a list.")
            val list = membersOf(value) ?: return notCollection(value)
            return ExecutionResult.Success(list.toDisplayText(), operation.name, typedValue = list)
        }
    }

    /** A list as a group (गणायताम्): the same members, read together. */
    private object AsGroup : DhatuAction("गणायनम्", "सूच्याः गणरूपेण ग्रहणम्") {
        override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val value = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "गणायताम्: one value is read as a group.")
            val group = SanskritValue.Gana((membersOf(value) ?: return notCollection(value)).items)
            return ExecutionResult.Success(group.toDisplayText(), operation.name, typedValue = group)
        }
    }

    private fun notCollection(value: SanskritValue) = CollectionDiagnostics.failure(ExecutionDiagnostic("NOT_A_COLLECTION",
        "'${value.toDisplayText()}' इति सङ्ग्रहः न। ('${value.toDisplayText()}' has no members, so it cannot act as a list or a group.)"))

    private object AsItIs : DhatuAction("यथास्थितग्रहणम्", "मूल्यस्य यथास्थितं ग्रहणम्") {
        override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val value = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "One value is given.")
            return ExecutionResult.Success(value.toDisplayText(), operation.name, typedValue = value)
        }
    }

    private object AsWord : DhatuAction("शब्दायनम्", "सङ्ख्यायाः शब्दरूपेण ग्रहणम्"), Conversion {
        override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val value = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "शब्दायताम्: one value is read as a word.")
            return convert(value, context, operation)
        }

        override fun convert(value: SanskritValue, context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
            val text = value.toDisplayText()
            return ExecutionResult.Success(text, operation.name, listOf("Read $text as a word."), SanskritValue.Shabda(text))
        }
    }
}
