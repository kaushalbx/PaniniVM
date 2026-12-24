package dev.panini.execution.sutra

import dev.panini.core.Karaka
import dev.panini.execution.AmbiguousKarakaBinding
import dev.panini.execution.ExecutionExpression
import dev.panini.execution.SanskritValue
import dev.panini.shiksha.Samjna
import dev.panini.core.SupAffix
import dev.panini.sutra.runtime.SutraArthaValue

object ProgramSutraArthaCodec {
    fun encodeHistoryParticipant(participant: dev.panini.execution.HistoryParticipant): SutraArthaValue.Record =
        SutraArthaValue.Record(buildMap {
            put("expression", encodeExpression(participant.expression))
            participant.projection?.let { put("projection", SutraArthaValue.Symbol(it.name)) }
            participant.ambiguousIndex?.let { put("ambiguousIndex", SutraArthaValue.Number(it.toLong())) }
            put("coexistingKarakas", SutraArthaValue.Sequence(participant.coexistingKarakas.map { SutraArthaValue.Symbol(it.name) }))
            put("implicit", SutraArthaValue.Truth(participant.implicit))
        })

    fun decodeHistoryParticipant(value: SutraArthaValue): dev.panini.execution.HistoryParticipant {
        val fields = (value as? SutraArthaValue.Record)?.fields ?: error("History participant must be a record.")
        val names = fields.sequence("coexistingKarakas").map {
            Karaka.valueOf((it as? SutraArthaValue.Symbol)?.name ?: error("A coexisting name must be a symbol."))
        }
        require(names.distinct().size == names.size) { "Duplicate coexisting names." }
        val projection = fields["projection"]?.let {
            Karaka.valueOf((it as? SutraArthaValue.Symbol)?.name ?: error("History projection must be a symbol."))
        }
        val index = fields["ambiguousIndex"]?.let {
            val number = (it as? SutraArthaValue.Number)?.value ?: error("History ambiguity index must be a number.")
            require(number in 0..Int.MAX_VALUE.toLong()) { "History ambiguity index is out of range." }
            number.toInt()
        }
        return dev.panini.execution.HistoryParticipant(decodeExpression(requireNotNull(fields["expression"])), projection,
            names.toSet(), index, fields.truth("implicit"))
    }

    fun encodeAmbiguousBinding(binding: AmbiguousKarakaBinding): SutraArthaValue.Record =
        SutraArthaValue.Record(
            mapOf(
                "expression" to encodeExpression(binding.expression),
                "candidates" to SutraArthaValue.Sequence(
                    binding.candidates.map { SutraArthaValue.Symbol(it.name) },
                ),
                "supSlots" to SutraArthaValue.Record(binding.supSlots.mapKeys { it.key.name }
                    .mapValues { SutraArthaValue.Symbol(it.value.name) }),
            ),
        )

    fun decodeAmbiguousBinding(value: SutraArthaValue): AmbiguousKarakaBinding {
        val fields = (value as? SutraArthaValue.Record)?.fields
            ?: throw IllegalArgumentException("An ambiguous kāraka binding must be a semantic record.")
        val candidates = fields.sequence("candidates").mapTo(linkedSetOf()) {
            val name = (it as? SutraArthaValue.Symbol)?.name
                ?: throw IllegalArgumentException("An ambiguous kāraka candidate must be a symbol.")
            runCatching { Karaka.valueOf(name) }.getOrElse {
                throw IllegalArgumentException("Unknown kāraka candidate '$name'.")
            }
        }
        return AmbiguousKarakaBinding(
            expression = decodeExpression(
                fields["expression"]
                    ?: throw IllegalArgumentException("Ambiguous binding requires field 'expression'."),
            ),
            candidates = candidates,
            supSlots = fields["supSlots"]?.let { encoded ->
                val slots = (encoded as? SutraArthaValue.Record)?.fields
                    ?: throw IllegalArgumentException("Sup slots must be a semantic record.")
                slots.map { (role, value) ->
                    val slot = (value as? SutraArthaValue.Symbol)?.name
                        ?: throw IllegalArgumentException("A sup slot must be a symbol.")
                    Karaka.valueOf(role) to SupAffix.valueOf(slot)
                }.toMap()
            }.orEmpty(),
        )
    }

    fun encodeExpression(expression: ExecutionExpression): SutraArthaValue.Record = when (expression) {
        is ExecutionExpression.Pada -> SutraArthaValue.Record(
            buildMap {
                put("expressionType", SutraArthaValue.Symbol("pada"))
                put("prakriti", SutraArthaValue.Text(expression.prakriti))
                put(
                    "samjnas",
                    SutraArthaValue.Sequence(expression.samjnas.map(::encodeSamjna)),
                )
                expression.value?.let { put("value", encodeValue(it)) }
                expression.memberSelection?.let { put("memberSelection", SutraArthaValue.Symbol(it.name)) }
            },
        )
        is ExecutionExpression.Coordination -> SutraArthaValue.Record(
            mapOf(
                "expressionType" to SutraArthaValue.Symbol("coordination"),
                "members" to SutraArthaValue.Sequence(
                    expression.members.map(::encodeExpression),
                ),
            ),
        )
        is ExecutionExpression.Reference -> SutraArthaValue.Record(
            mapOf(
                "expressionType" to SutraArthaValue.Symbol("reference"),
                "name" to SutraArthaValue.Symbol(expression.name),
            ),
        )
        is ExecutionExpression.TypedOperand -> SutraArthaValue.Record(
            mapOf(
                "expressionType" to SutraArthaValue.Symbol("typedOperand"),
                "value" to encodeValue(expression.value),
                "sup" to SutraArthaValue.Symbol(expression.sup.name),
            ) + expression.referenceName?.let { mapOf("referenceName" to SutraArthaValue.Text(it)) }.orEmpty(),
        )
        is ExecutionExpression.Superlative -> SutraArthaValue.Record(
            mapOf(
                "expressionType" to SutraArthaValue.Symbol("superlative"),
                "group" to encodeExpression(expression.group),
                "predicate" to SutraArthaValue.Symbol(expression.predicate.name),
            ) + expression.key?.let { mapOf("key" to SutraArthaValue.Text(it)) }.orEmpty(),
        )
    }

    fun decodeExpression(value: SutraArthaValue): ExecutionExpression {
        val fields = (value as? SutraArthaValue.Record)?.fields
            ?: throw IllegalArgumentException("An execution expression must be a semantic record.")
        return when (fields.symbol("expressionType")) {
            "pada" -> ExecutionExpression.Pada(
                prakriti = fields.text("prakriti"),
                samjnas = fields.sequence("samjnas").mapTo(linkedSetOf(), ::decodeSamjna),
                value = fields["value"]?.let(::decodeValue),
                memberSelection = (fields["memberSelection"] as? SutraArthaValue.Symbol)?.name
                    ?.let(dev.panini.execution.CollectionMemberSelection::valueOf),
            )
            "coordination" -> ExecutionExpression.Coordination(
                fields.sequence("members").map(::decodeExpression),
            )
            "reference" -> ExecutionExpression.Reference(fields.symbol("name"))
            "typedOperand" -> ExecutionExpression.TypedOperand(
                value = decodeValue(fields.getValue("value")),
                sup = SupAffix.valueOf(fields.symbol("sup")),
                referenceName = (fields["referenceName"] as? SutraArthaValue.Text)?.value,
            )
            "superlative" -> ExecutionExpression.Superlative(
                group = decodeExpression(fields.getValue("group")),
                predicate = dev.panini.execution.CopularPredicate.valueOf(fields.symbol("predicate")),
                key = (fields["key"] as? SutraArthaValue.Text)?.value,
            )
            else -> throw IllegalArgumentException("Unknown execution expression type.")
        }
    }

    fun encodeValue(value: SanskritValue): SutraArthaValue.Record = when (value) {
        is SanskritValue.Purana -> record("purana",
            "position" to SutraArthaValue.Number(value.value), "word" to SutraArthaValue.Text(value.word))
        is SanskritValue.Sankhya -> record(
            "sankhya",
            "number" to SutraArthaValue.Number(value.value),
            "word" to SutraArthaValue.Text(value.word),
        )
        is SanskritValue.MahaSankhya -> record("mahasankhya", "digits" to SutraArthaValue.Text(value.value.toString()))
        is SanskritValue.Rational -> if (!value.isSmall) record("maharational", "numerator" to SutraArthaValue.Text(value.numerator.toString()),
            "denominator" to SutraArthaValue.Text(value.denominator.toString()), "word" to SutraArthaValue.Text(value.word)) else record(
            "rational",
            "numerator" to SutraArthaValue.Number(value.numerator.toLong()),
            "denominator" to SutraArthaValue.Number(value.denominator.toLong()),
            "word" to SutraArthaValue.Text(value.word),
        )
        is SanskritValue.Range -> record(
            "range",
            "minimum" to encodeValue(value.minimum),
            "maximum" to encodeValue(value.maximum),
        )
        is SanskritValue.Shabda -> record(
            "shabda",
            "text" to SutraArthaValue.Text(value.text),
            "samjnas" to SutraArthaValue.Sequence(value.samjnas.map(::encodeSamjna)),
        )
        is SanskritValue.Gana -> record(
            "gana",
            "elements" to SutraArthaValue.Sequence(value.elements.map(::encodeValue)),
        )
        is SanskritValue.Suchi -> record(
            "suchi",
            "items" to SutraArthaValue.Sequence(value.items.map(::encodeValue)),
            "memberType" to SutraArthaValue.Text(value.memberType?.name.orEmpty()),
        )
        is SanskritValue.Rupa -> record(
            "rupa",
            "schema" to SutraArthaValue.Text(value.schema),
            "fields" to SutraArthaValue.Record(value.fields.mapValues { encodeValue(it.value) }.toMap()),
        )
        is SanskritValue.Satya -> record(
            "satya",
            "boolean" to SutraArthaValue.Truth(value.boolean),
        )
        is SanskritValue.Lopa -> record("lopa")
    }

    fun decodeValue(value: SutraArthaValue): SanskritValue {
        val fields = (value as? SutraArthaValue.Record)?.fields
            ?: throw IllegalArgumentException("A Sanskrit value must be a semantic record.")
        return when (fields.symbol("valueType")) {
            "lopa" -> SanskritValue.Lopa
            "purana" -> SanskritValue.Purana(fields.number("position"), fields.text("word"))
            "sankhya" -> SanskritValue.Sankhya(
                fields.number("number"),
                fields.text("word"),
            )
            "mahasankhya" -> SanskritValue.MahaSankhya(java.math.BigInteger(fields.text("digits")))
            "maharational" -> SanskritValue.Rational(java.math.BigInteger(fields.text("numerator")), java.math.BigInteger(fields.text("denominator")), fields.text("word"))
            "rational" -> SanskritValue.Rational(
                fields.number("numerator"),
                fields.number("denominator"),
                fields.text("word"),
            )
            "range" -> SanskritValue.Range(
                decodeValue(requireNotNull(fields["minimum"])) as SanskritValue.Sankhya,
                decodeValue(requireNotNull(fields["maximum"])) as SanskritValue.Sankhya,
            )
            "shabda" -> SanskritValue.Shabda(
                fields.text("text"),
                fields.sequence("samjnas").mapTo(linkedSetOf(), ::decodeSamjna),
            )
            "gana" -> SanskritValue.Gana(
                fields.sequence("elements").map(::decodeValue),
            )
            "suchi" -> SanskritValue.Suchi(
                fields.sequence("items").map(::decodeValue),
                (fields["memberType"] as? SutraArthaValue.Text)?.value?.takeIf { it.isNotEmpty() }
                    ?.let(dev.panini.execution.ListMemberType::valueOf),
            )
            "rupa" -> SanskritValue.Rupa(
                fields.text("schema"),
                (fields.getValue("fields") as SutraArthaValue.Record).fields.mapValues { decodeValue(it.value) },
            )
            "satya" -> SanskritValue.Satya(fields.truth("boolean"))
            else -> throw IllegalArgumentException("Unknown Sanskrit semantic value type.")
        }
    }

    private fun encodeSamjna(samjna: Samjna): SutraArthaValue =
        when (samjna) {
            is Samjna.Rudhi -> SutraArthaValue.Record(
                mapOf("rudhi" to SutraArthaValue.Text(samjna.word)),
            )
            is Enum<*> -> SutraArthaValue.Symbol(samjna.name)
            else -> error("Unsupported saṃjñā implementation: ${samjna::class.qualifiedName}")
        }

    private fun decodeSamjna(value: SutraArthaValue): Samjna = when (value) {
        is SutraArthaValue.Symbol -> Samjna.valueOf(value.name)
        is SutraArthaValue.Record -> Samjna.Rudhi(value.fields.text("rudhi"))
        else -> throw IllegalArgumentException("Invalid saṃjñā semantic value.")
    }

    private fun record(
        type: String,
        vararg fields: Pair<String, SutraArthaValue>,
    ): SutraArthaValue.Record = SutraArthaValue.Record(
        mapOf("valueType" to SutraArthaValue.Symbol(type), *fields),
    )

    private fun Map<String, SutraArthaValue>.text(name: String): String =
        (get(name) as? SutraArthaValue.Text)?.value
            ?: throw IllegalArgumentException("Semantic field '$name' must be text.")

    private fun Map<String, SutraArthaValue>.symbol(name: String): String =
        (get(name) as? SutraArthaValue.Symbol)?.name
            ?: throw IllegalArgumentException("Semantic field '$name' must be a symbol.")

    private fun Map<String, SutraArthaValue>.number(name: String): Long =
        (get(name) as? SutraArthaValue.Number)?.value
            ?: throw IllegalArgumentException("Semantic field '$name' must be a number.")

    private fun Map<String, SutraArthaValue>.truth(name: String): Boolean =
        (get(name) as? SutraArthaValue.Truth)?.value
            ?: throw IllegalArgumentException("Semantic field '$name' must be truth-valued.")

    private fun Map<String, SutraArthaValue>.sequence(name: String): List<SutraArthaValue> =
        (get(name) as? SutraArthaValue.Sequence)?.values
            ?: throw IllegalArgumentException("Semantic field '$name' must be a sequence.")
}
