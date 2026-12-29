package dev.panini.execution

import dev.panini.core.Lakara
import dev.panini.execution.binding.referenceKey
import dev.panini.sankhya.PrimitiveSankhya
import dev.panini.vyakaranam.ast.*

/**
 * Coming to be what a thing was not (अभूततद्भावे), and what a whole is made of:
 *
 * - `राशि + सुँ सङ्ख्या + साति भू + लोट् + तिप्` (राशिः सङ्ख्यासात् भवतु, 5.4.52 विभाषा साति कार्त्स्न्ये): every member, or every value of a kośa, becomes
 *   a number, and राशि is what they have become. `शब्द + साति` makes them words. With कृ, `राशि + अम् सङ्ख्या + साति … कृ …`.
 * - `द्वार + अम् पिहित + च्वि डुकृञ् + उ + लोट् + सिप्` (द्वारं पिहितीकुरु, 5.4.50): sets the state, and fails if it was so already, since च्वि is said
 *   only of what was not so (Kāśikā: अभूततद्भाव इति किम्? शुक्लं करोति).
 * - `राशि + सुँ त्रि + तयप् + सुँ …` (राशिः त्रितयः, 5.2.42 संख्याया अवयवे तयप्): it has exactly three parts. Beside सूची in a declaration it is checked.
 */
object Becoming {
    const val ALREADY_SO: String = "ALREADY_SO"
    const val WHOLE_SIZE: String = "WHOLE_SIZE"
    const val WHOLE_KIND: String = "WHOLE_KIND"

    private val parser = dev.panini.vyakaranam.parser.PaniniParser()

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> = eachSentence(statements) { sentence ->
        val ukti = sentence.ukti!!
        // Quick: most sentences use none of the affixes.
        if (affixes.none { it in sentence.text }) sentence
        else Forms.transform(ukti.body).let { if (it === ukti.body) sentence else sentence.copy(ukti = ukti.copy(body = it)) }
    }

    private val affixes = listOf("साति", "च्वि", "तयप्")

    private object Forms : ProgramNodeTransformer() {
        override fun visitInvocation(node: Invocation): ProgramNode = whole(node) ?: state(node) ?: size(node) ?: node

        override fun visitWhileLoop(node: WhileLoop): ProgramNode = (super.visitWhileLoop(node) as WhileLoop).let {
            it.copy(condition = transform(node.condition) as Invocation, conjuncts = node.conjuncts.map { c -> transform(c) as Invocation }) }

        override fun visitQuotation(node: Quotation): ProgramNode = declared(node) ?: super.visitQuotation(node)
    }

    private fun parsed(text: String): Invocation = parser.parse("$text ।").body as Invocation

    private fun becomes(node: Invocation, affix: String): Triple<AvyayaTaddhitaDerivation, SubantaPada?, AkhyataVakya>? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        val avyaya = sentence.padas.filterIsInstance<AvyayaPada>().singleOrNull { (it.derivation as? AvyayaTaddhitaDerivation)?.pratyaya == affix } ?: return null
        val verb = sentence.tinganta
        val does = verb.dhatu.mulaDhatu in setOf("डुकृञ्", "कृ")
        if (verb.lakara != Lakara.LOT || verb.upasargas.isNotEmpty() || verb.dhatu.sanadiPratyayas.isNotEmpty() ||
            !does && verb.dhatu.mulaDhatu !in setOf("भू", "असँ", "अस्")) return null
        val rest = sentence.padas - avyaya - verb
        val subject = rest.singleOrNull() as? SubantaPada
        if (rest.isNotEmpty() && (subject == null || subject.sup.text !in (if (does) setOf("अम्", "शस्", "औट्") else setOf("सुँ", "जस्", "औ")))) return null
        return Triple(avyaya.derivation as AvyayaTaddhitaDerivation, subject, sentence)
    }

    private fun SubantaPada.with(sup: String) = copy(sourceText = "${pratipadika.sourceText} + $sup", sup = SupPratyaya(sup, sup)).inheritLocation(this)

    private fun phala(sup: String) = parsed("फल + $sup मुद्र् + णिच् + लोट् + सिप्").vakya.padas.first() as SubantaPada

    private fun whole(node: Invocation): ProgramNode? {
        val (kind, subject, _) = becomes(node, "साति") ?: return null
        if (kind.pratipadika !in setOf("सङ्ख्या", "शब्द")) throw PvmSemanticException(ExecutionDiagnostic(WHOLE_KIND,
            "'${kind.pratipadika}' इति साकल्येन न भवति। (With साति a value wholly becomes सङ्ख्या, numbers, or शब्द, words.)", offendingText = node.sourceText))
        val acts = (parsed("एक + सुँ शब्द + क्यङ् + लोट् + त").vakya as AkhyataVakya).tinganta.let { it.copy(dhatu = it.dhatu.copy(
            mulaDhatu = DenominativeConversion.whole(kind.pratipadika))) }
        val converted = node.withPadas(listOf((subject ?: phala("सुँ")).with("सुँ"), acts), acts)
        if (subject == null || dev.panini.execution.binding.PhalaReference.isReference(subject)) return converted
        return Sequence(node.sourceText, listOf(converted, placed(node, phala("अम्"), subject)), listOf(SequenceConnector.VAKYANTARA.surface))
    }

    private fun placed(node: Invocation, value: Pada, name: SubantaPada): Invocation {
        val places = (parsed("एक + अम् एक + ङि स्था + णिच् + लोट् + सिप्").vakya as AkhyataVakya).tinganta
        return node.withPadas(listOf(value, name.with("ङि"), places), places)
    }

    private fun state(node: Invocation): ProgramNode? {
        val (state, name, _) = becomes(node, "च्वि") ?: return null
        name ?: return null
        val number = PrimitiveSankhya.fromAnnotatedPratipadika(state.pratipadika)?.value
        val value = parsed("${state.pratipadika} + ${ending(number, "अम्", "औट्", "शस्")} मुद्र् + णिच् + लोट् + सिप्").vakya.padas.first()
        val test = parsed("न एक + सुँ ${state.pratipadika} + ${ending(number, "टा", "भ्याम्", "भिस्")} सम + सुँ भू + लिङ् + तिप्")
        val check = test.withPadas(test.vakya.padas.map { if ((it as? SupBearingPada)?.sup?.text == "सुँ" && (it as? SubantaPada)?.let { p -> (p.pratipadika as? MulaPratipadika)?.text } != "सम") name.with("सुँ") else it })
            .let { it.copy(vakya = (it.vakya as AkhyataVakya).copy(sourceText = "${node.sourceText} न")) }
        Prohibitions.register(check.sourceText, ExecutionDiagnostic(ALREADY_SO, "'${(name.pratipadika).sourceText}' इति पूर्वमेव '${state.pratipadika}' इति। " +
            "(It is so already; च्वि is said of what comes to be so, 5.4.50.)", offendingText = node.sourceText))
        return Sequence(node.sourceText, listOf(check, placed(node, value, name)), listOf(SequenceConnector.VAKYANTARA.surface))
    }

    /** The case ending that agrees with [number]: एकम्, द्वौ, त्रीन्, विंशतिम्; a word that is no number takes the singular. */
    private fun ending(number: Long?, one: String, two: String, many: String) =
        when (number) { null, 1L -> one; 2L -> two; in 3L..18L -> many; else -> one }

    /** The number `त्रि + तयप्` counts, or null. */
    private fun parts(pada: Pada): Long? {
        val stem = (pada as? SubantaPada)?.pratipadika as? MulaPratipadika
        val vikaras = stem?.vikaras ?: ((pada as? SubantaPada)?.pratipadika as? SankhyaPratipadika)?.vikaras ?: return null
        if ((vikaras.firstOrNull() as? TaddhitaVikara)?.affix != dev.panini.core.TaddhitaAffix.TAYAP) return null
        return stem?.let { PrimitiveSankhya.fromAnnotatedPratipadika(it.text)?.value } ?: ((pada as SubantaPada).pratipadika as SankhyaPratipadika).semanticValue.value
    }

    /** Whether [pada] is a number with तयप्. */
    internal fun isSize(pada: Pada): Boolean = parts(pada) != null

    /** [node] (राशिः त्रितयः भवेत्) as a test of the number of members. */
    internal fun checkedSize(node: Invocation): Invocation = size(node) as Invocation

    private fun size(node: Invocation): ProgramNode? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        val count = sentence.padas.singleOrNull { parts(it) != null } as? SubantaPada ?: return null
        val name = sentence.padas.filterIsInstance<SubantaPada>().singleOrNull { it !== count } ?: return null
        if (sentence.tinganta.dhatu.mulaDhatu !in setOf("असँ", "अस्", "भू") || count.sup.text !in setOf("सुँ", "औ", "जस्")) return null
        return sized(node, sentence, name, count)
    }

    private fun sized(node: Invocation, sentence: AkhyataVakya, name: SubantaPada, count: SubantaPada): Invocation {
        val number = parts(count)!!
        val stem = count.pratipadika.let { (it as? MulaPratipadika)?.text ?: it.sourceText.substringBefore("+").trim() }
        val compared = parsed("एक + सुँ $stem + ${ending(number, "टा", "भ्याम्", "भिस्")} सम + सुँ असँ + लट् + तिप्").vakya.padas
        val asked = AskedValue.pada(AskedValue.SIZE, name.pratipadika.referenceKey(), SupPratyaya("सुँ", "सुँ"), name.sourceText).inheritLocation(name)
        return node.withPadas(sentence.padas.flatMap { pada -> when {
            pada === name -> listOf(asked)
            pada === count -> listOf(compared[1], compared[2])
            else -> listOf(pada)
        } })
    }

    /** … इति त्रितयी सूची अस्ति: the declaration, then a check that it has so many members. */
    private fun declared(node: Quotation): ProgramNode? {
        val reporting = node.reporting as? Invocation ?: return null
        val sentence = reporting.vakya as? AkhyataVakya ?: return null
        val count = sentence.padas.singleOrNull { parts(it) != null } as? SubantaPada ?: return null
        val rest = sentence.padas - count
        val naming = rest.indexOfFirst { (it as? AvyayaPada)?.function == AvyayaFunction.NAMING }
        val name = (rest.getOrNull(naming - 1) ?: rest.firstOrNull { it is SubantaPada }) as? SubantaPada ?: return null
        val test = parsed("एक + सुँ एक + टा सम + सुँ भू + लिङ् + तिप्")
        val check = sized(test.withPadas(listOf(name, count, test.vakya.padas.last())), (test.vakya as AkhyataVakya).copy(padas = listOf(name, count, test.vakya.padas.last())), name, count)
            .let { it.copy(vakya = (it.vakya as AkhyataVakya).copy(sourceText = "${node.sourceText} ${count.sourceText}")) }
        Prohibitions.register(check.sourceText, ExecutionDiagnostic(WHOLE_SIZE, "अस्याः सूच्याः सदस्याः ${renderSankhyaResult(parts(count)!!)} न सन्ति। " +
            "(The list was declared with ${parts(count)} members, and has another number of them.)", offendingText = node.sourceText))
        return Sequence(node.sourceText, listOf(node.copy(reporting = reporting.withPadas(rest)), check), listOf(SequenceConnector.VAKYANTARA.surface))
    }
}
