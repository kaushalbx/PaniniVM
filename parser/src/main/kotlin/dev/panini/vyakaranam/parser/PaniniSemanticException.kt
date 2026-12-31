package dev.panini.vyakaranam.parser

import dev.panini.vyakaranam.ast.DocumentSourceSpan

enum class PaniniSemanticDiagnosticCode {
    COLLECTION_SOURCE_CASE,
    DISTRIBUTIVE_AGREEMENT,
    CURRENT_MEMBER_CASE,
    RELATIVE_INSTRUMENTAL,
    RELATIVE_COMPOUND,
    RELATIVE_ANCHOR,
    RELATIVE_DIRECTION,
    MEMBER_TYPE_MISMATCH,
    GENDER_MISMATCH,
    PRAKRIYA_HEADER_CARDINALITY,
    PRAKRIYA_OPERATION_AGREEMENT,
    PRAKRIYA_DOMAIN_AGREEMENT,
    PRAKRIYA_RESULT_AGREEMENT,
    PRAKRIYA_DECLARATION_PREDICATE,
    PRAKRIYA_QUALIFIER_AGREEMENT,
    PRAKRIYA_UNSUPPORTED_QUALIFIER,
    PRAKRIYA_MISSING_MARKER,
    NUMERAL_NUMBER_AGREEMENT,
    /** A number written as it sounds and not by its upadeśa: पञ्चन् + शस् for पञ्चन् + शस्. */
    SEGMENTED_NUMERAL,
    /** A finite verb is required but not written. */
    VERBLESS_SENTENCE,
    /** A construction-specific grammatical requirement (case, number, referent) is not met. */
    GRAMMAR_CONSTRAINT,
    /** A form no longer accepted; the correction writes its replacement. */
    RETIRED_INDEXED_PRATI,
    /** A sentence in लुट्, लृट् or लृङ्: it states what will be, and runs nothing. */
    FUTURE_STATEMENT,
    DEFERRED_WITHOUT_PLACE,
    PARTICLE_WITHOUT_OPERATION,
    TRIAL_OUTPUT,
    /** सन् in a command: a wish cannot be commanded; the action itself is written without सन्. */
    INTENT_COMMAND,
    /** A "while" step (a present participle in the locative absolute) outside a loop: there is no step for it to mark. */
    WHILE_OUTSIDE_LOOP,
}

data class PaniniSemanticDiagnostic(
    override val code: PaniniSemanticDiagnosticCode,
    override val message: String,
    /** Absolute half-open offsets in the submitted source. */
    override val span: DocumentSourceSpan,
    val line: Int,
    val column: Int,
    override val offendingText: String,
    override val corrections: List<dev.panini.vyakaranam.ast.SourceCorrection> = emptyList(),
) : dev.panini.vyakaranam.ast.SemanticDiagnostic<PaniniSemanticDiagnosticCode>

class PaniniSemanticException(
    val diagnostic: PaniniSemanticDiagnostic,
) : IllegalArgumentException(
    "${diagnostic.code} at line ${diagnostic.line}, column ${diagnostic.column}: " +
        "${diagnostic.message} [${diagnostic.offendingText}]",
)
