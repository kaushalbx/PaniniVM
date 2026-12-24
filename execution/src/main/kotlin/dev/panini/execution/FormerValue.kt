package dev.panini.execution

import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.*

/**
 * What a name was, and what made it what it is:
 *
 * - `अङ्क + चरट् + अम्` (अङ्कचरम्), what was formerly अङ्क (5.3.53 भूतपूर्वे चरट्): its value before its last change.
 * - `अङ्क + सुँ किम् + तसिल् असँ + लट् + तिप्` (अङ्कः कुतः अस्ति, 5.3.7), "where is अङ्क from": the sentence that last changed it.
 *
 * Only a program that asks keeps them, for the names it asks about: after every sentence, `ततः` stage and loop round each name is
 * compared with what it was. A procedure keeps its own, begun anew by each call. In its closing test the whole call is one change,
 * so अङ्कचर is there what अङ्क was when the call began.
 */
object FormerValue {
    private const val MARK = "__pvm_kept_"
    private enum class Kept { SEEN, FORMER, CAUSE, START }

    private fun key(name: String, kept: Kept, inside: Boolean) = "$MARK$kept${if (inside) "_INSIDE" else ""}:$name"

    internal fun isKept(text: String): Boolean = text.startsWith(MARK)
    internal fun plain(value: SanskritValue?): String = (value as? SanskritValue.Shabda)?.text.orEmpty().substringAfter(':')

    /** Compares [names] with what they were and keeps what has changed; a note that [ChangeNote.begins] only begins. */
    fun note(note: ChangeNote, names: List<String>, read: (String) -> SanskritValue?, write: (String, SanskritValue?) -> Unit) {
        names.forEach { name ->
            val now = read(name)
            val seen = key(name, Kept.SEEN, note.inside)
            if (note.begins) {
                if (note.inside) {
                    write(key(name, Kept.FORMER, true), null)
                    write(key(name, Kept.CAUSE, true), null)
                    write(key(name, Kept.START, true), now)
                }
            } else {
                val before = read(seen)
                if (!Whenever.changed(listOf(before), listOf(now))) return@forEach
                if (before != null) write(key(name, Kept.FORMER, note.inside), before)
                write(key(name, Kept.CAUSE, note.inside), SanskritValue.Shabda(note.sentence))
            }
            write(seen, now)
        }
    }

    /** Whether [node] is a note this lowering wrote, no part of the program. */
    fun isNote(node: ProgramNode?): Boolean = (node as? Conditional)?.watch?.note != null

    /** The name `X + चरट्` speaks of, or null. */
    private fun former(pada: Pada): String? {
        fun strip(stem: Pratipadika): Pratipadika? = when (stem) {
            is MulaPratipadika -> stem.vikaras.takeIf(::carat)?.let { stem.copy(vikaras = it.dropLast(1)) }
            is KridantaPratipadika -> stem.vikaras.takeIf(::carat)?.let { stem.copy(vikaras = it.dropLast(1)) }
            is SamasaPratipadika -> stem.vikaras.takeIf(::carat)?.let { stem.copy(vikaras = it.dropLast(1)) }
                ?: stem.angas.lastOrNull()?.let { last -> strip(last.pratipadika)?.let { stem.copy(angas = stem.angas.dropLast(1) + last.copy(pratipadika = it)) } }
            else -> null
        }
        return ((pada as? SubantaPada)?.pratipadika)?.let(::strip)?.referenceKey()
    }

    private fun carat(vikaras: List<PratipadikaVikara>) = (vikaras.lastOrNull() as? TaddhitaVikara)?.affix == dev.panini.core.TaddhitaAffix.CARAT

    /** The name asked about in अङ्कः कुतः अस्ति, or null. */
    private fun caused(node: Invocation): String? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        if (sentence.padas.size != 3 || sentence.tinganta.lakara != dev.panini.core.Lakara.LAT ||
            sentence.tinganta.dhatu.mulaDhatu !in setOf("असँ", "अस्", "भू")) return null
        if (sentence.padas.none { pada -> pada is AvyayaPada && (pada.form == "कुतः" ||
                (pada.derivation as? AvyayaTaddhitaDerivation)?.let { it.pratipadika == "किम्" && it.pratyaya == "तसिल्" } == true) }) return null
        return sentence.padas.filterIsInstance<SubantaPada>().singleOrNull { it.sup.text == "सुँ" }?.pratipadika?.referenceKey()
    }

    private fun padas(pada: Pada): List<Pada> = if (pada is SamuccitaSubanta) pada.members else listOf(pada)

    private fun asked(nodes: List<ProgramNode>): Set<String> = nodes.flatMap(::everyNode).filterIsInstance<Invocation>()
        .flatMapTo(linkedSetOf()) { node -> node.vakya.padas.flatMap(::padas).mapNotNull(::former) + listOfNotNull(caused(node)) }

    private fun everyNode(node: ProgramNode): List<ProgramNode> = node.depthFirst().toList().let { all ->
        all + all.filterIsInstance<Sequence>().flatMap { it.stageChecks.values.flatten() }.flatMap(::everyNode) }

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> {
        val names = asked(statements.filterIsInstance<PvmScriptStatement.Sentence>().mapNotNull { it.program })
        return buildList {
            if (names.isNotEmpty()) add(standing(begins(names, inside = false)))
            for (statement in statements) when (statement) {
                is PvmScriptStatement.Sentence -> {
                    val ukti = statement.ukti
                    if (names.isEmpty() || ukti == null) { add(statement); continue }
                    add(statement.copy(ukti = ukti.copy(body = Notes(names, false).transform(ukti.body))))
                    add(standing(after(names, false, statement.text)))
                }
                is PvmScriptStatement.PrakriyaDefinition -> add(procedure(statement))
                else -> add(statement)
            }
        }
    }

    private fun procedure(definition: PvmScriptStatement.PrakriyaDefinition): PvmScriptStatement.PrakriyaDefinition {
        val names = asked(definition.body.mapNotNull { it.program }).ifEmpty { return definition }
        val written = definition.body.map { it.program }
        return definition.copy(body = listOf(standing(begins(names, inside = true))) + definition.body.flatMapIndexed { index, sentence ->
            val ukti = sentence.ukti ?: return@flatMapIndexed listOf(sentence)
            val closing = ShouldStatement.contractCode(written, index) == ShouldStatement.POSTCONDITION
            listOfNotNull(sentence.copy(ukti = ukti.copy(body = Notes(names, true, closing).transform(ukti.body))),
                standing(after(names, true, sentence.text)).takeUnless { ShouldStatement.contractCode(written, index) != null })
        })
    }

    private fun standing(node: Conditional) = PvmScriptStatement.Sentence(node.sourceText, Ukti(node.sourceText, body = node), false)

    private fun begins(names: Set<String>, inside: Boolean) = noteNode(names, ChangeNote("", begins = true, inside = inside))

    private fun after(names: Set<String>, inside: Boolean, sentence: String) = noteNode(names, ChangeNote(spokenForm(sentence), false, inside))

    private fun noteNode(names: Set<String>, note: ChangeNote): Conditional {
        val nothing = Invocation(NamaVakya("", emptyList()))
        return Conditional("", nothing, nothing, relation = ConditionalRelation.WHENEVER,
            watch = StandingWatch("", names.toList(), declares = false, note = note))
    }

    private val renderer by lazy { PvmUktiSadhaka() }

    /** The sentence as it is read (अङ्कं पञ्चभिः वर्धय), or as it is written when it cannot be. */
    private fun spokenForm(sentence: String): String {
        val written = sentence.trim().removeSuffix("।").removeSuffix("॥").trim()
        return runCatching { synchronized(this) { renderer.sadhayaLine("$written ।") }.trim().removeSuffix("।").trim() }.getOrNull()?.takeIf { it.isNotEmpty() } ?: written
    }

    /** Puts the kept values where they are asked for, and a note after each stage, round and branch that can change a name. */
    private class Notes(private val names: Set<String>, private val inside: Boolean, private val closing: Boolean = false) : ProgramNodeTransformer() {
        private fun note(sentence: String) = after(names, inside, sentence)

        private fun value(pada: Pada): Pada {
            if (pada is SamuccitaSubanta) return pada.copy(members = pada.members.map { value(it) as SupBearingPada })
            val name = former(pada) ?: return pada
            pada as SubantaPada
            return AskedValue.pada(AskedValue.FORMER, key(name, if (closing) Kept.START else Kept.FORMER, inside), pada.sup, pada.sourceText).inheritLocation(pada)
        }

        override fun visitInvocation(node: Invocation): ProgramNode {
            caused(node)?.let { name ->
                val asked = AskedValue.pada(AskedValue.CAUSE, key(name, Kept.CAUSE, inside), SupPratyaya("अम्", "अम्"), node.vakya.padas.first().sourceText)
                return node.withPadas(listOf(asked, PRINT), PRINT)
            }
            val padas = node.vakya.padas.map(::value)
            return if (padas.indices.all { padas[it] === node.vakya.padas[it] }) node else node.withPadas(padas)
        }

        override fun visitSequence(node: Sequence): ProgramNode {
            val changed = super.visitSequence(node) as Sequence
            return changed.copy(stageChecks = node.statements.indices.associateWith { index ->
                listOf(note(written(node.statements[index]))) + node.stageChecks[index].orEmpty().flatMap { listOf(transform(it), note(written(it))) } })
        }

        private fun noted(body: ProgramNode, written: ProgramNode): ProgramNode =
            if (body is Sequence && body.stageChecks.isNotEmpty()) body
            else Sequence(written.sourceText, listOf(body), stageChecks = mapOf(0 to listOf(note(written(written)))))

        override fun visitConditional(node: Conditional): ProgramNode {
            val changed = super.visitConditional(node) as Conditional
            return if (node.relation == ConditionalRelation.FALLBACK) changed
            else changed.copy(consequent = noted(changed.consequent, node.consequent), alternate = changed.alternate?.let { noted(it, node.alternate!!) })
        }

        override fun visitRepeat(node: Repeat): ProgramNode = (super.visitRepeat(node) as Repeat).let { it.copy(body = noted(it.body, node.body)) }
        override fun visitForEach(node: ForEach): ProgramNode = (super.visitForEach(node) as ForEach).let { it.copy(body = noted(it.body, node.body)) }
        override fun visitWhileLoop(node: WhileLoop): ProgramNode = (super.visitWhileLoop(node) as WhileLoop).let {
            it.copy(condition = transform(node.condition) as Invocation, conjuncts = node.conjuncts.map { c -> transform(c) as Invocation }, body = noted(it.body, node.body)) }
    }

    private val PRINT: TingantaPada by lazy {
        ((dev.panini.vyakaranam.parser.PaniniParser().parse("एक + अम् मुद्र् + णिच् + लोट् + सिप् ।").body as Invocation).vakya as AkhyataVakya).tinganta }
}

