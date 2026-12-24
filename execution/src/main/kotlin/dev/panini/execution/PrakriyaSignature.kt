package dev.panini.execution

import dev.panini.sankhya.SankhyaEvaluator
import dev.panini.core.Vibhakti
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadikaIdentity
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TaddhitaVikara
import dev.panini.vyakaranam.ast.TaddhitaPratyayaClass
import dev.panini.vyakaranam.ast.semanticKey
import dev.panini.execution.binding.referenceKey
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.core.TingAffix
import dev.panini.core.Lakara

/** Semantic value types used by saṃjñā signatures and overload resolution. */
enum class PrakriyaValueType {
    /** Internal absence of a type constraint, not a source-language type noun. */
    UNCONSTRAINED,
    SANKHYA,
    PURANA,
    SHABDA,
    SUCHI,
    SIMA,
    RUPA,
    SATYA,
    LOPA,
    ;

    val sanskritName: String
        get() = when (this) {
            UNCONSTRAINED -> "unconstrained"
            SANKHYA -> "सङ्ख्या"
            PURANA -> "पूरण"
            SHABDA -> "शब्द"
            SUCHI -> "सूची"
            SIMA -> "सीमा"
            RUPA -> "कोश"
            SATYA -> "सत्य"
            LOPA -> "लोप"
        }
}

/** Shared Sanskrit diagnostics for grammatical procedure declarations and calls. */
object PrakriyaDiagnostics {
    fun arity(procedure: String, expected: Int, actual: Int): String =
        "प्रक्रिया-मानसङ्ख्यादोषः: '$procedure' इत्यस्याः प्रक्रियायाः " +
            "$expected मानानि अपेक्षितानि, $actual प्राप्तानि।"

    const val UNKNOWN_SCHEMA: String = "UNKNOWN_SCHEMA"

    fun unknownSchema(schema: String): String = "'$schema' इति रूपं न विहितम्। (No schema named '$schema' is declared; name its fields, " +
        "or write कोश for any कोश or record.)"

    fun parameterType(parameter: PrakriyaParameter): String =
        "प्रक्रिया-मानप्रकारदोषः: '${parameter.nameStem}' इति मानं " +
            "${parameter.schema ?: parameter.type.sanskritName}-प्रकारम् अपेक्षते।"
}

data class PrakriyaParameter(
    val nameStem: String,
    val type: PrakriyaValueType,
    val participantOrdinal: Long? = null,
    /** घटकः नाम मानं वस्तु अस्ति: the schema whose fields the record given must have. */
    val schema: String? = null,
    /** What it is when the call does not say: मूल्ये अनुक्ते मूल्यं दश अस्ति. */
    val default: SanskritValue? = null,
) {
    init { participantOrdinal?.let { TypedParticipantSlot(type, it) } }
}

data class PrakriyaSignature(
    val argumentType: PrakriyaValueType? = null,
    val parameters: List<PrakriyaParameter> = emptyList(),
    val resultType: PrakriyaValueType? = null,
    val resultSchema: String? = null,
) {
    val hasTypedParticipants: Boolean get() = parameters.any { it.participantOrdinal != null }
    init {
        requireUniqueParameters(parameters)
        if (hasTypedParticipants) {
            require(parameters.all { it.participantOrdinal != null }) { "Typed participants and named declarations cannot share a signature." }
            parameters.groupBy { it.type }.values.forEach { group ->
                require(group.map { it.participantOrdinal } == (1L..group.size.toLong()).toList()) {
                    "Typed participant positions must be consecutive and ordered within each type."
                }
            }
        }
    }
}

internal fun requireUniqueParameters(parameters: List<PrakriyaParameter>) {
    val duplicates = parameters.groupingBy { it.nameStem }.eachCount().filterValues { it > 1 }.keys
    requireLanguage(duplicates.isEmpty(), "DUPLICATE_PARAMETER") { "मानानि पुनरुक्तानि: $duplicates। (Procedure parameters declared more than once: $duplicates.)" }
}

/**
 * Compatibility boundary that compiles surface type guards into a typed signature.
 * Runtime dispatch consumes [PrakriyaSignature] and does not inspect rule-body text.
 */
object PrakriyaSignatureCompiler {
    /** Positional slots are grammatical ordinals, excluding member and history selectors. */
    fun positionalParameters(body: List<PvmScriptStatement.Sentence>,
        argumentType: PrakriyaValueType? = null,
        knownOperationStems: Set<String> = emptySet()): List<PrakriyaParameter> {
        val parameterPadas = body.asSequence().flatMap { sentence ->
            sentence.ukti?.grammaticalVakyas().orEmpty().asSequence().flatMap { vakya ->
                val padas = vakya.padas.flatMap {
                    if (it is dev.panini.vyakaranam.ast.SamuccitaSubanta) it.members else listOf(it)
                }
                val protected = PrakriyaAstArgumentBinder.protectedParameterPadas(padas, knownOperationStems)
                padas.asSequence().filter { it !in protected }
            }
        }.toList()
        val highestPosition = parameterPadas.mapNotNull(PuranaPratyayaResolver::ordinalValue).maxOrNull() ?: 0L
        require(highestPosition <= 4096L) {
            "Positional signature inference exceeds the analysis budget of 4096 slots."
        }
        // Check the budget before deriving forms, but never let a known rank
        // license an unsupported ordinal construction as a real input slot.
        parameterPadas.forEach { pada ->
            if (PuranaPratyayaResolver.ordinalValue(pada) != null)
                PuranaPratyayaResolver.semanticValue(pada)
        }
        return (1L..highestPosition).map { value ->
            val name = when (value) {
                1L -> "प्रथम"; 2L -> "द्वितीय"; 3L -> "तृतीय"
                else -> PrakriyaAstArgumentBinder.referenceKey((value - 1).toInt())
            }
            PrakriyaParameter(name, argumentType ?: PrakriyaValueType.UNCONSTRAINED)
        }
    }

    fun compile(body: List<PvmScriptStatement.Sentence>, headerResult: SubantaPada? = null,
        headerPredicate: TingantaPada? = null): PrakriyaSignature {
        require((headerResult == null) == (headerPredicate == null)) {
            "A result-producing procedure header requires both its result and predicate."
        }
        if (headerResult != null) {
            requireLanguage(headerResult.sup.supports(Vibhakti.DVITIYA, dev.panini.core.Vacana.EKAVACANA), "DECLARED_RESULT_CASE") {
                "उत्पाद्यं द्वितीयैकवचनान्तम् अपेक्षितम्। (A procedure's declared product requires the accusative singular.)"
            }
        }
        if (headerResult != null) requireLanguage(headerPredicate != null &&
            dev.panini.dhatupatha.DhatuPatha.all.any { it.denotesResultProduction(headerPredicate) }, "DECLARED_RESULT_VERB") {
            "परिणामनिर्देशाय जननार्थकं क्रियापदम् अपेक्षितम्। (A typed procedure header requires a result-producing declaration predicate.)"
        }
        val declaredParameters = body.mapNotNull(PrakriyaSignatureDeclarationParser::parameter)
        val participants = TypedParticipantAnalysis.inferParameters(body)
        requireLanguage(declaredParameters.isEmpty() || participants.isEmpty(), "MIXED_PARAMETER_DECLARATION") {
            "नामनिर्दिष्टानि क्रमनिर्दिष्टानि च मानानि एकत्र न योजनीयानि। (Use either named parameter declarations or typed participant phrases in a procedure.)"
        }
        val defaults = body.mapNotNull(PrakriyaSignatureDeclarationParser::default)
        requireLanguage(defaults.map { it.name }.distinct().size == defaults.size &&
            defaults.all { default -> declaredParameters.any { it.nameStem == default.name } }, "DEFAULT_WITHOUT_PARAMETER") {
            "अनुक्तस्य मानस्य नाम न निर्दिष्टम्। (A default belongs to one declared input, once.)"
        }
        val parameters = declaredParameters.map { parameter ->
            parameter.copy(default = defaults.firstOrNull { it.name == parameter.nameStem }?.value) }.ifEmpty { participants }
        val resultDeclarations = listOfNotNull(headerResult?.let(PrakriyaSignatureDeclarationParser::result)) +
            body.mapNotNull(PrakriyaSignatureDeclarationParser::result)
        requireUniqueParameters(parameters)
        requireLanguage(resultDeclarations.size <= 1, "DUPLICATE_RESULT") { "एकः एव परिणामः निर्देश्यः। (A प्रक्रिया may declare only one result.)" }
        val resultType = resultDeclarations.singleOrNull()?.type
        val resultSchema = resultDeclarations.singleOrNull()?.schema
        val guardedTypes = body.asSequence()
            .filter { it.isNishedha }
            .mapNotNull(::inferGuardType)
            .distinct()
            .toList()
        requireLanguage(guardedTypes.size <= 1, "CONFLICTING_PROHIBITIONS") { "मानप्रकाराः परस्परविरुद्धाः। (Procedure has conflicting argument type guards: $guardedTypes.)" }
        return PrakriyaSignature(
            argumentType = guardedTypes.singleOrNull(),
            parameters = parameters,
            resultType = resultType,
            resultSchema = resultSchema,
        )
    }

    /** Reads a type predicate from its parsed भाववाचक `त्व` derivation. */
    fun inferGuardType(sentence: PvmScriptStatement.Sentence): PrakriyaValueType? {
        val padas = sentence.ukti?.grammaticalVakyas()?.singleOrNull()?.padas?.filterNot { it is TingantaPada && it.dhatu.mulaDhatu in setOf("भू", "असँ", "अस्") } ?: return null
        val negations = padas.filterIsInstance<dev.panini.vyakaranam.ast.AvyayaPada>()
            .filter { it.function == dev.panini.vyakaranam.ast.AvyayaFunction.NISHEDHA }
        if (negations.size != 1) return null
        val nominals = padas.filterIsInstance<SubantaPada>()
        if (nominals.size != 2 || padas.size != 3 || nominals.any {
                !it.sup.supports(Vibhakti.DVITIYA) && !it.sup.supports(Vibhakti.PRATHAMA)
            }) return null
        return nominals.mapNotNull { pada ->
                val stem = pada.pratipadika as? MulaPratipadika ?: return@mapNotNull null
                val derivation = stem.vikaras.singleOrNull() as? TaddhitaVikara
                if (derivation?.pratyayaClass != TaddhitaPratyayaClass.BHAVA) {
                    return@mapNotNull null
                }
                when (stem.lexicalIdentity) {
                    MulaPratipadikaIdentity.SANKHYA -> PrakriyaValueType.SANKHYA
                    MulaPratipadikaIdentity.SHABDA -> PrakriyaValueType.SHABDA
                    MulaPratipadikaIdentity.SUCHI -> PrakriyaValueType.SUCHI
                    else -> null
                }
            }
            .singleOrNull()
    }
}

/** Parses grammatical signature declarations embedded at the start of a saṃjñā block. */
object PrakriyaSignatureDeclarationParser {
    data class ResultDeclaration(val type: PrakriyaValueType? = null, val schema: String? = null)

    data class ParameterDefault(val name: String, val value: SanskritValue)

    sealed interface Declaration {
        data class Parameter(val value: PrakriyaParameter) : Declaration
        data class Result(val value: ResultDeclaration) : Declaration
        data class Default(val value: ParameterDefault) : Declaration
    }

    fun declaration(sentence: PvmScriptStatement.Sentence): Declaration? =
        parameterOrNull(sentence)?.let(Declaration::Parameter)
            ?: resultOrNull(sentence)?.let(Declaration::Result)
            ?: defaultOrNull(sentence)?.let(Declaration::Default)

    fun default(sentence: PvmScriptStatement.Sentence): ParameterDefault? =
        (declaration(sentence) as? Declaration.Default)?.value

    /** मूल्ये अनुक्ते मूल्यं दश अस्ति, "when the price is not said, the price is ten": यस्य च भावेन भावलक्षणम् (2.3.37). */
    private fun defaultOrNull(sentence: PvmScriptStatement.Sentence): ParameterDefault? {
        val vakya = (sentence.ukti?.body as? dev.panini.vyakaranam.ast.Invocation)?.vakya as? dev.panini.vyakaranam.ast.AkhyataVakya ?: return null
        if (vakya.tinganta.canonicalDhatuIdentity() != CanonicalDhatuIdentity.AS || vakya.tinganta.lakara != Lakara.LAT) return null
        val words = vakya.padas.filterNot { it === vakya.tinganta }.map { it as? dev.panini.vyakaranam.ast.SupBearingPada ?: return null }
        if (words.size != 4) return null
        val (named, unsaid, subject, value) = words
        if (named !is SubantaPada || unsaid !is SubantaPada || subject !is SubantaPada) return null
        if ((unsaid.pratipadika as? MulaPratipadika)?.text != "अनुक्त" || listOf(named, unsaid).any { !it.sup.supports(Vibhakti.SAPTAMI) } ||
            listOf(subject, value).any { !it.sup.supports(Vibhakti.PRATHAMA) }) return null
        val name = named.pratipadika.referenceKey()
        if (subject.pratipadika.referenceKey() != name) return null
        return ParameterDefault(name, PrakriyaValueClassifier.literalValue(value) ?: PrakriyaValueClassifier.fallbackValue(value) ?: return null)
    }

    fun parameter(sentence: PvmScriptStatement.Sentence): PrakriyaParameter? =
        (declaration(sentence) as? Declaration.Parameter)?.value

    fun parameterDeclaration(sentence: PvmScriptStatement.Sentence): SubantaPada? =
        parameter(sentence)?.let { declarationPadas(sentence)?.first?.firstOrNull() }

    fun result(sentence: PvmScriptStatement.Sentence): ResultDeclaration? =
        (declaration(sentence) as? Declaration.Result)?.value

    private fun parameterOrNull(sentence: PvmScriptStatement.Sentence): PrakriyaParameter? {
        val (declared, marker) = declarationPadas(sentence) ?: return null
        if (marker.lexicalIdentity() != MulaPratipadikaIdentity.MANA || declared.size != 2) return null
        val parameterName = declared[0].pratipadika.referenceKey()
        val parameterType = declared[1].lexicalIdentity()?.let(::typeOrNull)
        // मानं कोशः अस्ति takes any kośa or record; any other noun names the schema of a record.
        if (parameterType == null) return PrakriyaParameter(parameterName, PrakriyaValueType.RUPA,
            schema = declared[1].pratipadika.referenceKey().takeIf { it != Kosha.NAME })
        return PrakriyaParameter(parameterName, parameterType)
    }

    private fun resultOrNull(sentence: PvmScriptStatement.Sentence): ResultDeclaration? {
        val (declared, marker) = declarationPadas(sentence) ?: return null
        if (marker.lexicalIdentity() != MulaPratipadikaIdentity.PARINAMA || declared.size != 1) return null
        return result(declared.single())
    }

    fun result(pada: SubantaPada): ResultDeclaration =
        pada.lexicalIdentity()?.let(::typeOrNull)?.let { ResultDeclaration(type = it) }
            ?: ResultDeclaration(type = PrakriyaValueType.RUPA).takeIf { pada.pratipadika.referenceKey() == Kosha.NAME }
            ?: ResultDeclaration(schema = pada.pratipadika.referenceKey())

    fun resultType(sentence: PvmScriptStatement.Sentence): PrakriyaValueType? = result(sentence)?.type

    fun isDeclaration(sentence: PvmScriptStatement.Sentence): Boolean =
        declaration(sentence) != null

    private fun typeOrNull(identity: MulaPratipadikaIdentity): PrakriyaValueType? = when (identity) {
        MulaPratipadikaIdentity.SANKHYA -> PrakriyaValueType.SANKHYA
        MulaPratipadikaIdentity.SHABDA -> PrakriyaValueType.SHABDA
        MulaPratipadikaIdentity.SUCHI -> PrakriyaValueType.SUCHI
        MulaPratipadikaIdentity.SIMA -> PrakriyaValueType.SIMA
        MulaPratipadikaIdentity.PURANA -> PrakriyaValueType.PURANA
        else -> null
    }

    /** परिणामः सङ्ख्या अस्ति, मानं सङ्ख्या अस्ति, दक्षिणं नाम मानं सङ्ख्या अस्ति: a plain sentence saying what a value is. */
    private fun naturalDeclaration(sentence: PvmScriptStatement.Sentence): Pair<List<SubantaPada>, SubantaPada>? {
        val invocation = sentence.ukti?.body as? dev.panini.vyakaranam.ast.Invocation ?: return null
        val vakya = invocation.vakya as? dev.panini.vyakaranam.ast.AkhyataVakya ?: return null
        val copula = vakya.tinganta
        if (copula.canonicalDhatuIdentity() != CanonicalDhatuIdentity.AS || copula.upasargas.isNotEmpty() ||
            copula.lakara != Lakara.LAT || copula.ting.affix != TingAffix.TIP) return null
        val words = vakya.padas.filterNot { it === copula || (it as? dev.panini.vyakaranam.ast.AvyayaPada)?.form == "नाम" }
        val nouns = words.filterIsInstance<SubantaPada>()
        if (nouns.size != words.size || nouns.size < 2) return null
        val type = nouns.last()
        val marker = nouns[nouns.size - 2]
        // परिणामः फलरूपम् अस्ति, घटकः नाम मानं वस्तु अस्ति: a result or a named input may name a schema.
        if (type.lexicalIdentity()?.let(::typeOrNull) == null && marker.lexicalIdentity() != MulaPratipadikaIdentity.PARINAMA &&
            !(nouns.size == 3 && words.size < vakya.padas.size - 1 && isTypeName(type))) return null
        return when (marker.lexicalIdentity()) {
            MulaPratipadikaIdentity.PARINAMA -> if (nouns.size == 2) listOf(type) to marker else null
            MulaPratipadikaIdentity.MANA -> when (nouns.size) {
                2 -> listOf(marker, type) to marker
                3 -> listOf(nouns[0], type) to marker
                else -> null
            }
            else -> null
        }
    }

    private fun isTypeName(pada: SubantaPada): Boolean = (pada.pratipadika as? MulaPratipadika)?.vikaras?.isEmpty() ?:
        (pada.pratipadika is dev.panini.vyakaranam.ast.SamasaPratipadika)

    private fun declarationPadas(
        sentence: PvmScriptStatement.Sentence,
    ): Pair<List<SubantaPada>, SubantaPada>? {
        return naturalDeclaration(sentence)
    }

    private fun SubantaPada.lexicalIdentity(): MulaPratipadikaIdentity? =
        (pratipadika as? MulaPratipadika)?.takeIf { it.vikaras.isEmpty() }?.lexicalIdentity
}

/** Owns the mapping from signature slots to their grammatical declaration padas. */
object PrakriyaParameterDeclarations {
    fun resolve(
        parameters: List<PrakriyaParameter>,
        body: List<PvmScriptStatement.Sentence>,
    ): Map<String, SubantaPada> {
        val named = body.mapNotNull { sentence ->
            PrakriyaSignatureDeclarationParser.parameterDeclaration(sentence)?.let {
                it.pratipadika.referenceKey() to it
            }
        }.toMap()
        val typed = if (parameters.any { it.participantOrdinal != null }) {
            TypedParticipantAnalysis.declarations(body)
        } else {
            emptyMap()
        }
        return named + typed
    }
}

object PrakriyaValueClassifier {
    private val sankhyaEvaluator = SankhyaEvaluator()

    /** Parsed value meaning used only after contextual reference lookup fails. */
    fun fallbackValue(pada: dev.panini.vyakaranam.ast.Pada): SanskritValue? =
        NominalValueAnalysis.fallbackValue(pada)

    /** Literal evidence precedes environment lookup; lexical ordinals remain contextual. */
    fun literalValue(pada: dev.panini.vyakaranam.ast.Pada): SanskritValue? =
        NominalValueAnalysis.literalValue(pada)

    /** Whether [value] is a record of [schema] with exactly its [fields]. */
    fun fitsSchema(value: SanskritValue, schema: String, fields: Collection<String>): Boolean =
        value is SanskritValue.Rupa && value.schema == schema && value.fields.keys == fields.toSet()

    /** Classification names a payload kind; acceptance additionally checks its validity. */
    fun accepts(expected: PrakriyaValueType, value: SanskritValue): Boolean = when (expected) {
        PrakriyaValueType.UNCONSTRAINED -> true
        PrakriyaValueType.SANKHYA -> OperationValueType.NUMBER.accepts(value)
        else -> classifyValue(value) == expected
    }

    /** A nominal spelling may name a runtime referent; only literal evidence establishes its type. */
    fun classifyStaticPada(pada: dev.panini.vyakaranam.ast.Pada): PrakriyaValueType =
        literalValue(pada)?.let(::classifyValue)
            ?: PrakriyaValueType.UNCONSTRAINED

    fun classifyTerm(term: String): PrakriyaValueType =
        if (term.toLongOrNull() != null ||
            runCatching { sankhyaEvaluator.evaluateStems(listOf(term)).value }.getOrNull() != null
        ) {
            PrakriyaValueType.SANKHYA
        } else {
            PrakriyaValueType.SHABDA
        }

    fun classifyValue(value: SanskritValue): PrakriyaValueType = when (value) {
        is SanskritValue.Purana -> PrakriyaValueType.PURANA
        is SanskritValue.Sankhya, is SanskritValue.MahaSankhya, is SanskritValue.Rational -> PrakriyaValueType.SANKHYA
        is SanskritValue.Suchi, is SanskritValue.Gana -> PrakriyaValueType.SUCHI
        is SanskritValue.Shabda -> PrakriyaValueType.SHABDA
        is SanskritValue.Range -> PrakriyaValueType.SIMA
        is SanskritValue.Rupa -> PrakriyaValueType.RUPA
        is SanskritValue.Satya -> PrakriyaValueType.SATYA
        SanskritValue.Lopa -> PrakriyaValueType.LOPA
    }

    fun classifyPada(pada: dev.panini.vyakaranam.ast.Pada): PrakriyaValueType =
        (literalValue(pada) ?: fallbackValue(pada))?.let(::classifyValue)
            ?: PrakriyaValueType.SHABDA
}
