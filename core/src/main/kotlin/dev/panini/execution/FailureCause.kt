package dev.panini.execution

/**
 * The cause of a failure, named as a quality in the ablative (2.3.25 विभाषा गुणेऽस्त्रियाम्): `… अन्यथा रिक्तत्व + ङसिँ …`
 * (रिक्तत्वात्, "because of emptiness"). An अन्यथा that names a cause handles only failures with that cause; any
 * other failure goes on as if there were no अन्यथा. Each noun stands for the failure codes that are that cause.
 */
object FailureCause {
    val causes: Map<String, Set<String>> = mapOf(
        "रिक्तत्व" to setOf(CollectionDiagnostics.EMPTY_LIST),
        "अभाव" to setOf(CollectionDiagnostics.ITEM_NOT_FOUND, CollectionDiagnostics.KEY_NOT_FOUND, CollectionDiagnostics.POSITION_OUT_OF_RANGE,
            CollectionDiagnostics.SELECTION_COUNT),
        "असिद्धत्व" to setOf("SHOULD_HOLD", "PRECONDITION", "POSTCONDITION"),
    )

    fun matches(cause: String, code: String?): Boolean = code != null && code in causes[cause].orEmpty()
}
