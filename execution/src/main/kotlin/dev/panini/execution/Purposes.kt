package dev.panini.execution

import dev.panini.core.KrtAffix
import dev.panini.core.Lakara
import dev.panini.vyakaranam.ast.*

/**
 * What an action is for (3.3.10 तुमुन्ण्वुलौ क्रियायां क्रियार्थायाम्), checked once the action is done:
 * `राशि + अम् दशन् + भिस् सम + अम् डुकृञ् + तुमुँन् राशि + अम् एक + टा वृधुँ + णिच् + लोट् + सिप्` (राशिं दशभिः समं कर्तुं राशिम् एकेन वर्धय).
 * The one who acts is the one whose purpose it is, so the purpose is said with कृ, "to make राशि equal to ten". Four kinds say what can be found
 * true or false; any other तुमुन् clause stays stated and not performed:
 * - a comparison (सम, न्यून, अधिक);
 * - a state, a word that has the gender of what it describes, after its noun: `द्वार + अम् पिहित + अम्` (द्वारं पिहितं कर्तुम्);
 * - a size: `सूची + अम् त्रि + तयप् + अम्` (सूचीं त्रितयां कर्तुम्, 5.2.42);
 * - membership, with कृ for placing, as in the Mahābhāṣya on 1.3.1 (कटे कुरु, घटे कुरु … स्थापयेति गम्यते): `सूची + ङि त्रि + शस्` (सूच्यां त्रीणि कर्तुम्).
 */
object Purposes {
    const val CODE: String = "PURPOSE_UNMET"

    private val nominative = mapOf("अम्" to "सुँ", "औट्" to "औ", "शस्" to "जस्")
    private val verbs = mapOf("अम्" to "तिप्", "औट्" to "तस्", "शस्" to "झि")
    private val parser = dev.panini.vyakaranam.parser.PaniniParser()

    fun lower(statements: List<PvmScriptStatement>): List<PvmScriptStatement> = eachSentence(statements) { sentence ->
        val ukti = sentence.ukti!!
        if ("तुमुँन्" !in sentence.text) sentence
        else Checks.transform(ukti.body).let { if (it === ukti.body) sentence else sentence.copy(ukti = ukti.copy(body = it)) }
    }

    private object Checks : ProgramNodeTransformer() {
        override fun visitInvocation(node: Invocation): ProgramNode = checked(node) ?: node
    }

    private fun Pada.accusative(): SubantaPada? = (this as? SubantaPada)?.takeIf { it.sup.text in nominative }

    private fun isQuality(pada: Pada?): Boolean = (pada?.accusative()?.pratipadika as? MulaPratipadika)?.text in setOf("सम", "न्यून", "अधिक")

    private fun checked(node: Invocation): ProgramNode? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        if (sentence.tinganta.lakara != Lakara.LOT) return null
        val at = sentence.padas.indexOfFirst { ((it as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.let { made ->
            made.krtAffix == KrtAffix.TUMUN && made.dhatu.mulaDhatu in setOf("डुकृञ्", "कृ") && made.dhatu.sanadiPratyayas.isEmpty() && made.upasargas.isEmpty() } == true }
        if (at >= 2 && !isQuality(sentence.padas[at - 1])) return found(node, sentence, at)
        if (at < 3) return null
        val purpose = sentence.padas.subList(0, at)
        val made = purpose.dropLast(1).mapNotNull { it.accusative() }.singleOrNull() ?: return null
        val test = parser.parse("एक + सुँ एक + टा सम + सुँ भू + लिङ् + ${verbs.getValue(made.sup.text)} ।").body as Invocation
        val verb = (test.vakya as AkhyataVakya).tinganta
        val said = purpose.map { pada -> if (pada === made || pada === purpose.last()) (pada as SubantaPada).let {
            val sup = nominative.getValue(it.sup.text)
            it.copy(sourceText = "${it.pratipadika.sourceText} + $sup", sup = SupPratyaya(sup, sup)).inheritLocation(it) } else pada }
        return checked(node, sentence, at, test.withPadas(said + verb, verb))
    }

    /** What the one who acts makes of a thing, or puts in it: a state, a size or a member. */
    private fun found(node: Invocation, sentence: AkhyataVakya, at: Int): ProgramNode? {
        if (at != 2) return null
        val (first, second) = sentence.padas.subList(0, 2)
        val made = second.accusative() ?: return null
        val place = (first as? SubantaPada)?.takeIf { it.sup.text == "ङि" }
        if (place != null) {
            val test = parser.parse("एक + ङि एक + सुँ भू + लिङ् + ${verbs.getValue(made.sup.text)} ।").body as Invocation
            val verb = (test.vakya as AkhyataVakya).tinganta
            return checked(node, sentence, at, test.withPadas(listOf(place, made.said(nominative.getValue(made.sup.text)), verb), verb))
        }
        val thing = first.accusative()?.takeIf { it.sup.text == made.sup.text } ?: return null
        val name = thing.said(nominative.getValue(thing.sup.text))
        if (Becoming.isSize(made)) {
            val test = parser.parse("एक + सुँ त्रि + तयप् + सुँ भू + लिङ् + तिप् ।").body as Invocation
            val verb = (test.vakya as AkhyataVakya).tinganta
            return checked(node, sentence, at, Becoming.checkedSize(test.withPadas(listOf(name, made.said(nominative.getValue(made.sup.text)), verb), verb)))
        }
        val state = (made.pratipadika as? MulaPratipadika)?.takeIf { it.vikaras.isEmpty() && Vacyalinga.contains(it.text) } ?: return null
        val means = mapOf("अम्" to "टा", "औट्" to "भ्याम्", "शस्" to "भिस्").getValue(made.sup.text)
        val test = parser.parse("एक + सुँ ${state.sourceText} + $means सम + सुँ भू + लिङ् + ${verbs.getValue(made.sup.text)} ।").body as Invocation
        val verb = (test.vakya as AkhyataVakya).tinganta
        return checked(node, sentence, at, test.withPadas(listOf(name) + test.vakya.padas.drop(1).dropLast(1) + verb, verb))
    }

    private fun SubantaPada.said(sup: String) = copy(sourceText = "${pratipadika.sourceText} + $sup", sup = SupPratyaya(sup, sup)).inheritLocation(this)

    /** The action without its purpose, and then [test], which fails with [CODE]. */
    private fun checked(node: Invocation, sentence: AkhyataVakya, at: Int, test: Invocation): ProgramNode {
        val purpose = sentence.padas.subList(0, at)
        val rest = sentence.padas.drop(at + 1)
        val check = test.copy(vakya = (test.vakya as AkhyataVakya).copy(sourceText = "${node.sourceText} प्रयोजनम्"))
        val aim = purpose.joinToString(" ") { it.sourceText }
        Prohibitions.register(check.sourceText, ExecutionDiagnostic(CODE,
            "'$aim' इति प्रयोजनं न सिद्धम्। (The action is done, and what it was for has not come about.)", offendingText = node.sourceText))
        return Sequence(node.sourceText, listOf(node.withPadas(rest, sentence.tinganta), check), listOf(SequenceConnector.VAKYANTARA.surface))
    }
}
