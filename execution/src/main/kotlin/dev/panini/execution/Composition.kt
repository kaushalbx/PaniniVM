package dev.panini.execution

import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.SamasaPratipadika
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.SequenceConnector
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.parser.PaniniParser

/**
 * Compounds of procedure names, read as the grammar reads compounds:
 *
 * - A ṣaṣṭhī-tatpuruṣa in the singular instrumental is one procedure after the other (2.2.8 षष्ठी; the head, the last
 *   member, is principal): `वृद्धि-द्विगुण + टा डुकृञ् + उ + लोट् + सिप्` runs वृद्धि on the inputs, then द्विगुण on its
 *   result. Any number of members chain the same way.
 * - An itaretara-dvandva (2.2.29 चार्थे द्वन्द्वः) takes the number of its members, so it stands in the dual or plural
 *   instrumental: `वृद्धि-द्विगुण + भ्याम् डुकृञ् + उ + लोट् + सिप्` runs each member on the same inputs, and the result is
 *   the list of their results, in written order. Each member's result is also kept as `{member}-फल`.
 * - A bahuvrīhi (2.2.24 अनेकमन्यपदार्थे) qualifies another word: `उन्नति + सुँ वृद्धि-द्विगुण + सुँ प्रक्रिया + सुँ असँ + लट् +
 *   तिप्` (उन्नतिः वृद्धिद्विगुणा प्रक्रिया अस्ति) names the procedure whose steps are वृद्धि then द्विगुण; a call to
 *   उन्नति is the tatpuruṣa call.
 *
 * Every member must name a procedure of the file or, through [known], of the project; a compound that is itself a
 * procedure's name keeps that meaning. Anything else is left as written.
 */
object Composition {
    private val parser = PaniniParser()
    private val kr = setOf("डुकृञ्", "कृ", "कृञ्")

    /** `उन्नति + सुँ वृद्धि-द्विगुण + सुँ प्रक्रिया + सुँ असँ + लट् + तिप्`: the name and its steps. */
    private fun alias(statement: PvmScriptStatement, names: Set<String>): Pair<String, List<String>>? {
        val sentence = statement as? PvmScriptStatement.Sentence ?: return null
        val words = sentence.text.trim().removeSuffix("।").trim().replace(Regex("\\s*\\+\\s*"), "+").split(Regex("\\s+"))
        if (words.size != 4 || words[2] != "प्रक्रिया+सुँ" || words[3] != "असँ+लट्+तिप्") return null
        if (!words[0].endsWith("+सुँ") || !words[1].endsWith("+सुँ") || "-" !in words[1]) return null
        val steps = words[1].removeSuffix("+सुँ").split("-")
        if (!names.containsAll(steps)) return null
        return words[0].removeSuffix("+सुँ") to steps
    }

    fun lower(statements: List<PvmScriptStatement>, known: Set<String> = emptySet()): List<PvmScriptStatement> {
        val names = statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>()
            .mapTo(mutableSetOf()) { it.prakriya.nameIdentity.substringBefore("+").trim() } + known
        if (names.isEmpty()) return statements
        val aliases = statements.mapNotNull { alias(it, names) }.toMap().filterKeys { it !in names }
        return statements.filter { alias(it, names) == null }.map { statement ->
            val sentence = statement as? PvmScriptStatement.Sentence ?: return@map statement
            val ukti = sentence.ukti ?: return@map statement
            reciprocal(sentence, names)?.let { return@map it }
            val composed = composed(ukti.body as? Invocation ?: return@map statement, names, aliases) ?: return@map statement
            sentence.copy(ukti = ukti.copy(body = composed))
        }
    }

    /**
     * Action on each other (1.3.14 कर्तरि कर्मव्यतिहारे, the ātmanepada of वि + अति): `राशि + अम् अन्तर + टा वि + अति + डुकृञ् +
     * लोट् + थास्` (राशिम् अन्तरेण व्यतिकुरुष्व) runs the two-parameter procedure अन्तर on every pair of members, each
     * with every later one. The result is the list of their results, in order, kept as `युग्म-फल`; its members are of
     * the kind of the list's own.
     */
    private fun reciprocal(sentence: PvmScriptStatement.Sentence, names: Set<String>): PvmScriptStatement.Sentence? {
        val (words, tail) = headAndTail(sentence.text)
        if (words.size != 3 || words[2].removePrefix("वि+अति+").substringBefore("+") !in kr || !words[2].startsWith("वि+अति+") ||
            !words[2].endsWith("+लोट्+थास्")) return null
        val list = words[0].takeIf { it.endsWith("+अम्") }?.removeSuffix("+अम्") ?: return null
        val procedure = words[1].takeIf { it.endsWith("+टा") }?.removeSuffix("+टा")?.takeIf { it in names } ?: return null
        // A part after ततः takes the list of results: it runs after the loop, on युग्म-फल.
        val after = tail?.takeIf { it.isNotEmpty() }?.let { listOf("युग्म-फल + अम् युग्म-फल + ङि स्था + णिच् + लोट् + सिप् ततः ${spoken(it)}") }.orEmpty()
        return rewritten(sentence, listOf(
            "$list + ङि यद् + जस् $list + ङि न असँ + लट् + झि तद् + शस् युग्म-फल + ङि स्था + णिच् + लोट् + सिप्",
            "$list + ङस् प्रत्येक + अम् युग्मक + अम् तद् + ङस् उत्तर + शस् च ग्रह् + क्त्वा उत्तर + ङस् प्रतियुग्मक + अम् प्रति " +
                "युग्मक + अम् प्रतियुग्मक + अम् च $procedure + टा डुकृञ् + उ + लोट् + सिप् ततः फल + अम् युग्म-फल + ङि नि + क्षिप् + " +
                "क्त्वा युग्म-फल + ङि स्था + णिच् + लोट् + सिप्") + after)
    }

    private fun composed(call: Invocation, names: Set<String>, aliases: Map<String, List<String>>): Sequence? {
        val vakya = call.vakya as? AkhyataVakya ?: return null
        if (vakya.tinganta.dhatu.mulaDhatu !in kr) return null
        val instrumental = setOf("टा", "भ्याम्", "भिस्")
        val procedure = vakya.padas.firstOrNull { pada ->
            pada is SubantaPada && pada.sup.affixCandidates.any { it.upadesha in instrumental } && when (val stem = pada.pratipadika) {
                is SamasaPratipadika -> true
                is MulaPratipadika -> stem.text in aliases
                else -> false
            }
        } as? SubantaPada ?: return null
        val members = when (val stem = procedure.pratipadika) {
            is SamasaPratipadika -> stem.angas.map { (it.pratipadika as? MulaPratipadika)?.text ?: return null }
            else -> aliases.getValue((stem as MulaPratipadika).text)
        }
        if (members.size < 2 || !names.containsAll(members) || members.joinToString("-") in names) return null
        val affix = procedure.sourceText.substringAfterLast("+").trim()
        val dvandva = affix != "टा"
        if (dvandva && procedure.pratipadika !is SamasaPratipadika) return null
        // A dvandva takes the number of its members: two in the dual, more in the plural.
        if (dvandva && affix != (if (members.size == 2) "भ्याम्" else "भिस्")) return null
        val verb = vakya.tinganta.sourceText
        val sentences = if (dvandva) {
            members.flatMap { member ->
                listOf(vakya.padas.joinToString(" ") { if (it === procedure) "$member + टा" else it.sourceText },
                    "फल + अम् $member-फल + ङि स्था + णिच् + लोट् + सिप्")
            } + (members.joinToString(" ") { "$it-फल + अम्" } + " च सम् + ग्रहँ + श्ना + लोट् + सिप्")
        } else {
            listOf(vakya.padas.joinToString(" ") { if (it === procedure) "${members[0]} + टा" else it.sourceText }) +
                members.drop(1).map { "फल + अम् $it + टा $verb" }
        }
        val statements = sentences.map { parser.parse("$it ।").body }
        return Sequence(call.sourceText, statements, List(statements.size - 1) { SequenceConnector.VAKYANTARA.surface })
    }
}
