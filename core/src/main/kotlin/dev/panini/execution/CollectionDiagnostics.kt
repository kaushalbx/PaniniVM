package dev.panini.execution

/** What goes wrong when a collection lacks what a sentence asks of it: one code and message for both backends. */
object CollectionDiagnostics {
    const val NOT_A_COLLECTION: String = "NOT_A_COLLECTION"
    const val EMPTY_LIST: String = "EMPTY_LIST"
    const val POSITION_OUT_OF_RANGE: String = "POSITION_OUT_OF_RANGE"
    const val ITEM_NOT_FOUND: String = "ITEM_NOT_FOUND"
    const val KEY_NOT_FOUND: String = "KEY_NOT_FOUND"
    const val MEMBER_TYPE: String = "MEMBER_TYPE"
    const val MIXED_MEMBERS: String = "MIXED_MEMBERS"
    const val SELECTION_COUNT: String = "SELECTION_COUNT"

    const val UNEQUAL: String = "UNEQUAL_CORRESPONDENCE"

    /** यथासङ्ख्यम् joins equal numbers of things (1.3.10 समानाम्). */
    fun unequal(given: Int, places: Int): ExecutionDiagnostic = ExecutionDiagnostic(UNEQUAL,
        "यथासङ्ख्यं समानानाम् एव, न $given इत्येषां $places इत्येतैः। (यथासङ्ख्यम् pairs equal numbers: $given given, $places places.)")

    fun notACollection(): ExecutionDiagnostic = ExecutionDiagnostic(NOT_A_COLLECTION,
        "सूची, गणः कोशः वा अपेक्षितः। (This sentence requires a list, group or kośa to take members from.)")

    fun empty(): ExecutionDiagnostic =
        ExecutionDiagnostic(EMPTY_LIST, "सूची रिक्ता, तस्यां सदस्यः नास्ति। (The list is empty, so it has no member to take.)")

    /** [position] is not among `1..last`. */
    fun position(position: Long, last: Int): ExecutionDiagnostic = when {
        last == 0 -> empty()
        position < 1L -> ExecutionDiagnostic(POSITION_OUT_OF_RANGE,
            "$position इति स्थानं नास्ति। ($position is not a position: positions count from एक (1).)")
        else -> ExecutionDiagnostic(POSITION_OUT_OF_RANGE,
            "$position इति स्थानं नास्ति, अन्तिमं स्थानं $last। (There is no position $position; the last is $last.)")
    }

    fun itemNotFound(item: SanskritValue): ExecutionDiagnostic = ExecutionDiagnostic(ITEM_NOT_FOUND,
        "'${item.toDisplayText()}' सूच्यां नास्ति। ('${item.toDisplayText()}' is not present in the collection.)")

    const val MEMBER_NOT_CHOSEN: String = "MEMBER_NOT_CHOSEN"

    fun memberNotChosen(count: Int, key: String): ExecutionDiagnostic = ExecutionDiagnostic(MEMBER_NOT_CHOSEN,
        "$count सन्ति, कस्य '$key' इति न उक्तम्। (There are $count of them; say whose '$key', or use the plural for all of them.)")

    fun keyNotFound(kosha: SanskritValue.Rupa, key: String): ExecutionDiagnostic = ExecutionDiagnostic(KEY_NOT_FOUND,
        "'$key' इति कुञ्जी नास्ति। (${kosha.schema} has no key $key" +
            (if (kosha.fields.isEmpty()) "; it is empty.)" else "; its keys are ${kosha.fields.keys.joinToString()}.)"))

    fun memberType(type: ListMemberType): ExecutionDiagnostic = ExecutionDiagnostic(MEMBER_TYPE,
        "अयं सदस्यः सूच्याः प्रकारेण न युज्यते। (The list takes only ${type.name.lowercase()} members.)")

    fun mixedMembers(): ExecutionDiagnostic = ExecutionDiagnostic(MIXED_MEMBERS,
        "सदस्याः समानप्रकाराः न सन्ति। (Sort requires members of one comparable typed kind (number, ordinal, rational, text, or truth).)")

    /** [two]: a dual यद्, which selects two; otherwise a singular one, which selects one. */
    fun selectionCount(two: Boolean, count: Int): ExecutionDiagnostic = ExecutionDiagnostic(SELECTION_COUNT,
        (if (two) "द्विवचनान्तं 'यद्' द्वौ सदस्यौ अपेक्षते" else "एकवचनान्तं 'यद्' एकं सदस्यम् अपेक्षते") + ", किन्तु लब्धानां सङ्ख्या $count। (" +
            (if (two) "Dual यद् selects exactly two members" else "Singular यद् selects exactly one member") +
            ", but $count satisfy it; write the plural (यद् + जस् … तद्) for any number.)")

    fun failure(diagnostic: ExecutionDiagnostic): ExecutionResult.Failure =
        ExecutionResult.Failure(ExecutionError.INVALID_VALUE, diagnostic.message, diagnostic = diagnostic)
}
