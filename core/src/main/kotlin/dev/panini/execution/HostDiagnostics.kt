package dev.panini.execution

import java.io.File

/** A failure of what the host supplies (a file, a document), carrying its code and message. */
class HostException(val diagnostic: ExecutionDiagnostic, cause: Throwable? = null) :
    IllegalArgumentException(diagnostic.message, cause) {
    fun toFailure(): ExecutionResult.Failure = HostDiagnostics.failure(diagnostic)
}

/** What goes wrong outside the program itself, in its files and its input: one code and message for both backends. */
object HostDiagnostics {
    const val PROGRAM_NOT_FOUND: String = "PROGRAM_NOT_FOUND"
    const val PROGRAM_UNREADABLE: String = "PROGRAM_UNREADABLE"
    const val PROJECT_TOO_LARGE: String = "PROJECT_TOO_LARGE"
    const val DOCUMENT_NAME: String = "DOCUMENT_NAME"
    const val DOCUMENT_NOT_FOUND: String = "DOCUMENT_NOT_FOUND"
    const val DOCUMENT_UNREADABLE: String = "DOCUMENT_UNREADABLE"
    const val DOCUMENT_UNWRITABLE: String = "DOCUMENT_UNWRITABLE"
    const val INVALID_INPUT: String = "INVALID_INPUT"
    const val INPUT_ENDED: String = "INPUT_ENDED"
    const val INPUT_CANCELLED: String = "INPUT_CANCELLED"

    fun programNotFound(file: File) = ExecutionDiagnostic(PROGRAM_NOT_FOUND,
        "'${file.name}' इति कार्यक्रमः न विद्यते। (PaniniVM script file not found: ${file.path})")

    fun programUnreadable(file: File) = ExecutionDiagnostic(PROGRAM_UNREADABLE,
        "'${file.name}' इति कार्यक्रमः पठितुं न शक्यते। (Cannot read the PVM file ${file.path}.)")

    fun projectTooLarge(folder: File, limit: Int) = ExecutionDiagnostic(PROJECT_TOO_LARGE,
        "'${folder.name}' इति कोष्ठे अतिबहवः लेखाः सन्ति। ('${folder.path}' holds more than $limit files, so it is " +
            "not read as a PVM project; move the script into its own folder.)")

    /** The text of a PVM file, or the coded failure of reading it. */
    fun readProgram(file: File, read: (File) -> String = { it.readText() }): String {
        if (!file.exists()) throw HostException(programNotFound(file))
        return try { read(file) } catch (failure: java.io.IOException) { throw HostException(programUnreadable(file), failure) }
    }

    fun documentNameNotWord(name: String) = ExecutionDiagnostic(DOCUMENT_NAME,
        "लेखस्य नाम शब्दः भवेत्; '$name' न। (A document's name must be a word, not '$name'.)")

    fun documentNameIsPath(name: String) = ExecutionDiagnostic(DOCUMENT_NAME,
        "'$name' लेखस्य नाम, न मार्गः: लेखाः कार्यक्रमस्य स्वस्मिन् कोष्ठे एव भवन्ति। " +
            "(A document is named by one word in the program's own folder.)")

    fun documentNotFound(file: File) = ExecutionDiagnostic(DOCUMENT_NOT_FOUND,
        "'${file.name}' इति लेखः न विद्यते। (No document '${file.name}' in ${file.parentFile}.)")

    fun documentUnreadable(file: File) = ExecutionDiagnostic(DOCUMENT_UNREADABLE,
        "'${file.name}' इति लेखः पठितुं न शक्यते। (Cannot read the document '${file.name}'.)")

    fun documentUnwritable(file: File) = ExecutionDiagnostic(DOCUMENT_UNWRITABLE,
        "'${file.name}' इति लेखे लेखितुं न शक्यते। (Cannot write the document '${file.name}'.)")

    fun invalidInput(message: String) = ExecutionDiagnostic(INVALID_INPUT, message)

    fun inputEnded(name: String) = ExecutionDiagnostic(INPUT_ENDED,
        "$name पठनकाले निवेशः समाप्तः। (Execution stopped at end of input while reading $name.)")

    fun inputCancelled(name: String) = ExecutionDiagnostic(INPUT_CANCELLED,
        "$name पठनकाले निवेशः निरस्तः। (Execution cancelled while reading $name.)")

    fun failure(diagnostic: ExecutionDiagnostic, error: ExecutionError = ExecutionError.INVALID_VALUE) =
        ExecutionResult.Failure(error, diagnostic.message, diagnostic = diagnostic)
}
