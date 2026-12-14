package dev.panini.execution

/** Where the language guide (docs/pvm-language-guide.md) explains each error code, so a message can point there. */
object ErrorGuide {
    private val sections: Map<String, String> = mapOf(
        "UNUSED_LOCATIVE" to "16", "STATEMENT_ONLY" to "9", "TADA_WITHOUT_YADI" to "9.2", "SANADI_VIKARANA" to "16",
        "UNCHANGING_LOOP" to "10.2", "FUTURE_STATEMENT" to "6.3", "RESERVED_NUMERAL_NAME" to "7",
        "PROGRAM_NOT_FOUND" to "14", "PROGRAM_UNREADABLE" to "14", "PROJECT_TOO_LARGE" to "13",
        ShouldStatement.CODE to "9.5", ShouldStatement.PRECONDITION to "19.2", ShouldStatement.POSTCONDITION to "19.2",
        "DEFERRED_WITHOUT_PLACE" to "19.3", "UNREAD_DEFERRED" to "19.3", "PARTICLE_WITHOUT_OPERATION" to "19.4",
        "TRIAL_OUTPUT" to "19.5", "UNSETTLED" to "19.6", Measures.CODE to "19.11", Measures.CONVERSION to "19.11",
        Imports.CODE to "13", Comparative.CODE to "19.12", Prohibitions.CODE to "19.14", "UNEQUAL_CORRESPONDENCE" to "17",
        "NUMERAL_NUMBER_AGREEMENT" to "4.1", "NO_MATCHING_OPERATION" to "7.7",
    )

    /** The guide section for [code], or null when the guide has none. */
    fun section(code: String): String? = sections[code] ?: if (code.startsWith("LIST_DECLARATION")) "6.1"
        else if (code.startsWith("RETIRED_")) "16.2" else null

    /** One line pointing at the guide, for a message with [code]. */
    fun hint(code: String?): String? = code?.let { c -> section(c)?.let { "($c: docs/pvm-language-guide.md §$it)" } }
}
