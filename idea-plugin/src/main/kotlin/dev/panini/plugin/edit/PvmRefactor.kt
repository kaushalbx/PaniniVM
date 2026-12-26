package dev.panini.plugin.edit

import com.intellij.openapi.util.TextRange
import dev.panini.execution.Imports
import dev.panini.execution.NaturalScriptStop
import dev.panini.execution.NaturalUpdate
import dev.panini.execution.NamedPrakriyaArgumentResolver
import dev.panini.execution.PrakriyaArgumentResolution
import dev.panini.execution.PrakriyaRegistry
import dev.panini.execution.PrakriyaSignatureDeclarationParser
import dev.panini.execution.PrakriyaValueType
import dev.panini.execution.PvmScript
import dev.panini.execution.RangeDeclarationReading
import dev.panini.execution.ShouldStatement
import dev.panini.execution.StoredNames
import dev.panini.execution.registerDeclarations
import dev.panini.plugin.PvmSuppression
import dev.panini.plugin.isPvmLexicalRoot
import dev.panini.sankhya.PrimitiveSankhya
import dev.panini.core.SupAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.execution.PrakriyaArgumentBindingKind
import dev.panini.execution.PrakriyaSignature
import dev.panini.execution.ProcedureResultStatement
import dev.panini.execution.ResolvedPrakriyaArgument
import dev.panini.execution.PvmScriptStatement
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SupBearingPada
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Prakriya
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.Ukti
import dev.panini.vyakaranam.ast.depthFirst

/**
 * Refactorings of a program's text. A procedure without inputs shares its caller's values (§11.4), so sentences may move into one and
 * out of it without a change of meaning; what would not keep its meaning there is refused with the reason.
 */
internal object PvmRefactor {
    private const val INDENT = "    "
    private const val RESULT = "फल"

    /** The sentences [selection] covers, to the end of the last, or the sentence at the caret where nothing is selected. */
    fun sentences(text: String, document: ProgramDocument, selection: TextRange): TextRange? {
        val plain = withoutComments(text)
        if (selection.isEmpty) return document.itemSpans.firstOrNull { selection.startOffset in it.start..it.endExclusive }?.let { whole(plain, it.start, it.endExclusive) }
        val start = (selection.startOffset until selection.endOffset).firstOrNull { !plain[it].isWhitespace() } ?: return null
        val end = (selection.endOffset downTo start + 1).first { !plain[it - 1].isWhitespace() }
        val before = plain.substring(0, start).trimEnd()
        val begins = before.isEmpty() || before.last() in "।॥" || before.split(Regex("\\s+")).last() == "अथ"
        return if (begins && plain[end - 1] in "।॥") TextRange(start, end) else null
    }

    /** An item's span may leave out its delimiter. */
    private fun whole(plain: String, start: Int, end: Int): TextRange {
        val last = (end downTo start + 1).first { !plain[it - 1].isWhitespace() }
        if (plain[last - 1] in "।॥") return TextRange(start, last)
        return TextRange(start, plain.indexOfAny(charArrayOf('।', '॥'), last).let { if (it < 0) end else it + 1 })
    }

    /** The kinds an input is declared with (§11.2.2). */
    val kinds = listOf("सङ्ख्या", "शब्द", "सूची", "पूरण", "सीमा", "कोश")

    /** The values the program has before [range] that its sentences use and do not set, each with its kind where the program shows it. */
    fun inputs(text: String, document: ProgramDocument, range: TextRange): Map<String, String?> {
        val moved = range.substring(text)
        val used = words(moved)
        val here = parsed(moved.dropLast(1) + "।")?.let { valueNames(moved, it) }.orEmpty()
        val before = withoutComments(text).substring(0, range.startOffset)
        return (valueNames(text, document) - here).filter { it in used && it in words(before) }.associateWith { kind(before, it) }
    }

    private fun kind(before: String, name: String): String? {
        val stem = Regex.escape(name)
        if (Regex("इति\\s+$stem\\s*\\+\\s*सुँ").containsMatchIn(before)) return "सूची"
        val placed = Regex("(?:^|[।॥])\\s*([^\\s+।॥]+)\\s*\\+\\s*[^\\s+।॥]+\\s+$stem\\s*\\+\\s*ङि\\s+स्था\\s*\\+\\s*णिच्").findAll(before).map { it.groupValues[1] }.toList()
        return "सङ्ख्या".takeIf { placed.isNotEmpty() && placed.all { PrimitiveSankhya.fromAnnotatedPratipadika(it) != null } }
    }

    /** What a person wrote as inputs: `अङ्क सङ्ख्या, दत्त सूची`. */
    fun readInputs(written: String): Map<String, String> = written.split(',').map(String::trim).filter(String::isNotEmpty).associate { input ->
        val parts = input.split(Regex("\\s+"))
        if (parts.size != 2 || parts[1] !in kinds) throw CannotEdit("Write each input with its kind, as in अङ्क सङ्ख्या. The kinds are ${kinds.joinToString()}.")
        parts[0] to parts[1]
    }

    /**
     * Moves the sentences of [range] into a procedure and leaves a call. With [inputs] the call has its own values (§11.4), so a name
     * the sentences set must not be wanted outside them.
     */
    fun extract(text: String, document: ProgramDocument, range: TextRange, name: String, inputs: Map<String, String> = emptyMap()): List<Edit> {
        if (!isPvmLexicalRoot(name)) throw CannotEdit("A procedure's name is one stem, without an ending.")
        if (name in words(text)) throw CannotEdit("'$name' already stands in this program.")
        val moved = range.substring(text)
        val close = moved.last()
        val body = parsed(moved.dropLast(1) + "।") ?: throw CannotEdit("Select whole sentences.")
        val nodes = body.items.map { (it as? Ukti)?.body ?: throw CannotEdit("A declaration stays at the top of the program.") }
        nodes.forEach { refuse(it, "in a procedure") }
        if (Imports.all(moved).isNotEmpty()) throw CannotEdit("An import stays at the top of the program.")
        val item = document.itemSpans.firstOrNull { range.startOffset >= it.start && range.startOffset <= it.endExclusive } ?: throw CannotEdit("Select whole sentences.")
        val at = PvmSuppression.sentenceLine(text, item.start)
        if (inputs.isNotEmpty()) checkInputs(text, document, range, item.start, inputs.keys)
        val declared = inputs.entries.joinToString("") { (input, kind) -> "$INDENT$input + सुँ नाम मान + सुँ $kind + सुँ असँ + लट् + तिप् ।\n" }
        val given = inputs.keys.joinToString("") { "$it + अम् " } + if (inputs.size > 1) "च " else ""
        val declaration = "$name + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n$declared${indented(text, range, INDENT).dropLast(1)}॥\n\n"
        val edits = listOf(Edit(TextRange(at, at), declaration), Edit(range, "$given$name + टा कृ + लोट् + सिप् $close"))
        val changed = parsed(edits.applyTo(text)) ?: throw CannotEdit("The program would not be grammatical.")
        val definition = procedure(changed, name) ?: throw CannotEdit("The program would not be grammatical.")
        // A word such as प्रथम + अम् सङ्ख्या + अम् would become an input of the procedure.
        if (runCatching { definition.signature.parameters.map { it.nameStem } != inputs.keys.toList() || definition.nishedhaGuards.isNotEmpty() }.getOrDefault(true))
            throw CannotEdit("In a procedure these sentences would name its inputs.")
        return edits
    }

    private fun checkInputs(text: String, document: ProgramDocument, range: TextRange, item: Int, inputs: Set<String>) {
        val known = inputs(text, document, range).keys
        (inputs - known).firstOrNull()?.let { throw CannotEdit("'$it' is not a value these sentences take from the program and leave as it is.") }
        val moved = range.substring(text)
        val outside = words(text.substring(0, range.startOffset)) + words(text.substring(range.endOffset))
        // What the program itself set before the call is the program's, and the call changes it; anything else ends with the call.
        val lasting = lasting(text, document, item)
        parsed(moved.dropLast(1) + "।")?.let { valueNames(moved, it) }.orEmpty().firstOrNull { it in outside && it !in lasting }
            ?.let { throw CannotEdit("'$it' is set here and used elsewhere, but a procedure with inputs keeps it to itself.") }
        if (Regex("(?<![^\\s।॥])फल\\s*\\+").containsMatchIn(withoutComments(moved).substringBefore('।')))
            throw CannotEdit("These sentences begin with the result of the one before them.")
    }

    /** A sentence that only calls a procedure, and the words it gives it. */
    private class Call(val range: TextRange, val given: List<SubantaPada>)

    /**
     * Puts the sentences of procedure [name] in place of its calls: the one at [call], or every one, and then its declaration goes.
     * An input becomes the name the call gives, or is first given its value where the call gives something else.
     */
    fun inline(text: String, document: ProgramDocument, name: String, call: Int?, usedElsewhere: Boolean): List<Edit> {
        val index = document.items.indices.filter { (document.items[it] as? Prakriya)?.nameIdentity == name }.singleOrNull()
            ?: throw CannotEdit("'$name' is not declared once in this file.")
        val declaration = document.items[index] as Prakriya
        val definition = procedure(document, name) ?: throw CannotEdit("'$name' cannot be read as a procedure.")
        val signature = runCatching { definition.signature }.getOrNull() ?: throw CannotEdit("'$name' cannot be read as a procedure.")
        if (signature.hasTypedParticipants || signature.parameters.isEmpty() && signature.argumentType != null)
            throw CannotEdit("The inputs of '$name' have no names, so its sentences cannot stand alone.")
        val declarations = definition.body.count(PrakriyaSignatureDeclarationParser::isDeclaration)
        // फल + सुँ राशि + सुँ असँ + लट् + तिप् at the end says what the call gives; what reads that afterwards can read राशि itself.
        val returned = definition.body.drop(declarations).lastOrNull()?.let { returned(it, signature) }
        if (returned == null && (signature.resultSchema != null || signature.resultType == PrakriyaValueType.RUPA))
            throw CannotEdit("'$name' makes a कोश as its result, which its sentences alone would not.")
        declaration.body.drop(declarations).dropLast(if (returned == null) 0 else 1).forEach { refuse(it, "outside a procedure") }
        val plain = withoutComments(text)
        val header = document.prakriyaHeaderSpans[index]?.endExclusive ?: throw CannotEdit("'$name' cannot be read as a procedure.")
        val whole = whole(plain, document.itemSpans[index].start, document.itemSpans[index].endExclusive)
        var from = (header until whole.endOffset).first { !plain[it].isWhitespace() && plain[it] != '।' }
        // The declarations of the inputs open the body and are not sentences of it.
        repeat(declarations) {
            val end = plain.indexOf('।', from)
            if (end < 0 || end >= whole.endOffset) throw CannotEdit("'$name' has no sentences.")
            from = (end + 1 until whole.endOffset).first { !plain[it].isWhitespace() }
        }
        val bodyRange = TextRange(from, whole.endOffset)
        if (name in words(bodyRange.substring(text))) throw CannotEdit("'$name' calls itself.")

        val stem = Regex.escape(name)
        val calls = Regex("(?<![^\\s।॥])$stem\\s*\\+\\s*टा\\s+(?:कृ|डुकृञ्)\\s*\\+\\s*(?:उ\\s*\\+\\s*)?लोट्\\s*\\+\\s*सिप्\\s*[।॥]").findAll(plain)
            .mapNotNull { call(plain, document, it.range.first, it.range.last + 1) }.toList()
        val chosen = if (call == null) calls else calls.filter { it.range.containsOffset(call) }
        val mentions = Regex("(?<![^\\s।॥])$stem(?=\\s*\\+)").findAll(plain).map { it.range.first }.filter { !whole.contains(it) }.toList()
        if (call != null && chosen.isEmpty()) throw CannotEdit("This call is part of a longer sentence.")
        if (call == null && mentions.any { at -> calls.none { it.range.contains(at) } }) throw CannotEdit("'$name' is also called inside a longer sentence.")
        if (chosen.isEmpty()) throw CannotEdit("'$name' is not called in this file.")
        // The sentence that says the result is left out, unless the call it stands for ends a procedure and so gives that one's result.
        val edits = chosen.flatMap { one ->
            val renamed = mutableMapOf<String, String>()
            val body = given(text, document, definition, whole, bodyRange, one, renamed).trimStart()
            if (returned == null || endsProcedure(document, one)) return@flatMap listOf(Edit(one.range, body.dropLast(1) + plain[one.range.endOffset - 1]))
            val kept = body.dropLast(1).trimEnd().let { it.substring(0, it.lastIndexOf('।') + 1) }
            val reads = readers(text, document, one, chosen, returned, renamed)
            listOf(if (kept.isEmpty()) Edit(TextRange(one.range.startOffset, Regex("\\s*").matchAt(text, one.range.endOffset)!!.range.last + 1), "")
                else Edit(one.range, kept.dropLast(1) + plain[one.range.endOffset - 1])) + reads
        }
        val removes = !usedElsewhere && mentions.all { at -> chosen.any { it.range.contains(at) } }
        val after = Regex("\\s*").matchAt(text, whole.endOffset)!!.range.last + 1
        val all = if (removes) edits + Edit(TextRange(whole.startOffset, after), "") else edits
        parsed(all.applyTo(text)) ?: throw CannotEdit("The program would not be grammatical.")
        return all
    }

    /** The one word [sentence] says is the result of its procedure, or null where it says none. */
    private fun returned(sentence: PvmScriptStatement.Sentence, signature: PrakriyaSignature): SupBearingPada? {
        val invocation = sentence.ukti?.body as? Invocation ?: return null
        if (signature.parameters.any { it.nameStem == RESULT }) return null
        val value = (ProcedureResultStatement.analyze(invocation) as? ProcedureResultStatement.Analysis.Resolved)?.relation?.value as? SupBearingPada ?: return null
        return value.takeIf { it is SankhyaPada || it is SubantaPada && it.pratipadika is MulaPratipadika }
    }

    /** The sentences that come one after another where [call] is one of them, or null inside a loop or a condition. */
    private fun sentencesBeside(document: ProgramDocument, call: Call): Pair<Int?, List<Pair<ProgramNode, DocumentSourceSpan>>>? {
        fun holds(span: DocumentSourceSpan) = call.range.startOffset <= span.start && span.start < call.range.endOffset
        val top = document.items.zip(document.itemSpans).mapNotNull { (item, span) -> (item as? Ukti)?.let { it.body to span } }
        if (top.any { holds(it.second) }) return null to top
        return document.items.withIndex().firstNotNullOfOrNull { (at, item) ->
            (item as? Prakriya)?.body?.zip(document.prakriyaBodySpans[at].orEmpty())?.takeIf { body -> body.any { holds(it.second) } }?.let { at to it } }
    }

    private fun endsProcedure(document: ProgramDocument, call: Call): Boolean = sentencesBeside(document, call)?.let { (procedure, sentences) ->
        procedure != null && sentences.last().second.start >= call.range.startOffset } == true

    /**
     * The words फल that read the result of [call], each with the value [returned] in its case. Showing and placing leave फल as it is
     * (§11.1.1); a sentence that calls a procedure gives a new one. After any other it is not known, and a फल there is refused.
     */
    private fun readers(text: String, document: ProgramDocument, call: Call, chosen: List<Call>, returned: SupBearingPada, renamed: Map<String, String>): List<Edit> {
        val (_, sentences) = sentencesBeside(document, call) ?: throw CannotEdit("This call stands inside a loop or a condition, where its result may be read later.")
        val after = sentences.filter { it.second.start >= call.range.endOffset }
        if (after.isEmpty()) throw CannotEdit("The program ends with the result of this call.")
        val written = returned.sourceText.substringBeforeLast('+').trim()
        val stem = renamed[written] ?: written
        val isName = returned is SubantaPada && PrimitiveSankhya.fromAnnotatedPratipadika(written) == null
        val vacana = returned.sup.affixCandidates.first { it.vibhakti == Vibhakti.PRATHAMA }.vacana
        var known = true
        val edits = mutableListOf<Edit>()
        for ((node, span) in after) {
            val sentence = withoutComments(text).substring(span.start, span.endExclusive)
            val reads = places(text, RESULT).filter { it.startOffset >= span.start && it.endOffset <= span.endExclusive }
            val simple = node is Invocation
            if (reads.isNotEmpty()) {
                if (!known || !simple) throw CannotEdit("'फल' is read again later, where it may no longer be the result of this call.")
                val words = document.wordsAround(span.start).filterIsInstance<SubantaPada>()
                for (read in reads) {
                    if (chosen.any { it.range.contains(read) }) throw CannotEdit("The result of this call goes into another call of it.")
                    val word = words.singleOrNull { it.range!!.contains(read) } ?: throw CannotEdit("'फल' is part of a longer word here.")
                    val case = word.sup.affixCandidates.firstOrNull { it.vacana == Vacana.EKAVACANA }?.vibhakti
                    if (case == null || !isName && vacana != Vacana.EKAVACANA && case == Vibhakti.PRATHAMA)
                        throw CannotEdit("'फल' cannot be changed to '$stem' here, because the verb would not agree with it.")
                    edits += Edit(word.range!!, "$stem + ${SupAffix.entries.first { it.vibhakti == case && it.vacana == vacana }.upadesha}")
                }
            }
            val set = if (simple) StoredNames.of(sentence) + NaturalUpdate.changedNames(node as Invocation) else emptySet()
            known = when {
                !simple -> false
                isName && stem in set -> false
                set.isNotEmpty() || SHOWN.containsMatchIn(sentence) -> known
                CALLED.containsMatchIn(sentence) -> return edits
                else -> false
            }
        }
        return edits
    }

    private val SHOWN = Regex("मुद्र्\\s*\\+\\s*णिच्\\s*\\+\\s*लोट्\\s*\\+\\s*सिप्\\s*[।॥]?\\s*$")
    private val CALLED = Regex("\\+\\s*टा\\s+(?:कृ|डुकृञ्)\\s*\\+\\s*(?:उ\\s*\\+\\s*)?लोट्\\s*\\+\\s*सिप्\\s*[।॥]?\\s*$")

    /** The value the declaration gives an input its call leaves unsaid, as what is placed. */
    private fun default(definition: dev.panini.execution.Prakriya, input: String): String {
        val value = definition.body.firstOrNull { PrakriyaSignatureDeclarationParser.default(it)?.name == input }
            ?.let { ((it.ukti?.body as? Invocation)?.vakya)?.padas?.getOrNull(3) as? SupBearingPada }
            ?: throw CannotEdit("This call does not give every input of '${definition.nameStem}'.")
        val vacana = value.sup.affixCandidates.first { it.vibhakti == Vibhakti.PRATHAMA }.vacana
        return "${value.sourceText.substringBeforeLast('+').trim()} + ${SupAffix.entries.first { it.vibhakti == Vibhakti.DVITIYA && it.vacana == vacana }.upadesha}"
    }

    /** The call whose procedure is named at [at], where the sentence says nothing but what is given to it. */
    private fun call(plain: String, document: ProgramDocument, at: Int, end: Int): Call? {
        var start = at
        while (!alone(plain, start)) {
            start = plain.substring(0, start).trimEnd().indexOfLast { it.isWhitespace() || it in "।॥" } + 1
        }
        val before = document.wordsAround(at).filter { it.range!!.startOffset >= start && it.range!!.endOffset <= at }
        val given = before.filterNot { (it as? AvyayaPada)?.form == "च" }
        if (given.any { word -> word !is SubantaPada || !word.sup.supports(Vibhakti.DVITIYA) && !word.sup.supports(Vibhakti.SAPTAMI) }) return null
        // Whatever is no word of its own, such as यदि, makes the sentence more than a call.
        val rest = given.fold(plain.substring(start, at)) { left, word ->
            left.replaceRange(word.range!!.startOffset - start, word.range!!.endOffset - start, " ".repeat(word.range!!.length)) }
        if (rest.split(Regex("\\s+")).any { it.isNotEmpty() && it != "च" }) return null
        return Call(TextRange(start, end), given.filterIsInstance<SubantaPada>())
    }

    /** The sentences of the procedure as they stand in place of [call]. */
    private fun given(text: String, document: ProgramDocument, definition: dev.panini.execution.Prakriya, whole: TextRange, bodyRange: TextRange, call: Call,
        renamed: MutableMap<String, String>): String {
        val indent = lineIndent(text, call.range.startOffset)
        val written = bodyRange.substring(text)
        val body = indented(text, bodyRange, indent)
        val parameters = definition.signature.parameters
        if (parameters.isEmpty()) {
            if (call.given.isNotEmpty()) throw CannotEdit("'${definition.nameStem}' takes no inputs by name, so its sentences cannot stand alone.")
            return body
        }
        val arguments = (NamedPrakriyaArgumentResolver.resolve(call.given, definition.signature) as? PrakriyaArgumentResolution.Success)?.arguments
            ?.let { said -> said + parameters.drop(said.size).filter { it.default != null }.map(ResolvedPrakriyaArgument::default) }
        if (arguments == null || arguments.size != parameters.size || arguments.any { it.argument.pada == null && it.bindingKind != PrakriyaArgumentBindingKind.DEFAULT })
            throw CannotEdit("This call does not give every input of '${definition.nameStem}'.")

        val inside = words(written)
        val outside = words(text.substring(0, minOf(whole.startOffset, call.range.startOffset))) +
            words(text.substring(minOf(whole.endOffset, call.range.endOffset), maxOf(whole.startOffset, call.range.startOffset))) +
            words(text.substring(maxOf(whole.endOffset, call.range.endOffset)))
        val sentences = parsed(written.dropLast(1) + "।") ?: throw CannotEdit("'${definition.nameStem}' has no sentences.")
        val set = valueNames(written, sentences)
        val names = parameters.map { it.nameStem }.toSet()
        val lasting = lasting(text, document, call.range.startOffset)
        (set - names).firstOrNull { it in outside && it !in lasting }
            ?.let { throw CannotEdit("'$it' belongs to '${definition.nameStem}' alone, but the program uses that name for something else.") }
        val values = valueNames(text.replaceRange(whole.startOffset, whole.endOffset, " ".repeat(whole.length)), document(text, whole)) +
            dev.panini.execution.LocalNames.at(text, call.range.startOffset).parameters.map { it.nameStem }

        val placed = mutableListOf<String>()
        parameters.zip(arguments).forEach { (parameter, argument) ->
            val input = parameter.nameStem
            if (inside.any { '-' in it && input in it.split('-') }) throw CannotEdit("'$input' is part of a compound in '${definition.nameStem}'.")
            val word = argument.argument.pada as? SubantaPada
            val source = word?.range?.substring(text) ?: default(definition, input)
            val parts = WordParts(source, TextRange(0, source.length)).parts.map(Edit::text)
            val value = parts.first().takeIf { word != null && parts.size == 2 && it in values }
            val asProcedure = Regex("(?<![^\\s।॥])${Regex.escape(input)}\\s*\\+\\s*टा(?=\\s)").containsMatchIn(withoutComments(written)) && parameter.type == PrakriyaValueType.SHABDA
            when {
                asProcedure && (value != null || parts.size != 2 || input in set || parts.first() in inside) ->
                    throw CannotEdit("'$input' holds the name of a procedure, which its sentences alone would not know.")
                asProcedure -> renamed[input] = parts.first()
                // The program's own name may stand for the input as long as the sentences leave it as it is.
                value != null && input !in set && value !in set && (value == input || value !in inside - names) -> renamed[input] = value
                input in outside -> throw CannotEdit("The input '$input' needs its own value here, but the program uses that name for something else.")
                else -> placed += "$source $input + ङि स्था + णिच् + लोट् + सिप् ।"
            }
        }
        // Each is given its value in turn, so none may be read after a name it uses was given another.
        if (placed.isNotEmpty() && Regex("(?<![^\\s।॥])फल\\s*\\+").containsMatchIn(withoutComments(written).substringBefore('।')))
            throw CannotEdit("The first sentence of '${definition.nameStem}' takes the result before the call.")
        if (placed.size > 1 && call.given.any { it.range!!.substring(text).substringBefore('+').trim() == "फल" })
            throw CannotEdit("The call gives the result before it, which would change on the way.")
        // All at once, so that two inputs may change names with each other.
        val changed = renamed.flatMap { (input, value) -> places(body, input).map { Edit(it, value) } }.applyTo(body)
        return placed.joinToString("") { "$indent$it\n" } + changed
    }

    /** The program without the declaration at [whole], to ask what names it gives values to. */
    private fun document(text: String, whole: TextRange): ProgramDocument =
        parsed(text.replaceRange(whole.startOffset, whole.endOffset, " ".repeat(whole.length))) ?: throw CannotEdit("The program would not be grammatical.")

    /** What the program itself set before [offset]: a call changes it, while anything else a call sets ends with the call. */
    private fun lasting(text: String, document: ProgramDocument, offset: Int): Set<String> {
        val item = document.itemSpans.indexOfFirst { offset >= it.start && offset <= it.endExclusive }
        if (document.items[item] is Prakriya) return emptySet()
        // What another procedure sets may be its own.
        val plain = withoutComments(text)
        return document.items.take(item).withIndex().filter { it.value is Ukti }
            .flatMap { (at, _) -> StoredNames.of(plain.substring(document.itemSpans[at].start, document.itemSpans[at].endExclusive)) }.toSet()
    }

    /** What means one thing in a procedure and another outside it. */
    private fun refuse(node: ProgramNode, where: String) {
        val invocations = node.depthFirst(includeLoopConditions = true).filterIsInstance<Invocation>().toList()
        val written = withoutComments(node.sourceText).filterNot(Char::isWhitespace)
        when {
            invocations.any(NaturalScriptStop::matches) -> throw CannotEdit("विरम stops something else $where.")
            invocations.any { ShouldStatement.condition(it) != null } -> throw CannotEdit("A भवेत् check is the procedure's own promise there, so it means something else $where.")
            RangeDeclarationReading.boundary(node) != null -> throw CannotEdit("A range holds only in the procedure that declares it.")
            Regex("(^|[।॥])फल\\+सुँ.*(असँ|अस्)\\+लट्\\+तिप्").containsMatchIn(written) -> throw CannotEdit("'फल + सुँ … असँ + लट् + तिप्' returns from a procedure, so it means something else $where.")
            written.startsWith("यदायदा") -> throw CannotEdit("A यदा यदा rule stays where it is.")
        }
    }

    /** Whether a sentence begins at [offset]. */
    private fun alone(plain: String, offset: Int): Boolean = plain.substring(0, offset).trimEnd().let { before ->
        before.isEmpty() || before.last() in "।॥" || before.split(Regex("\\s+")).last() == "अथ"
    }

    private fun lineIndent(text: String, offset: Int): String = text.substring(text.lastIndexOf('\n', offset - 1) + 1, offset).takeWhile { it == ' ' || it == '\t' }

    /** The lines of [range], moved so that its first stands at [indent] and the others keep their place beside it. */
    private fun indented(text: String, range: TextRange, indent: String): String {
        val own = lineIndent(text, range.startOffset)
        return range.substring(text).split('\n').mapIndexed { index, line ->
            when { index == 0 -> indent + line; line.isBlank() -> ""; line.startsWith(own) -> indent + line.removePrefix(own); else -> indent + line.trimStart() }
        }.joinToString("\n")
    }

    private fun procedure(document: ProgramDocument, name: String) = PrakriyaRegistry().also { it.registerDeclarations(PvmScript.fromDocument(document), null) }
        .all().singleOrNull { it.nameStem == name }

    /** Every stem written in the program, outside its comments. */
    fun words(text: String): Set<String> = STEM.findAll(withoutComments(text)).map { it.value }.toSet()

    private val STEM = Regex("[^\\s+।॥#]+")
    private val AFTER_PLUS = Regex("\\+\\s*$")

    private fun changedNames(document: ProgramDocument): Set<String> = document.items
        .flatMap { item -> when (item) { is Ukti -> listOf(item.body); is Prakriya -> item.body; else -> emptyList() } }
        .flatMap { it.depthFirst(includeLoopConditions = true) }.filterIsInstance<Invocation>().flatMap { NaturalUpdate.changedNames(it) }.toSet()

    /** The names the program gives to values: by स्थापय, by भवतु and other changes, by an इति list, and as the member of a loop. */
    fun valueNames(text: String, document: ProgramDocument): Set<String> = StoredNames.of(withoutComments(text)) + changedNames(document) +
        Regex("इति\\s+(?:[^।॥]*?\\s)?([^\\s+।॥]+)\\s*\\+\\s*सुँ\\s+(?:असँ|अस्)\\s*\\+\\s*लट्").findAll(withoutComments(text)).map { it.groupValues[1] } +
        document.items.flatMap { item -> when (item) { is Ukti -> listOf(item.body); is Prakriya -> item.body; else -> emptyList() } }
            .flatMap { it.depthFirst(includeLoopConditions = true) }.filterIsInstance<dev.panini.vyakaranam.ast.ForEach>()
            .flatMap { listOfNotNull(it.member, it.index) }.map { withoutComments(it.sourceText).substringBefore('+').trim() }

    /** The places where a word's stem is [name]. */
    fun places(text: String, name: String): List<TextRange> = withoutComments(text).let { plain ->
        STEM.findAll(plain).filter { it.value == name && !AFTER_PLUS.containsMatchIn(plain.substring(maxOf(0, it.range.first - 20), it.range.first)) }
            .map { TextRange(it.range.first, it.range.last + 1) }.toList()
    }

    fun rename(text: String, name: String, to: String): List<Edit> {
        if (to.isBlank() || !to.split('-').all(::isPvmLexicalRoot)) throw CannotEdit("A name is one stem, without an ending.")
        if (to in words(text)) throw CannotEdit("'$to' already stands in this program, and the two would become one.")
        val edits = places(text, name).map { Edit(it, to) }
        parsed(edits.applyTo(text)) ?: throw CannotEdit("With the name '$to' the program would not be grammatical.")
        return edits
    }

    fun import(text: String, fileStem: String, procedure: String): Edit {
        val sentence = "$fileStem + ङसिँ $procedure + अम् आङ् + णीञ् + लोट् + सिप् ।\n"
        requireNotNull(Imports.of(sentence)) { "not an import" }
        // Below the comments the program opens with.
        val at = Regex("(?:[ \\t]*#[^\\n]*\\n)*").matchAt(text, 0)?.range?.last?.plus(1) ?: 0
        return Edit(TextRange(at, at), sentence)
    }
}
