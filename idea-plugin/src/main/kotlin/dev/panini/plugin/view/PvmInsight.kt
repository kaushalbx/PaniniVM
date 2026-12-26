package dev.panini.plugin.view

import com.intellij.openapi.progress.ProcessCanceledException
import dev.panini.analysis.FrameKarakaResolution
import dev.panini.analysis.karakaLabel
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.Lakara
import dev.panini.core.Linga
import dev.panini.core.PadaType
import dev.panini.core.SupAffix
import dev.panini.core.TingAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.DerivationResult
import dev.panini.derivation.SubantaDerivationRequest
import dev.panini.derivation.SubantaEngine
import dev.panini.derivation.TingantaDerivationRequest
import dev.panini.derivation.TingantaEngine
import dev.panini.execution.PvmUktiSadhaka
import dev.panini.plugin.PvmFile
import dev.panini.plugin.PvmGrammarAnalyses
import dev.panini.plugin.canonicalLocatedPadas
import dev.panini.vyakaranam.ast.Pada
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.vyakaranam.ast.ProgramDocument
import dev.panini.vyakaranam.ast.SourceLocatedNode
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.semanticKey

/** What the PaniniVM tool window shows of a program, worked out from its parsed document alone, away from the editor. */
internal object PvmInsight {
    /** The place a view is about: the sentence at the caret and the word in it. */
    class Place(val document: ProgramDocument, val sentence: String, val word: Pada?, private val offset: Int) {
        /** How many words written the same stand before this one in its sentence. */
        val sameBefore: Int = word?.let { word -> padas(document, offset).takeWhile { it !== word }.count { squeezed(it.sourceText) == squeezed(word.sourceText) } } ?: 0
    }

    /** Under a read action. */
    fun place(file: PvmFile, offset: Int): Place? {
        val document = file.canonicalDocument() ?: return null
        val span = document.itemSpans.firstOrNull { offset >= it.start && offset <= it.endExclusive } ?: return null
        val word = file.canonicalPadaAt(offset) ?: file.canonicalPadaAt((offset - 1).coerceAtLeast(0))
        return Place(document, document.sourceText.substring(span.start, span.endExclusive), word, span.start)
    }

    private fun padas(document: ProgramDocument, offset: Int): List<Pada> = document.itemSpans.indexOfFirst { offset >= it.start && offset < it.endExclusive }
        .let(document.items::getOrNull)?.canonicalLocatedPadas().orEmpty().sortedBy { (it as? SourceLocatedNode)?.sourceSpan?.start ?: 0 }

    private fun squeezed(text: String) = text.filterNot(Char::isWhitespace)

    /** One step of a derivation: the sūtra, its text, the word after it and why it applied. */
    data class Step(val sutra: String, val text: String, val form: String, val reason: String, val changesForm: Boolean)
    data class Derivation(val source: String, val surface: String, val alternatives: List<String>, val steps: List<Step>)

    fun derivation(place: Place): Derivation? {
        val word = place.word ?: return null
        val source = squeezed(word.sourceText)
        // In its sentence a word may take the gender of another, so it is derived there; a word the sentence hides is derived alone.
        val inSentence = quietly { PvmUktiSadhaka().certify(place.sentence) }.orEmpty().filter { squeezed(it.source) == source }
        val certificate = inSentence.getOrNull(place.sameBefore) ?: inSentence.firstOrNull()
            ?: quietly { PvmUktiSadhaka().certify("${word.sourceText} ।") }?.firstOrNull() ?: return null
        return Derivation(certificate.source, certificate.surface, certificate.alternatives, certificate.derivations.flatMap(::steps))
    }

    private fun steps(result: DerivationResult): List<Step> = result.applications.map {
        Step(it.sutra, sutraText(it.sutra), it.after.rawJoinedSurface, it.explanation,
            it.before.terms.map { term -> term.varnas } != it.after.terms.map { term -> term.varnas })
    }

    private fun sutraText(number: String): String = Ashtadhyayi.registry.get(number)?.text.orEmpty()

    /** One action and what takes part in it; [start] is where to go in the program. */
    data class Role(val word: String, val role: String, val evidence: List<String>, val start: Int?)
    data class Action(val verb: String, val meaning: String, val prayoga: String, val roles: List<Role>)

    fun actions(place: Place, offset: Int): List<Action> {
        val spans = place.document.itemSpans.firstOrNull { offset >= it.start && offset <= it.endExclusive } ?: return emptyList()
        return PvmGrammarAnalyses.of(place.document).flatMap { it.frames }.filter { frame ->
            (frame.relations.map { it.participant.pada } + listOfNotNull(frame.kriya?.analysis?.pada))
                .any { pada -> (pada as? SourceLocatedNode)?.sourceSpan?.let { it.start >= spans.start && it.endExclusive <= spans.endExclusive } == true }
        }.mapNotNull { frame ->
            val verb = frame.kriya?.analysis?.pada ?: return@mapNotNull null
            Action(verb.sourceText, frame.kriya?.dhatu?.let { it.arthaEnglish.ifBlank { it.artha }.substringBefore(',') }.orEmpty(), frame.prayoga.sanskritLabel(),
                frame.relations.map { relation ->
                    val evidence = relation.evidence.map { "${it.sutra} ${it.text} — ${it.reason}" }
                    // A word whose role is not settled is shown as such, with the reason, and not left out.
                    val (role, why) = when (val found = relation.resolution) {
                        is FrameKarakaResolution.Resolved -> (frame.karakaLabel(relation) ?: found.karaka.sanskritName) to evidence
                        is FrameKarakaResolution.Ambiguous -> "${found.candidates.joinToString(" / ") { it.sanskritName }}?" to evidence
                        is FrameKarakaResolution.Unassigned -> "role not settled" to evidence + found.reason
                    }
                    Role(relation.participant.pada.sourceText, role, why,
                        (relation.participant.pada as? SourceLocatedNode)?.sourceSpan?.start)
                })
        }
    }

    private fun dev.panini.core.Prayoga.sanskritLabel() = when (this) {
        dev.panini.core.Prayoga.KARTARI -> "कर्तरि"
        dev.panini.core.Prayoga.KARMANI -> "कर्मणि"
        else -> name.lowercase()
    }

    /** A table of forms; each row has its heading and one cell for each number. A form the engine does not reach is "—". */
    data class Forms(val title: String, val note: String, val rows: List<Pair<String, List<String>>>)

    val lakaras: List<Pair<String, Pair<Lakara, Boolean>>> = listOf("लट्" to (Lakara.LAT to false), "लिट्" to (Lakara.LIT to false),
        "लुट्" to (Lakara.LUT to false), "लृट्" to (Lakara.LRT to false), "लोट्" to (Lakara.LOT to false), "लङ्" to (Lakara.LANG to false),
        "विधिलिङ्" to (Lakara.LING to false), "आशीर्लिङ्" to (Lakara.LING to true), "लुङ्" to (Lakara.LUNG to false), "लृङ्" to (Lakara.LRNG to false))

    fun lakaraName(word: TingantaPada): String = lakaras.first { it.second.first == word.lakara }.first

    fun forms(word: Pada?, lakara: String?): List<Forms> = when (word) {
        is SubantaPada -> listOfNotNull(quietly { nounForms(word) })
        is TingantaPada -> quietly { verbForms(word, lakara ?: lakaraName(word)) }.orEmpty()
        else -> emptyList()
    }

    private val vacanas = listOf(Vacana.EKAVACANA, Vacana.DVIVACANA, Vacana.BAHUVACANA)
    private val cases = listOf("प्रथमा", "द्वितीया", "तृतीया", "चतुर्थी", "पञ्चमी", "षष्ठी", "सप्तमी")

    private fun nounForms(word: SubantaPada): Forms {
        val stem = word.pratipadika.semanticKey()
        val known = quietly { PaninianPratipadikaLexicon.findPratipadika(stem) }?.linga?.firstOrNull()
        val linga = known ?: Linga.PUMS
        val engine = SubantaEngine()
        val rows = Vibhakti.entries.filter { it.ordinal < cases.size }.map { vibhakti ->
            cases[vibhakti.ordinal] to vacanas.map { vacana ->
                quietly { engine.deriveAll(SubantaDerivationRequest(stem, vibhakti, vacana, linga)).map { it.final.surface }.distinct().joinToString(", ") } ?: "—"
            }
        }
        val gender = when (linga) { Linga.PUMS -> "पुंलिङ्गम्"; Linga.STRI -> "स्त्रीलिङ्गम्"; else -> "नपुंसकलिङ्गम्" }
        return Forms("$stem, $gender", if (known == null) "No source gives this word's gender, so it is shown as masculine." else "", rows)
    }

    private fun verbForms(word: TingantaPada, lakara: String): List<Forms> {
        // The root the program's own sentence is derived from: दा is डुदाञ्, not दाण्.
        val root = PvmUktiSadhaka().dhatuOf(word) ?: return emptyList()
        val (chosen, ashis) = lakaras.first { it.first == lakara }.second
        val engine = TingantaEngine()
        val padas = when (root.pada) {
            PadaType.PARASMAIPADA -> listOf(PadaType.PARASMAIPADA)
            PadaType.ATMANEPADA -> listOf(PadaType.ATMANEPADA)
            else -> listOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA)
        }
        val persons = listOf("प्रथमः", "मध्यमः", "उत्तमः")
        return padas.map { pada ->
            val cells = TingAffix.entries.filter { it.pada == pada }.associate { affix ->
                (affix.purusha.name to affix.vacana) to (quietly { engine.deriveAll(TingantaDerivationRequest(root.upadesha, affix.vacana, affix.purusha, chosen,
                    pada = pada, gana = root.gana, ashis = ashis,
                    sanadiPratyayas = word.dhatu.sanadiPratyayas)).map { it.final.surface }.distinct().joinToString(", ") }?.ifEmpty { null } ?: "—")
            }
            Forms("${(listOf(root.upadesha) + word.dhatu.sanadiPratyayas).joinToString(" + ")} (${root.arthaEnglish.ifBlank { root.artha }}), $lakara, ${if (pada == PadaType.PARASMAIPADA) "परस्मैपदम्" else "आत्मनेपदम्"}",
                if (word.upasargas.isNotEmpty()) "The table is without the prefixes." else "",
                listOf("PRATHAMA", "MADHYAMA", "UTTAMA").mapIndexed { index, person -> persons[index] to vacanas.map { cells[person to it] ?: "—" } })
        }
    }

    /** The whole program as it is spoken. */
    fun reading(source: String): String = PvmUktiSadhaka().sadhayaScript(source).trim()

    /** Sūtras whose number starts with [query], or whose text or explanation holds it. */
    fun sutras(query: String, limit: Int = 200): List<List<String>> {
        val asked = query.trim()
        if (asked.isEmpty()) return emptyList()
        val byNumber = asked.first().let { it in '0'..'9' }
        return Ashtadhyayi.registry.sutras.asSequence().filter { sutra ->
            if (byNumber) sutra.number == asked || sutra.number.startsWith(if (asked.count { it == '.' } == 2) asked else asked.trimEnd('.') + ".")
            else asked in sutra.text || sutra.englishExplanation?.contains(asked, ignoreCase = true) == true || asked in sutra.hindiExplanation
        }.take(limit).map { listOf(it.number, it.text, it.englishExplanation ?: it.hindiExplanation) }.toList()
    }

    private fun <T> quietly(block: () -> T): T? = try { block() } catch (cancelled: ProcessCanceledException) { throw cancelled }
        catch (_: RuntimeException) { null }
}
