package dev.panini.execution

/**
 * The cause of a failure, named as a quality in the ablative (2.3.25 विभाषा गुणेऽस्त्रियाम्): `… अन्यथा रिक्तत्व + ङसिँ …`
 * (रिक्तत्वात्, "because of emptiness"). An अन्यथा that names a cause handles only failures with that cause; any
 * other failure goes on as if there were no अन्यथा. Each noun in [causes] stands for the
 * failure codes that are that cause; any other is a cause the program gives itself.
 */
object FailureCause {
    val causes: Map<String, Set<String>> = mapOf(
        "रिक्तत्व" to setOf(CollectionDiagnostics.EMPTY_LIST),
        "अभाव" to setOf(CollectionDiagnostics.ITEM_NOT_FOUND, CollectionDiagnostics.KEY_NOT_FOUND, CollectionDiagnostics.POSITION_OUT_OF_RANGE,
            CollectionDiagnostics.SELECTION_COUNT),
        "असिद्धत्व" to setOf("SHOULD_HOLD", "PRECONDITION", "POSTCONDITION"),
    )

    /** A failure the program itself states, with its cause: ऊनत्वात् न सिध्यति. */
    const val STATED: String = "DOES_NOT_SUCCEED"

    /** Whether [word] in the ablative names a cause: one of [causes], or any other quality in -त्व (5.1.119 तस्य भावस्त्वतलौ). */
    fun names(word: String): Boolean = word in causes || word.length > 3 && word.endsWith("त्व")

    /** The cause [stem] names, written whole (ऊनत्व) or with its त्व apart (ऊन + त्व, राजन् + त्व: the न् goes by 8.2.7). */
    fun named(stem: dev.panini.vyakaranam.ast.Pratipadika?): String? {
        val noun = stem as? dev.panini.vyakaranam.ast.MulaPratipadika ?: return null
        return when {
            noun.vikaras.isEmpty() -> noun.text.takeIf(::names)
            (noun.vikaras.singleOrNull() as? dev.panini.vyakaranam.ast.TaddhitaVikara)?.pratyaya == "त्व" -> noun.text.removeSuffix("न्") + "त्व"
            else -> null
        }
    }

    fun matches(cause: String, diagnostic: ExecutionDiagnostic?): Boolean = diagnostic != null &&
        (diagnostic.code in causes[cause].orEmpty() || diagnostic.code == STATED && diagnostic.cause == cause)

    fun stated(cause: String): ExecutionDiagnostic = ExecutionDiagnostic(STATED,
        "${cause}ात् न सिध्यति। (This does not succeed, because of $cause.)", cause = cause)
}
