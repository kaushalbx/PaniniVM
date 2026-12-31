package dev.panini.execution

import dev.panini.execution.binding.referenceKey
import dev.panini.core.Linga
import dev.panini.core.Lakara
import dev.panini.core.DhatuGana
import dev.panini.core.SamasaType
import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.core.Vacana
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationEngine
import dev.panini.derivation.KrdantaEngine
import dev.panini.derivation.KrdantaSourceStem
import dev.panini.derivation.NominalStemFormation
import dev.panini.derivation.SamasaEngine
import dev.panini.derivation.SandhiEngine
import dev.panini.derivation.SubantaDerivationRequest
import dev.panini.derivation.SubantaEngine
import dev.panini.derivation.StriPratyayaEngine
import dev.panini.derivation.StriPratyayaRequest
import dev.panini.derivation.TingantaDerivationRequest
import dev.panini.derivation.TingantaEngine
import dev.panini.derivation.TaddhitaEngine
import dev.panini.dhatupatha.Dhatu
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.ganapatha.KandvadiRoots
import dev.panini.analysis.SamasaPada
import dev.panini.execution.binding.NumeralAstNormalizer
import dev.panini.execution.binding.toSamasaPada
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.sankhya.SankhyaAbhyasaRenderer
import dev.panini.shiksha.toVarnas
import dev.panini.sankhya.SankhyaEvaluator
import dev.panini.sankhya.SankhyaGenerator
import dev.panini.sankhya.SankhyaVacana
import dev.panini.sankhya.PrimitiveSankhya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.lexicalGanaConstraint
import dev.panini.vyakaranam.ast.hasContradictorySanadiVikarana
import dev.panini.vyakaranam.ast.AvyayaKridantaDerivation
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.AryabhatiyaPada
import dev.panini.vyakaranam.ast.BhutasamkhyaPada
import dev.panini.vyakaranam.ast.KatapayadiPada
import dev.panini.vyakaranam.ast.SamasaAnga
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadikaIdentity
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.ParyantaRangePada
import dev.panini.vyakaranam.ast.Pratipadika
import dev.panini.vyakaranam.ast.SamasaPratipadika
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SankhyaAbhyasaPada
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SankhyaPratipadika
import dev.panini.vyakaranam.ast.SankhyaPuranaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.StriVikara
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.TaddhitaPratyayaClass
import dev.panini.vyakaranam.ast.TaddhitaVikara
import dev.panini.vyakaranam.ast.UnadyantaPratipadika
import dev.panini.vyakaranam.ast.Conditional
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Pipeline
import dev.panini.vyakaranam.ast.ProgramNode
import dev.panini.vyakaranam.ast.ProgramNodeVisitor
import dev.panini.vyakaranam.ast.Prakriya
import dev.panini.vyakaranam.ast.Quotation
import dev.panini.vyakaranam.ast.Repeat
import dev.panini.vyakaranam.ast.Scope
import dev.panini.vyakaranam.ast.accept
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.SequenceConnector
import dev.panini.vyakaranam.ast.WhileLoop
import dev.panini.vyakaranam.ast.ForEach
import dev.panini.vyakaranam.lexicon.PratipadikaLexicon
import dev.panini.derivation.lexicon.PaninianPratipadikaLexicon
import dev.panini.linganushasanam.LinganushasanamEngine
import dev.panini.linganushasanam.LingaRuleContext
import dev.panini.core.LingaSemanticClass
import dev.panini.vyakaranam.parser.PaniniParser

/**
 * Pāninian grammatical sādhaka (उक्तिसाधक) using SubantaEngine, TingantaEngine,
 * and DerivationEngine to perform rupa-siddhi (रूपसिद्धि) on segmented PVM ASTs.
 */
class PvmUktiSadhaka(
    private val derivationEngine: DerivationEngine = DerivationEngine(dev.panini.ashtadhyayi.Ashtadhyayi.executableSutras),
    private val subantaEngine: SubantaEngine = SubantaEngine(derivationEngine),
    private val tingantaEngine: TingantaEngine = TingantaEngine(derivationEngine),
    private val krdantaEngine: KrdantaEngine = KrdantaEngine(),
    private val samasaEngine: SamasaEngine = SamasaEngine(derivationEngine),
    private val sandhiEngine: SandhiEngine = SandhiEngine(derivationEngine),
    private val striPratyayaEngine: StriPratyayaEngine = StriPratyayaEngine(),
    private val pratipadikaLexicon: PratipadikaLexicon = PaninianPratipadikaLexicon,
    private val lingaEngine: LinganushasanamEngine = LinganushasanamEngine(),
    private val parser: PaniniParser = PaniniParser(),
) {

    /**
     * A stem's lexical entry. A name written unsegmented (वामसङ्ख्या) that ends in a declared stem after a
     * vowel-final first member, where no sandhi can have altered the seam, is a tatpuruṣa of that final member:
     * 2.4.26 परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः gives it the final member's gender, and it keeps that member's
     * stem formation (सङ्ख्या, टाबन्ता), so it declines and agrees as the final member does.
     */
    private fun lexicalEntry(stem: String): dev.panini.vyakaranam.lexicon.PratipadikaEntry? {
        val known = pratipadikaLexicon.findPratipadika(stem)
        settledGender[stem]?.let { return (known ?: dev.panini.vyakaranam.lexicon.PratipadikaEntry(stem, setOf(it))).copy(linga = setOf(it),
            stemFormation = if (it == Linga.STRI && stem.endsWith("ा")) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED) }
        // राशिः त्रितयः, भक्तः भजते: a word in तयप् (5.2.42) and a वाच्यलिङ्ग word have no gender of their own, whatever noun the list knows beside them.
        val listedGender = dev.panini.derivation.ShabdaPratipadikas.find(stem).takeUnless { stem.endsWith("तय") || stem in setOf("द्वय", "त्रय", "उभय") || Vacyalinga.contains(stem) }
        if (known != null && known.linga.isNotEmpty()) {
            // The rules that read only a stem's last sounds (141 लोपधः, 86 योपधः) have more exceptions than they name: तण्डुलः, कालः. The noun
            // list speaks of the word itself, and it narrows a gender that is left open (तृणम्, भूतम्).
            val byShape = known.lingaRuleIds.any { it in shapeRules }
            if (listedGender != null && listedGender.linga != known.linga && (byShape && known.linga.none { it in listedGender.linga } || known.linga.containsAll(listedGender.linga))) return known.copy(linga = listedGender.linga)
            if (byShape && listedGender == null) (compoundGender(stem) ?: joinedGender(stem))?.let { return known.copy(linga = it.linga, lingaRuleIds = it.lingaRuleIds + "2.4.26") }
            return known
        }
        // A word without a gender there may be in the noun list the sandhi lexicon uses: सभा, सेना (feminine, with टाप्).
        listedGender?.let { listed -> return known?.copy(linga = listed.linga, stemFormation = listed.stemFormation) ?: listed }
        known?.let { return it }
        fun isConsonant(c: Char) = c in 'क'..'ह' || c in 'क़'..'य़'
        for (seam in 1 until stem.length - 1) {
            if (!isConsonant(stem[seam]) || stem[seam - 1] == '्') continue
            val finalMember = stem.substring(seam)
            settledGender[finalMember]?.let { return dev.panini.vyakaranam.lexicon.PratipadikaEntry(stem, setOf(it),
                stemFormation = if (it == Linga.STRI && stem.endsWith("ा")) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED) }
            // The member must be a declared stem; its gender may come from the Liṅgānuśāsana (ज्या by rule 11).
            if (dev.panini.vyakaranam.lexicon.StandardPratipadikaLexicon.findPratipadika(finalMember) == null) continue
            val entry = pratipadikaLexicon.findPratipadika(finalMember)
                ?.takeIf { it.linga.isNotEmpty() } ?: continue
            return entry.copy(text = stem, upadesha = stem, lingaRuleIds = entry.lingaRuleIds + "2.4.26")
        }
        return joinedGender(stem)
    }

    /** अल्पाक्षर, हिमालय: a quality or a noun in अ or आ before a listed noun that begins with one of them (6.1.101), with the gender of that noun (2.4.26). */
    private fun joinedGender(stem: String): dev.panini.vyakaranam.lexicon.PratipadikaEntry? = (2..stem.length - 3).firstNotNullOfOrNull { seam ->
        val first = stem.substring(0, seam)
        if (stem[seam] != 'ा' || first.last() !in 'क'..'ह' || listOf(first, first + "ा").none { Vacyalinga.contains(it) || dev.panini.derivation.ShabdaPratipadikas.find(it) != null }) null
        else listOf("अ", "आ").firstNotNullOfOrNull { vowel -> dev.panini.derivation.ShabdaPratipadikas.find(vowel + stem.substring(seam + 1))?.takeIf { it.linga.size == 1 && it.text.length > 3 } }
            ?.let { it.copy(text = stem, upadesha = stem, lingaRuleIds = it.lingaRuleIds + "2.4.26") }
    }

    /** Words whose ordinary gender no list here gives: नलः the king, वरः a boon (Amarakośa 3.3.173), नाटकम्, वनिका a grove. */
    private val settledGender = mapOf("नल" to Linga.PUMS, "वर" to Linga.PUMS, "नाटक" to Linga.NAPUMSAKA, "वनिका" to Linga.STRI)

    /** The rules of the Liṅgānuśāsana that go by the sound before the final अ. */
    private val shapeRules = setOf("61", "67", "70", "74", "77", "80", "83", "86", "89", "96", "141", "149", "152", "154")

    /** राजपुत्र, written as one stem: both members are words of the noun list, and the last gives the gender (2.4.26). */
    private fun compoundGender(stem: String): dev.panini.vyakaranam.lexicon.PratipadikaEntry? {
        fun word(text: String) = dev.panini.derivation.ShabdaPratipadikas.find(text) != null
        return (2..stem.length - 2).firstNotNullOfOrNull { seam ->
            val last = stem.substring(seam)
            val first = stem.substring(0, seam)
            if (last.first() !in 'क'..'ह' || last.count { it in 'क'..'ह' } < 2 || stem[seam - 1] == '्' || !(word(first) || word(first + "न्"))) null
            else dev.panini.derivation.ShabdaPratipadikas.find(last)?.takeIf { it.linga.size == 1 }
        }
    }

    /** Gender of the antecedent of the sentence being rendered, for its top-level तद्. */
    private var anaphorLinga: Linga? = null

    fun sadhayaScript(scriptContent: String): String {
        val renderedLines = mutableListOf<String>()
        val pendingCode = mutableListOf<String>()
        val pendingComments = mutableListOf<String>()
        val blockComments = linkedMapOf<Int, MutableList<String>>()
        fun note(comment: String) {
            val source = pendingCode.joinToString(" ")
            if (BlockLayout.depth(source) > 0) blockComments.getOrPut(BlockLayout.lines(source), ::mutableListOf) += comment
            else pendingComments += comment
        }

        // Top-level तद् agrees in gender with its antecedent in an earlier top-level sentence
        // (TopLevelAnaphora); a procedure body is its own scope, so it neither supplies nor takes one.
        val earlier = mutableListOf<dev.panini.vyakaranam.ast.Ukti>()
        var insideProcedure = false

        fun renderPending() {
            if (pendingCode.isEmpty()) return
            val source = pendingCode.joinToString(" ")
            val opensProcedure = !insideProcedure && PrakriyaDefinitionMarkerParser.hasExplicitMarker(source)
            if (opensProcedure) insideProcedure = true
            val current = if (insideProcedure) null else runCatching { parser.parse(source) }.getOrNull()
            anaphorLinga = current?.let { TopLevelAnaphora.antecedentLingas(it, earlier).singleOrNull() }
            val surface = try {
                sadhayaLine(source)
            } catch (_: Throwable) {
                source
            } finally {
                anaphorLinga = null
            }
            if (insideProcedure && source.trimEnd().endsWith("॥")) {
                insideProcedure = false
                earlier.clear()
            } else if (!insideProcedure) {
                if (current != null) earlier += current else earlier.clear()
            }
            if (BlockLayout.OPENS in surface) {
                renderedLines += pendingComments
                renderedLines += BlockLayout.layOut(surface, blockComments)
            } else renderedLines += if (pendingComments.isEmpty()) {
                surface
            } else {
                "$surface ${pendingComments.joinToString(" ")}"
            }
            pendingCode.clear()
            pendingComments.clear()
            blockComments.clear()
        }

        scriptContent.lines().forEach { line ->
            val trimmed = line.trim()
            when {
                trimmed.isEmpty() && pendingCode.isEmpty() -> renderedLines += ""
                trimmed.startsWith("#") || trimmed.startsWith("//") -> {
                    if (pendingCode.isEmpty()) renderedLines += line else note(trimmed)
                }
                else -> {
                    val commentIdx = when {
                        trimmed.contains("#") && trimmed.contains("//") -> minOf(trimmed.indexOf('#'), trimmed.indexOf("//"))
                        trimmed.contains("#") -> trimmed.indexOf('#')
                        trimmed.contains("//") -> trimmed.indexOf("//")
                        else -> -1
                    }
                    val codePart = if (commentIdx != -1) trimmed.substring(0, commentIdx).trim() else trimmed
                    val commentPart = if (commentIdx != -1) line.substring(line.indexOf(if (trimmed.contains('#')) '#' else '/')) else ""

                    if (codePart.isEmpty()) {
                        if (pendingCode.isEmpty()) renderedLines += line else if (commentPart.isNotEmpty()) note(commentPart)
                    } else {
                        pendingCode += codePart
                        if (commentPart.isNotEmpty()) note(commentPart)
                        if ((codePart.contains('।') || codePart.contains('॥')) && BlockLayout.depth(pendingCode.joinToString(" ")) <= 0) renderPending()
                    }
                }
            }
        }
        renderPending()
        return renderedLines.joinToString("\n")
    }

    fun sadhayaLine(lineText: String): String {
        val ukti = parser.parse(lineText)
        val parts = mutableListOf<String>()

        val dandaDelimiter = when {
            lineText.trim().endsWith("॥") -> "॥"
            else -> "।"
        }

        ukti.sambodhana?.let { sambodhana ->
            val header = sambodhana.suchaka?.let { "$it " } ?: ""
            // हे and the one addressed are words of the sentence too.
            sambodhana.suchaka?.let { certificates?.add(WordCertificate(it, it, emptyList())) }
            val derivedSub = if (certificates == null) addressed { sadhayaSubanta(sambodhana.subanta) } else {
                val (surface, derivations) = dev.panini.derivation.DerivationRecorder.recording { addressed { sadhayaSubanta(sambodhana.subanta) } }
                surface.also { certificates?.add(WordCertificate(sambodhana.subanta.sourceText, it, derivations, pada = sambodhana.subanta, addressed = true)) }
            }
            parts += "$header$derivedSub,"
        }

        parts += "${applyExternalSandhi(sadhayaProgramNode(ukti.body))} $dandaDelimiter"

        return parts.joinToString(" ")
    }

    private fun sadhayaProgramNode(node: ProgramNode): String = node.accept(programRenderer)

    /** Applies rule-driven external sandhi after every pada has been derived. */
    private fun applyExternalSandhi(text: String): String {
        val words = text.split(' ').filter { it.isNotBlank() }
        if (words.size < 2) return text
        val rendered = mutableListOf(words.first())
        words.drop(1).forEach { right ->
            val left = rendered.removeLast()
            // The readable renderer retains segmented PVM notation when a
            // pada has not been derived. Source operators and punctuation
            // are syntax boundaries, not phonological padas.
            val hasSourceSyntax = listOf(left, right).any { word ->
                word.any { it in "+।॥,():={}[]" || it == BlockLayout.OPENS }
            }
            rendered += (if (hasSourceSyntax) "$left $right" else sandhiEngine.joinPadas(left, right))
                .split(' ')
                .filter { it.isNotBlank() }
        }
        return rendered.joinToString(" ")
    }

    private val programRenderer = object : ProgramNodeVisitor<String> {
        private fun render(node: ProgramNode): String = node.accept(this)
        override fun visitInvocation(node: Invocation): String = when {
            NaturalScriptStop.matches(node) && node is Invocation && !(node.vakya.padas.single() as TingantaPada).isBhaveImperative() -> "विरम"
            node.implicitValuePada != null -> sadhayaPada(requireNotNull(node.implicitValuePada)) +
                node.vakya.padas.filterIsInstance<dev.panini.vyakaranam.ast.TingantaPada>().joinToString("") { " " + sadhayaPada(it) }
            node.implicitValue != null -> requireNotNull(node.implicitValue)
            else -> sadhayaPadas(node.vakya.padas)
        }
        override fun visitSequence(node: Sequence): String = if (node.isBlock) "अथ${BlockLayout.OPENS} ${node.statements.joinToString(" । ") { render(it) }} । इति" else buildString {
            node.statements.forEachIndexed { index, statement ->
                if (index > 0) {
                    val connector = node.connectors.getOrNull(index - 1) ?: "।"
                    // यः … सः: the pronouns join the two clauses and no word stands between them.
                    // मयूराः च नृत्यन्ति: the clause itself has the च that joins it, after its first words.
                    if (node.connectorKinds.getOrNull(index - 1) == SequenceConnector.YATTAD || node.connectorKinds.getOrNull(index - 1) == SequenceConnector.SAMUCCAYA &&
                        (statement as? Invocation)?.vakya?.padas.orEmpty().any { particleOf(it) == SequenceConnector.SAMUCCAYA.surface }) append(" ")
                    else if (node.connectorKinds.getOrNull(index - 1) == SequenceConnector.TADANIM) {
                        append(" । ${SequenceConnector.TADANIM.surface} ")
                    } else {
                        // तथा + अपि is two nipātas; spoken, the sandhi engine joins them.
                        append(" ${connector.split("+").map(String::trim).reduce { a, b -> sandhiEngine.render(sandhiEngine.join(a, b)) }.let { if (it == SequenceConnector.VIRODHA.surface || it == SequenceConnector.HETU.surface) connective(it) else it }} ")
                    }
                }
                append(render(statement))
            }
        }
        override fun visitConditional(node: Conditional): String = renderConditional(node, includePipelineTarget = true)

        /** यदि, तर्हि: words of the sentence too, though nothing derives them. */
        private fun connective(word: String): String = word.also { certificates?.add(WordCertificate(it, it, emptyList())) }

        private fun renderConditional(node: Conditional, includePipelineTarget: Boolean): String = if (node.relation ==
            dev.panini.vyakaranam.ast.ConditionalRelation.FALLBACK) {
            // गृहाण, अन्यथा शून्यं मुद्रय: the action, and after अन्यथा what to do if it fails.
            // Keep the written marker: inside a यदि branch only न चेत् is unambiguous.
            val between = node.sourceText.removePrefix(node.consequent.sourceText).substringBefore(requireNotNull(node.alternate).sourceText)
            val marker = if ("चेत्" in between) "न चेत्" else "अन्यथा"
            // The cause the alternate is limited to (2.3.25): अन्यथा ऊनत्वात् …
            val cause = node.cause?.let { subantaEngine.derive(SubantaDerivationRequest(it, Vibhakti.PANCHAMI, Vacana.EKAVACANA, Linga.NAPUMSAKA)).final.surface + " " }.orEmpty()
            "${render(node.consequent)} $marker $cause${render(requireNotNull(node.alternate))}"
        } else buildString {
            val hasSharedTarget = includePipelineTarget && node.surfacePipelineTarget != null
            val stripLoweredTargets = hasSharedTarget || !includePipelineTarget
            append(when (node.relation) {
                dev.panini.vyakaranam.ast.ConditionalRelation.TEMPORAL -> connective("यदा") + " "
                dev.panini.vyakaranam.ast.ConditionalRelation.WHENEVER -> connective("यदा") + " " + connective("यदा") + " "
                else -> connective("यदि") + " "
            })
            append(render(node.condition))
            node.conjuncts.forEach { append(if (node.disjunctive) " वा " else " च "); append(render(it)) }
            append(when (node.relation) {
                dev.panini.vyakaranam.ast.ConditionalRelation.TEMPORAL -> " " + connective("तदा") + " "
                dev.panini.vyakaranam.ast.ConditionalRelation.WHENEVER -> " " + connective("तदा") + " " + connective("तदा") + " "
                // यदि … तदा says the same as यदि … तर्हि.
                else -> " " + connective(if (node.sourceText.substringBefore(node.consequent.sourceText).endsWith("तदा")) "तदा" else "तर्हि") + " "
            })
            append(renderBranch(node.consequent, stripPipelineTarget = stripLoweredTargets))
            node.alternate?.let {
                append(" अन्यथा ")
                append(renderBranch(it, stripPipelineTarget = stripLoweredTargets))
            }
            if (hasSharedTarget) {
                append(" ततः ")
                append(render(requireNotNull(node.surfacePipelineTarget)))
            }
        }

        private fun renderBranch(node: ProgramNode, stripPipelineTarget: Boolean): String = when {
            !stripPipelineTarget -> render(node)
            node is Conditional -> renderConditional(node, includePipelineTarget = false)
            node is Sequence && node.connectorKinds.lastOrNull() == SequenceConnector.ANANTARYA ->
                render(node.statements.first())
            else -> render(node)
        }
        override fun visitQuotation(node: Quotation): String =
            "${sadhayaPadas(node.quoted.vakya.padas)} ${connective("इति")} ${node.reporting.accept(this)}"
        override fun visitRepeat(node: Repeat): String = render(node.body)
        override fun visitRecurrence(node: dev.panini.vyakaranam.ast.Recurrence): String =
            "पुनः ${render(node.body)}"
        override fun visitForEach(node: ForEach): String {
            if (node.companions.isNotEmpty()) {
                val lists = listOf(node.collection) + node.companions.map { it.collection }
                val members = listOf(node.member) + node.companions.map { it.member }
                return "${lists.joinToString(" ") { sadhayaSubanta(it) }} च ${members.joinToString(" ") { sadhayaSubanta(it) }} च यथासङ्ख्यं प्रति ${render(node.body)}"
            }
            node.reduction?.let { reduction ->
                return "${sadhayaSubanta(node.collection)} ${sadhayaSubanta(reduction.initial)} आरभ्य " +
                    "${sadhayaSubanta(reduction.accumulator)} ${sadhayaSubanta(node.member)} प्रति ${render(node.body)}"
            }
            val selections = listOfNotNull(
                node.index?.let { node.indexRelation to it },
            ) + node.relativeSelections.map { it.relation to it.binding }
            if (selections.isEmpty()) {
                return "${sadhayaSubanta(node.collection)} ${sadhayaSubanta(node.member)} प्रति ${render(node.body)}"
            }
            val related = selections.joinToString(" ") { (relation, selection) ->
                "${relation?.let(::sadhayaSubanta) ?: "तस्य"} ${sadhayaSubanta(selection)}"
            }
            val quantifier = node.quantifier?.let(::sadhayaSubanta) ?: "एकैकम्"
            val sequential = if (node.sequential) " क्रमशः" else ""
            return "${sadhayaSubanta(node.collection)} $quantifier ${sadhayaSubanta(node.member)} " +
                "$related च गृहीत्वा$sequential ${render(node.body)}"
        }
        override fun visitCollectionRelativeAction(node: dev.panini.vyakaranam.ast.CollectionRelativeAction): String =
            buildString {
                append(sadhayaSubanta(node.collection)); append(' ')
                append(sadhayaSubanta(node.quantifier)); append(' ')
                append(sadhayaSubanta(node.member)); append(' ')
                append(sadhayaSubanta(node.operand.relative))
                if (node.operand.memberTypeWritten) {
                    append(' '); append(sadhayaSubanta(node.operand.memberType))
                }
                append(' '); append(sadhayaTinganta(node.action))
                node.continuation?.let { append(" ततः "); append(render(it)) }
            }
        override fun visitQuantifiedCollectionPredicate(
            node: dev.panini.vyakaranam.ast.QuantifiedCollectionPredicate,
        ): String {
            val quantifier = when (node.quantifier) {
                dev.panini.vyakaranam.ast.CollectionQuantifier.ANY -> "कश्चित्"
                dev.panini.vyakaranam.ast.CollectionQuantifier.ALL -> "एकैकः"
            }
            return "${sadhayaSubanta(node.collection)} $quantifier ${sadhayaSubanta(node.member)} " +
                sadhayaPadas(node.predicate.vakya.padas.drop(1))
        }
        override fun visitRelativeSelection(node: dev.panini.vyakaranam.ast.RelativeSelection): String =
            node.tests.mapIndexed { index, test -> sadhayaPadas(if (index == 0) List<Pada>(if (node.distributive) 2 else 1) { node.relative } + test else test) }
                .joinToString(if (node.disjunctive) " वा " else " च ", prefix = "${sadhayaSubanta(node.collection)} ", postfix = " ${render(node.writtenMain())}")
        override fun visitWhileLoop(node: WhileLoop): String = buildString {
            if (node.maximumIterationStems.isNotEmpty() && node.maximumBoundaryPadas.isEmpty()) {
                val count = sankhyaEvaluator.evaluateStems(node.maximumIterationStems).value
                append(sankhyaAbhyasaRenderer.render("कृत्वसुच्", count))
                append(' ')
            }
            append(connective("यावत्") + " ")
            append(sadhayaPadas(node.condition.vakya.padas))
            node.conjuncts.forEach { append(if (node.disjunctive) " वा " else " च "); append(sadhayaPadas(it.vakya.padas)) }
            append(" " + connective("तावत्") + " ")
            if (node.maximumBoundaryPadas.isNotEmpty()) {
                append(sadhayaPadas(node.maximumBoundaryPadas))
                append(' ')
            }
            append(render(node.body))
            node.exhausted?.let {
                append(" अन्यथा ")
                append(render(it))
            }
            node.resultTarget?.let {
                append(" ततः ")
                append(render(it))
            }
        }
        override fun visitPipeline(node: Pipeline): String =
            sadhayaPadas(node.renderPadas)
        override fun visitPrakriya(node: Prakriya): String = node.sourceText
        override fun visitScope(node: Scope): String = node.sourceText
    }

    private val sankhyaEvaluator = SankhyaEvaluator()
    private val sankhyaGenerator = SankhyaGenerator()
    private val sankhyaAbhyasaRenderer = SankhyaAbhyasaRenderer()
    private val taddhitaEngine = TaddhitaEngine()

    /** One written word, the surface form derived for it and every derivation behind that form, in order. */
    /** [alternatives]: the other forms grammar allows for the same word (6.4.62 कारिष्यते beside करिष्यते). */
    data class WordCertificate(val source: String, val surface: String,
        val derivations: List<dev.panini.derivation.DerivationResult>, val alternatives: List<String> = emptyList(),
        /** The word as parsed, and whether it is the one addressed; a joining word (यदि, च) has none. */
        val pada: Pada? = null, val addressed: Boolean = false)

    private var lastAlternatives: List<String> = emptyList()

    private var certificates: MutableList<WordCertificate>? = null

    /**
     * A derivation certificate for [scriptContent]: each word as written, its derived form and the sūtras that
     * produced it. The forms are exactly those [sadhayaScript] renders.
     */
    fun certify(scriptContent: String): List<WordCertificate> {
        val collected = mutableListOf<WordCertificate>()
        certificates = collected
        try { sadhayaScript(scriptContent) } finally { certificates = null }
        return collected
    }

    private fun sadhayaPadas(padas: List<Pada>): String =
        padas.mapIndexed { index, pada ->
            saidWithMang = padas.any { it is AvyayaPada && it.form == "मा" }
            val linga = numeralAgreementLinga(padas, index) ?: predicateAgreementLinga(padas, index)
                ?: anaphorLinga.takeIf { pada is SubantaPada && AnaphoricOperandProjection.agreement(pada) != null }
            relativePosition = saysAQuarter(padas, index)
            val particle = particleOf(pada)
            val sink = certificates ?: return@mapIndexed sadhayaPada(pada, linga) + particle?.let { " $it" }.orEmpty()
            lastAlternatives = emptyList()
            val (surface, derivations) = dev.panini.derivation.DerivationRecorder.recording { sadhayaPada(pada, linga) }
            sink += WordCertificate(pada.sourceText, surface, derivations, lastAlternatives, pada)
            if (particle == null) surface else { sink += WordCertificate(particle, particle, emptyList()); "$surface $particle" }
        }.foldIndexed("") { index, text, word -> when {
            index == 0 -> word
            // A च्वि word is a गति (1.4.61) and is written with its verb: पिहितीकुरु.
            ((padas[index - 1] as? AvyayaPada)?.derivation as? dev.panini.vyakaranam.ast.AvyayaTaddhitaDerivation)?.pratyaya == "च्वि" -> text + word
            else -> "$text $word"
        } }

    /** Uṇādi 2.84 वर्तमाने पृषद्बृहन्महज्जगच्छतृवच्च: these are treated as if they ended in शतृ, so they are उगित् (4.1.6): महती, बृहती. */
    private val likeShatr = setOf("पृषत्", "बृहत्", "महत्", "जगत्")

    /** 6.4.74 न माङ्योगे: whether the verb being derived is said with मा. */
    private var saidWithMang = false

    private fun particleOf(pada: Pada): String? = (pada as? SubantaPada)?.particle ?: (pada as? AvyayaPada)?.particle

    /** 1.1.34 व्यवस्थायाम्: whether the word being declined is said of a relative position, which पूर्व beside a word for a quarter always is. */
    private var relativePosition = false

    private val quarters = setOf("दिश्", "दिशा", "आशा", "काष्ठा", "ककुभ्", "हरित्")

    /** पूर्वस्यां दिशि: one of the seven of 1.1.34 with a word for a quarter in its own case. */
    private fun saysAQuarter(padas: List<Pada>, index: Int): Boolean {
        fun word(at: Int) = (padas.getOrNull(at) as? SubantaPada)?.let { pada -> (pada.pratipadika as? MulaPratipadika)?.let { it.text to pada.sup.text } }
        val (stem, sup) = word(index) ?: return false
        return dev.panini.ashtadhyayi.adhyaya1.pada1.SarvanamaSutra.isListedStem(stem) && listOf(index - 1, index + 1).any { at -> word(at)?.let { it.first in quarters && it.second == sup } == true }
    }

    /** A predicative adjective agrees with the nominative subject of the copular clause. */
    private fun predicateAgreementLinga(padas: List<Pada>, index: Int): Linga? {
        val predicate = padas.getOrNull(index) as? SubantaPada ?: return null
        // तव नाम किम्: in a sentence without a verb the question word takes the gender of the one noun it asks about.
        val asks = predicate.pratipadika.let { it is MulaPratipadika && it.text == "किम्" && it.vikaras.isEmpty() } && index > 0 && padas.none { it is TingantaPada }
        // पूर्वस्याम् दिशि: a word for a relative position goes with the quarter beside it.
        if (saysAQuarter(padas, index)) return Linga.STRI
        // सर्वे मनुष्याः, इदम् गृहम्: a pronoun written before its noun describes it and has no gender of its own.
        if (!isAgreeingPredicate(predicate) && isPronoun(predicate)) padas.getOrNull(index + 1)?.let { next ->
            if (next is SubantaPada && !isPronoun(next) && !isAgreeingPredicate(next) && numeralValue(next) == null && next.sup.text == predicate.sup.text)
                subjectLinga(next, padas)?.let { return it }
        }
        // सरांसि सर्वाणि अशुष्यन्: all of them, said right after the noun.
        if (saysAll(predicate)) padas.getOrNull(index - 1)?.let { noun ->
            if (noun is SubantaPada && !isPronoun(noun) && !isAgreeingPredicate(noun) && numeralValue(noun) == null && noun.sup.text == predicate.sup.text)
                subjectLinga(noun, padas)?.let { return it }
        }
        // वासांसि विहाय अपराणि गृह्णाति: other, or another, of what has been named in the same case and is not said again.
        if (isOther(predicate)) (index - 1 downTo 0).firstOrNull { at -> (padas[at] as? SubantaPada)?.let { it.sup.text == predicate.sup.text && !isPronoun(it) && !isAgreeingPredicate(it) && numeralValue(it) == null } == true }
            ?.let { at -> subjectLinga(padas[at], padas) }?.let { return it }
        if (!isAgreeingPredicate(predicate) && !asks) return null
        val predicateSup = SupAffix.fromUpadesha(predicate.sup.text) ?: return null
        // शुष्काणि पत्राणि पश्य: a word that only describes agrees in every case; the predicates only as such.
        val describes = isVacyalinga(predicate)
        if (predicateSup.vibhakti != Vibhakti.PRATHAMA && !describes) return null
        // प्रथमा सङ्ख्या समा: the subject is a nominative agreeing with the predicate in number; word order does not choose it.
        val subjects = padas.filter { candidate -> candidate !== predicate && !isAgreeingPredicate(candidate) && supAffixOf(candidate)?.let {
            it.vibhakti == predicateSup.vibhakti && it.vacana == predicateSup.vacana } == true }
            // Nor is अन्य a noun for another word to agree with, where there is one: शरीराणि विहाय जीर्णानि अन्यानि संयाति.
            .let { found -> found.filterNot(::isOther).ifEmpty { found } }
        // त्वया सत्यम् वक्तव्यम्: with no noun beside it सत्य is itself the noun, the truth, and is neuter.
        fun isTruth(pada: Pada) = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.lexicalIdentity in setOf(MulaPratipadikaIdentity.SATYA, MulaPratipadikaIdentity.ASATYA)
        if (subjects.isEmpty() && padas.size > 1 && (isTruth(predicate) || padas.any { it !== predicate && isTruth(it) && (it as SubantaPada).sup.text == predicate.sup.text }) &&
            padas.any(::isAgreeingParticiple)) return Linga.NAPUMSAKA
        val lingas = subjects.mapNotNull { subjectLinga(it, padas) }.toSet()
        // Of two nouns that differ in gender, the one written next is the one described: रक्तः अश्वः वनम् गच्छति.
        if (lingas.size > 1 && describes) return subjects.minByOrNull { val at = padas.indexOf(it) - index; if (at > 0) at else padas.size - at }?.let { subjectLinga(it, padas) }
        if (lingas.size > 1 && !isAgreeingParticiple(predicate) && !asks) ambiguousAgreement(predicate, subjects)
        return lingas.singleOrNull()
    }

    private val agreeingPredicates = setOf(
                MulaPratipadikaIdentity.SAMA,
                MulaPratipadikaIdentity.NYUNA,
                MulaPratipadikaIdentity.ADHIKA,
                MulaPratipadikaIdentity.SAMAPTA,
                MulaPratipadikaIdentity.GUPTA,
                // फलम् असत्यम्: a truth predicate qualifies its subject and takes its gender.
                MulaPratipadikaIdentity.SATYA,
                MulaPratipadikaIdentity.ASATYA,
    )

    // सम, गुप्त, सत्य …: adjectives whose gender comes from their subject, so they are never the noun a word agrees with.
    private fun isAgreeingPredicate(pada: Pada): Boolean =
        ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.lexicalIdentity in agreeingPredicates || isAgreeingParticiple(pada) || isVacyalinga(pada)

    private val pronouns = setOf("सर्व", "विश्व", "अन्य", "इतर", "पर", "अपर", "तद्", "एतद्", "इदम्", "अदस्", "यद्", "किम्", "स्व")

    private fun isPronoun(pada: Pada): Boolean = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.let { it.vikaras.isEmpty() && it.text in pronouns } == true

    /** अन्य, इतर and अपर are said of a thing of the same kind as one already named. */
    private fun isOther(pada: Pada): Boolean = isPronoun(pada) && ((pada as SubantaPada).pratipadika as MulaPratipadika).text in setOf("अन्य", "इतर", "अपर")

    private fun saysAll(pada: Pada): Boolean = isPronoun(pada) && ((pada as SubantaPada).pratipadika as MulaPratipadika).text in setOf("सर्व", "विश्व")

    private fun isVacyalinga(pada: Pada): Boolean = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.let { word ->
        // शीघ्रतरम्: what is compared (5.3.55, 5.3.57) is a quality, whatever the word.
        word.vikaras.isEmpty() && Vacyalinga.contains(word.text) || word.vikaras.singleOrNull().let { it is TaddhitaVikara && it.pratyaya in setOf("तरप्", "तमप्") } } == true

    /** फलम् खादितम्: a participle whose gender is not stated takes that of its noun, unless it is itself a noun with a gender of its own (गणितम्). */
    private fun isAgreeingParticiple(pada: Pada): Boolean {
        val stem = (pada as? SubantaPada)?.pratipadika as? KridantaPratipadika ?: return false
        if (stem.krtAffix !in participleAffixes || stem.vikaras.any { it is StriVikara }) return false
        // वक्तव्यम्: the rule on nouns in -य (Liṅgānuśāsana 86) does not speak of a कृत्य, which goes with its noun.
        if (stem.krtAffix == dev.panini.core.KrtAffix.TAVYAT || stem.krtAffix == dev.panini.core.KrtAffix.ANIYAR) return true
        val made = runCatching { krdantaEngine.deriveSourceStem(stem.dhatu.mulaDhatu, stem.krtPratyaya, stem.dhatu.sanadiPratyayas, stem.upasargas, future = stem.future).surface }.getOrNull()
        return made != null && pratipadikaLexicon.findPratipadika(made)?.linga.isNullOrEmpty()
    }

    private val participleAffixes = setOf(dev.panini.core.KrtAffix.KTA, dev.panini.core.KrtAffix.KTAVATU, dev.panini.core.KrtAffix.SHATR, dev.panini.core.KrtAffix.SHANAC,
        dev.panini.core.KrtAffix.TAVYAT, dev.panini.core.KrtAffix.ANIYAR)

    private fun subjectLinga(subject: Pada, padas: List<Pada>): Linga? {
        if (numeralValue(subject) != null) {
            return numeralIntrinsicLinga(subject)
                ?: numeralAgreementLinga(padas, padas.indexOf(subject)) ?: Linga.NAPUMSAKA
        }
        if (subject !is SubantaPada) return null
        // 2.4.26 परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः: a compound subject has its final member's gender.
        (subject.pratipadika as? SamasaPratipadika)?.let { samasa ->
            if (samasa.vikaras.any { it is StriVikara }) return Linga.STRI
            val last = samasa.angas.lastOrNull()?.pratipadika ?: return null
            if ((last as? MulaPratipadika)?.vikaras.orEmpty().any { it is StriVikara }) return Linga.STRI
            return lexicalEntry(last.baseText())?.let(::agreementLinga)
        }
        val mula = subject.pratipadika as? MulaPratipadika
        if (mula?.vikaras.orEmpty().any { it is dev.panini.vyakaranam.ast.StriVikara }) return Linga.STRI
        // A bhāva ल्युट् noun is neuter by Liṅgānuśāsana 119 (भावे ल्युडन्तः).
        if ((subject.pratipadika as? KridantaPratipadika)?.krtPratyaya == "ल्युट्") {
            return lingaEngine.resolveOrNull(LingaRuleContext(subject.pratipadika.baseText(), pratyaya = "ल्युट्",
                semanticClasses = setOf(LingaSemanticClass.BHAVA), applicableSutraNumbers = setOf("119")))?.lingas?.singleOrNull()
        }
        // The lexicon resolves gender through the Liṅgānuśāsana (गणना: टाप्, sūtra 11 ऊङाबन्तश्च).
        return lexicalEntry(subject.pratipadika.baseText())?.let(::agreementLinga)
            ?: Linga.NAPUMSAKA.takeIf { mula?.lexicalIdentity == MulaPratipadikaIdentity.PHALA }
    }

    private fun numeralAgreementLinga(padas: List<Pada>, index: Int): Linga? {
        val numeral = padas.getOrNull(index) ?: return null
        val numeralSup = supAffixOf(numeral) ?: return null
        // प्रथमानि फलानि: an ordinal (पूरण) is an adjective too and takes the gender of the noun it agrees with.
        if (numeralValue(numeral) == null && !isOrdinal(numeral)) return null
        // प्रथमा: an explicit strī affix already fixes the gender; nothing is inferred.
        if (numeral is SankhyaPuranaPada && numeral.striAffix != null) return null
        if (((numeral as? SubantaPada)?.pratipadika as? MulaPratipadika)?.vikaras.orEmpty().any { it is StriVikara }) return null
        // प्रथमः नाम: a word marked by नाम is a name, not a modifier of some noun.
        if ((padas.getOrNull(index + 1) as? AvyayaPada)?.sourceText?.trim() == "नाम") return null
        numeralIntrinsicLinga(numeral)?.let { return it }

        // पञ्च फलानि: the counted noun is a non-numeral noun agreeing with the numeral in case and number, wherever it stands.
        // Within a च list a numeral and a noun may be one conjunct (द्वौ अश्वौ च) or two (सङ्ख्याम् एकं च); the script
        // convention is that a numeral counts only the noun written directly after it there.
        fun coordinated(other: Pada): Boolean {
            val ca = padas.drop(maxOf(index, padas.indexOf(other)) + 1).takeWhile { it !is TingantaPada }
            return ca.any { it is AvyayaPada && it.sourceText.trim() == "च" }
        }
        // The counted noun lies in the numeral's own clause: a finite verb or an absolutive (विनिमाय) closes it.
        fun verbal(pada: Pada) = pada is TingantaPada ||
            (pada is AvyayaPada && pada.derivation is dev.panini.vyakaranam.ast.AvyayaKridantaDerivation)
        val clauseStart = (index - 1 downTo 0).firstOrNull { verbal(padas[it]) }?.plus(1) ?: 0
        val clauseEnd = (index + 1 until padas.size).firstOrNull { verbal(padas[it]) } ?: padas.size
        val clause = padas.subList(clauseStart, clauseEnd)
        fun agrees(candidate: SubantaPada) = SupAffix.fromUpadesha(candidate.sup.text)
            ?.let { it.vibhakti == numeralSup.vibhakti && it.vacana == numeralSup.vacana } == true
        fun isNoun(candidate: SubantaPada) = (NumeralAstNormalizer.resolve(candidate.pratipadika) == null || ValuePhrases.fractionDenominator(candidate) != null) &&
            !isOrdinal(candidate) && !isAgreeingPredicate(candidate)
        fun gender(noun: SubantaPada): Linga? =
            if ((noun.pratipadika as? MulaPratipadika)?.vikaras?.any { it is StriVikara } == true) Linga.STRI
            // 2.4.26 परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः: a hyphen-joined compound (चतुर्-भाग) has its last member's gender.
            else (lexicalEntry(noun.pratipadika.baseText()) ?: lexicalEntry(noun.pratipadika.sourceText.trim().substringAfterLast("-")))?.let(::agreementLinga)
                // A fraction word without a sourced gender agrees as it is itself declined.
                ?: noun.takeIf { ValuePhrases.fractionDenominator(it) != null }?.pratipadika?.sourceText?.trim()?.substringAfterLast("-")
                    ?.let { stem -> lexicalEntry(stem)?.let(::agreementLinga) ?: lingaEngine.resolveOrNull(LingaRuleContext(stem))?.linga ?: defaultLinga(stem) }
        // प्रथमः शब्दः: the numeral heads a phrase of agreeing words that ends in its noun, as genitive phrases do.
        for (next in padas.drop(index + 1)) {
            if (next !is SubantaPada || !agrees(next)) break
            if (isNoun(next)) return gender(next)
        }
        // Postposed (फलानि त्रीणि): any agreeing noun of the clause outside a च list; differing genders are ambiguous.
        val counted = clause.filterIsInstance<SubantaPada>().filter { candidate ->
            !coordinated(candidate) && isNoun(candidate) && agrees(candidate)
        }
        val lingas = counted.mapNotNull(::gender).toSet()
        if (lingas.size > 1) ambiguousAgreement(numeral, counted)
        return lingas.singleOrNull()
    }

    private fun ambiguousAgreement(modifier: Pada, heads: List<Pada>): Nothing {
        val spans = (heads + modifier).mapNotNull { (it as? dev.panini.vyakaranam.ast.SourceLocatedNode)?.sourceSpan }
        throw PvmSemanticException(ExecutionDiagnostic(
            code = dev.panini.execution.binding.CaseFormConstruction.AMBIGUOUS_ATTACHMENT,
            message = "विशेष्यं न निश्चितम्। (Ambiguous agreement: ${modifier.sourceText} agrees in case and number with nouns of different " +
                "gender (${heads.joinToString { it.sourceText }}))",
            span = spans.takeIf { it.isNotEmpty() }?.let { dev.panini.vyakaranam.ast.DocumentSourceSpan(it.minOf { s -> s.start }, it.maxOf { s -> s.endExclusive }) },
            offendingText = modifier.sourceText,
        ))
    }

    private fun numeralIntrinsicLinga(pada: Pada): Linga? = when (pada) {
        is SankhyaPada -> runCatching {
            sankhyaGenerator.intrinsicLinga(sankhyaEvaluator.evaluateStems(pada.stems))
        }.getOrNull()
        else -> numeralValue(pada)?.let { sankhyaGenerator.intrinsicLinga(it) }
    }

    private fun numeralValue(pada: Pada): Long? = when (pada) {
        is SankhyaPada -> pada.value ?: runCatching {
            sankhyaEvaluator.evaluateStems(pada.stems).value
        }.getOrNull()
        is SubantaPada -> NumeralAstNormalizer.resolve(pada.pratipadika)?.semanticValue?.value
        else -> null
    }

    private fun isOrdinal(pada: Pada): Boolean = pada is SankhyaPuranaPada ||
        runCatching { PuranaPratyayaResolver.semanticValue(pada) != null }.getOrDefault(false)

    private fun supAffixOf(pada: Pada): SupAffix? = when (pada) {
        is SankhyaPuranaPada -> SupAffix.fromUpadesha(pada.sup.text)
        is SankhyaPada -> SupAffix.fromUpadesha(pada.sup.text)
        is SubantaPada -> SupAffix.fromUpadesha(pada.sup.text)
        else -> null
    }

    fun sadhayaPada(pada: Pada, linga: Linga? = null): String = when (pada) {
        is ParyantaRangePada -> sadhayaParyantaRange(pada)
        is SubantaPada -> sadhayaSubanta(pada, linga)
        is SamuccitaSubanta -> pada.conjuncts().joinToString(" ") { group ->
            group.joinToString(" ") { sadhayaPada(it, linga) } + " च"
        }
        is TingantaPada -> sadhayaTinganta(pada)
        is AvyayaPada -> sadhayaAvyaya(pada)
        is SankhyaPada -> sadhayaSankhya(pada, linga)
        is SankhyaPuranaPada -> sadhayaSankhyaPurana(pada, linga)
        is SankhyaAbhyasaPada -> sadhayaSankhyaAbhyasa(pada)
        is KatapayadiPada -> sadhayaEncodedNumeral(pada.word, pada.sup)
        is AryabhatiyaPada -> sadhayaEncodedNumeral(pada.word, pada.sup)
        is BhutasamkhyaPada -> sadhayaEncodedNumeral(pada.terms.joinToString(""), pada.sup)
    }

    /** The numeral notation selects a value; its written code-word still bears the parsed sup. */
    private fun sadhayaEncodedNumeral(stem: String, sup: dev.panini.vyakaranam.ast.SupPratyaya): String {
        val affix = SupAffix.fromUpadesha(sup.text) ?: return stem
        return runCatching {
            subantaEngine.derive(SubantaDerivationRequest(stem, affix.vibhakti, affix.vacana)).final.surface
        }.getOrDefault(stem)
    }

    /** An indeclinable ends its pada, so its last स् or र् is a visarga (8.2.66, 8.3.15): श्वः, उच्चैः, पुनः. */
    private fun sadhayaAvyaya(pada: AvyayaPada): String = avyayaForm(pada).let { if (it.endsWith("स्") || it.endsWith("र्")) it.dropLast(2) + "ः" else it }

    private fun avyayaForm(pada: AvyayaPada): String {
        (pada.derivation as? dev.panini.vyakaranam.ast.NipataSamuccayaDerivation)?.let { return it.members.reduce { a, b -> sandhiEngine.render(sandhiEngine.join(a, b)) } }
        (pada.derivation as? dev.panini.vyakaranam.ast.AvyayaTaddhitaDerivation)?.let { taddhita ->
            val samjna = when (taddhita.pratyaya) { "साति" -> dev.panini.shiksha.Samjna.SATI; "च्वि" -> dev.panini.shiksha.Samjna.CVI; else -> null }
            if (samjna != null) return runCatching { taddhitaEngine.derive(taddhita.pratipadika, samjna).final.surface }.getOrDefault(pada.form)
            // 5.3.7 with 7.2.104 कु तिहोः.
            if (taddhita.pratipadika == "किम्" && taddhita.pratyaya == "तसिल्") return "कुतः"
        }
        val derivation = pada.derivation as? AvyayaKridantaDerivation ?: return pada.form
        return runCatching {
            when (val stem = krdantaEngine.deriveSourceStem(
                derivation.dhatu.mulaDhatu,
                derivation.pratyaya,
                derivation.dhatu.sanadiPratyayas,
                derivation.upasargas,
            )) {
                is KrdantaSourceStem.Productive -> stem.surface
                is KrdantaSourceStem.Unresolved -> pada.form
            }
        }.getOrDefault(pada.form)
    }

    /** A range bound that names a computed value (मध्य), not a numeral: its stem, when it is one. */
    private fun namedBoundaryStem(boundary: dev.panini.vyakaranam.ast.SankhyaBoundaryPada): String? {
        val sankhya = boundary as? SankhyaPada ?: return null
        if (sankhya.value != null) return null
        val stem = sankhya.stems.singleOrNull() ?: return null
        return stem.takeIf { runCatching { sankhyaEvaluator.evaluateStems(sankhya.stems) }.isFailure }
    }

    private fun sadhayaParyantaRange(range: ParyantaRangePada): String {
        val namedLower = namedBoundaryStem(range.lowerLimit)
        val namedUpper = namedBoundaryStem(range.upperLimit)
        if (namedLower != null || namedUpper != null) return sadhayaNamedRange(range, namedLower, namedUpper)
        val lower = when (val boundary = range.lowerLimit) {
            is SankhyaPada -> sadhayaSankhya(boundary)
            is SankhyaPuranaPada -> sadhayaSankhyaPurana(boundary)
        }
        val upperValue = range.upperLimit.value ?: when (val boundary = range.upperLimit) {
            is SankhyaPada -> sankhyaEvaluator.evaluateStems(boundary.stems).value
            is SankhyaPuranaPada -> requireNotNull(PuranaPratyayaResolver.ordinalValue(boundary))
        }
        val upper = when (range.upperLimit) {
            is SankhyaPada -> sankhyaGenerator.cardinal(upperValue).final.surface.let { if (it == "षष्") "षट्" else it }
            is SankhyaPuranaPada -> sankhyaGenerator.ordinal(upperValue).final.surface
        }
        // 8.2.39: षष् ends a word as षट्, also before the second member of a compound.
        val boundary = range.marker.pratipadika.baseText()
        val upperBoundary = samasaEngine.derive(
            padas = listOf(
                SamasaPada(upper, Vibhakti.PRATHAMA, samjnas = setOf(dev.panini.shiksha.Samjna.SANKHYA)),
                SamasaPada(boundary, Vibhakti.PRATHAMA, linga = Linga.NAPUMSAKA),
            ),
            type = SamasaType.KARMADHARAYA,
            outputLinga = Linga.NAPUMSAKA,
        ).final.surface
        return "$lower $upperBoundary"
    }

    /**
     * A range whose bounds include a named value: a named lower bound declines in the ablative like any
     * noun (उत्तरारम्भात्), and a named upper bound forms the पर्यन्त compound with its stem (मध्यपर्यन्तम्).
     */
    private val unsourced = linkedSetOf<String>()

    /**
     * Stems rendered with the engine's masculine default because neither the lexicon nor any Liṅgānuśāsana sūtra
     * gives their gender. The rendering may be wrong for them; each is a missing lexicon entry.
     */
    val unsourcedGenders: Set<String> get() = unsourced

    /**
     * One gender from a sourced set (कोश पुंनपुंसक): any member is correct, so masculine, then neuter. A feminine is
     * chosen only when it is the sole gender, since it needs its स्त्री affix (टाप्, ङीप्) declared.
     */
    private fun sourcedLinga(lingas: Set<Linga>): Linga? = lingas.singleOrNull()
        ?: listOf(Linga.PUMS, Linga.NAPUMSAKA).firstOrNull { it in lingas }

    /**
     * The neuters of the Liṅgānuśāsana that are "masculine too" (पुंसि च: 139 वक्त्र, नेत्र; 145 शत; 148 सहस्र; 150 ब्रह्मन्; 157 पत्र, पात्र, सूत्र;
     * 159 पद्म, कमल; 167 दैव): neuter is their own gender and the masculine the addition, so पत्राणि.
     */
    private val neuterFirst = setOf("139", "145", "148", "150", "157", "159", "167")

    private fun ownNeuter(entry: dev.panini.vyakaranam.lexicon.PratipadikaEntry): Linga? =
        Linga.NAPUMSAKA.takeIf { it in entry.linga && (entry.text in neuterWords || entry.lingaRuleIds.any { rule -> rule in neuterFirst }) }

    /** Words the Liṅgānuśāsana allows in both genders whose neuter is the ordinary word: मधु is honey, and as a masculine the spring (56); पुस्तकम् (177); गृहम् (182); सुवर्णम् is gold, and as a masculine a weight of it; सर्वम्, everything, where no noun stands beside it. पर्णम् is a leaf, and as a masculine the tree of that name. */
    private val neuterWords = setOf("मधु", "पुस्तक", "गृह", "पर्ण", "सर्व", "सुवर्ण", "स्वर्ण", "भद्र", "कल्याण")

    private fun entryLinga(entry: dev.panini.vyakaranam.lexicon.PratipadikaEntry): Linga? = ownNeuter(entry) ?: sourcedLinga(entry.linga)

    /** The gender a word agreeing with this noun takes, where the noun settles one. */
    private fun agreementLinga(entry: dev.panini.vyakaranam.lexicon.PratipadikaEntry): Linga? = entry.linga.singleOrNull() ?: ownNeuter(entry)

    private fun defaultLinga(stem: String): Linga = lingaEngine.resolve(
        // Liṅgānuśāsana 121 त्वष्यञौ तद्धितौ: ऊनत्वम्, written as one stem.
        LingaRuleContext(stem, pratyaya = "त्व".takeIf { stem.endsWith("त्व") }))
        // त्यदादि pronouns take the gender of what they refer to, so they lack no lexicon entry.
        .also { if (it.ruleId == "LINGA_DEFAULT" && stem !in setOf("त्यद्", "तद्", "तत्", "यद्", "एतद्", "किम्", "इदम्")) unsourced += stem }.linga

    /** An ā-final stem with no lexical gender (gaṇa membership alone gives none): its आप् formation is unknown. */
    private fun undeclaredAaStem(stem: String): Boolean =
        stem.endsWith("ा") && lexicalEntry(stem)?.linga.isNullOrEmpty()

    private fun sadhayaNamedRange(range: ParyantaRangePada, namedLower: String?, namedUpper: String?): String {
        fun lingaOf(stem: String): Linga = lexicalEntry(stem)?.let(::entryLinga)
            ?: defaultLinga(stem)
        val lower = namedLower?.let { stem ->
            val affix = SupAffix.fromUpadesha(range.lowerLimit.sup.text) ?: return range.sourceText
            val members = stem.split('-')
            // A compound name (उत्तर-आरम्भ) declines as its tatpuruṣa, gender from the final member (2.4.26).
            if (members.size > 1) sadhayaSubanta(SubantaPada(stem, SamasaPratipadika(stem,
                members.map { SamasaAnga(it, MulaPratipadika(it, it)) }), range.lowerLimit.sup))
            else subantaEngine.derive(SubantaDerivationRequest(stem, affix.vibhakti, affix.vacana, lingaOf(stem))).final.surface
        } ?: when (val boundary = range.lowerLimit) {
            is SankhyaPada -> sadhayaSankhya(boundary)
            is SankhyaPuranaPada -> sadhayaSankhyaPurana(boundary)
        }
        val upperStem = namedUpper ?: run {
            val value = range.upperLimit.value ?: when (val boundary = range.upperLimit) {
                is SankhyaPada -> sankhyaEvaluator.evaluateStems(boundary.stems).value
                is SankhyaPuranaPada -> requireNotNull(PuranaPratyayaResolver.ordinalValue(boundary))
            }
            when (range.upperLimit) {
                is SankhyaPada -> sankhyaGenerator.cardinal(value).final.surface.let { if (it == "षष्") "षट्" else it }
                is SankhyaPuranaPada -> sankhyaGenerator.ordinal(value).final.surface
            }
        }
        val upperBoundary = samasaEngine.derive(
            // A compound name contributes each of its members to the पर्यन्त compound (उत्तरारम्भपर्यन्तम्).
            padas = upperStem.split('-').map { member ->
                SamasaPada(member, Vibhakti.PRATHAMA, linga = namedUpper?.let { lingaOf(member) },
                    samjnas = if (namedUpper == null) setOf(dev.panini.shiksha.Samjna.SANKHYA) else emptySet())
            } + listOf(
                SamasaPada(range.marker.pratipadika.baseText(), Vibhakti.PRATHAMA, linga = Linga.NAPUMSAKA),
            ),
            type = SamasaType.KARMADHARAYA,
            outputLinga = Linga.NAPUMSAKA,
        ).final.surface
        return "$lower $upperBoundary"
    }

    fun sadhayaSankhya(pada: SankhyaPada, linga: Linga? = null): String {
        // किम् + डति (5.2.41) is a ṣaṭ by 1.1.25 डति च: जस् and शस् drop by 7.1.22 षड्भ्यो लुक्, and आम् takes नुट् by 7.1.55.
        if (pada.stems.map(String::trim) == listOf("किम्", "डति")) mapOf("जस्" to "कति", "शस्" to "कति", "भिस्" to "कतिभिः",
            "भ्यस्" to "कतिभ्यः", "आम्" to "कतीनाम्", "सुप्" to "कतिषु")[pada.sup.text]?.let { return it }
        return try {
            val expr = sankhyaEvaluator.evaluateStems(pada.stems)
            val baseText = sankhyaGenerator.cardinal(expr.value).final.surface
            val supAffix = SupAffix.fromUpadesha(pada.sup.text) ?: return baseText
            if (linga == null) {
                sankhyaGenerator.decline(expr, supAffix.vibhakti, supAffix.vacana)
            } else {
                sankhyaGenerator.decline(expr, supAffix.vibhakti, supAffix.vacana, linga)
            }
        } catch (_: Throwable) {
            pada.sourceText
        }
    }

    fun sadhayaSankhyaPurana(pada: SankhyaPuranaPada, linga: Linga? = null): String {
        return try {
            if (pada.striAffix != null || linga == Linga.STRI) {
                val (striAffix, base) = OrdinalFeminineDerivation.agreeing(pada)
                val ending = SupAffix.fromUpadesha(pada.sup.text) ?: return pada.sourceText
                return subantaEngine.derive(SubantaDerivationRequest(base, ending.vibhakti, ending.vacana,
                    Linga.STRI, if (striAffix == dev.panini.core.StriAffix.TAP) NominalStemFormation.AP
                    else NominalStemFormation.UNSPECIFIED,
                    sourceSuffixUpadeshas = setOf(striAffix.upadesha))).final.surface
            }
            val baseText = requireNotNull(PuranaPratyayaResolver.semanticValue(pada)).word
            val supAffix = SupAffix.fromUpadesha(pada.sup.text) ?: return baseText
            val req = SubantaDerivationRequest(baseText, supAffix.vibhakti, supAffix.vacana, linga ?: Linga.PUMS)
            subantaEngine.derive(req).final.surface
        } catch (_: Throwable) {
            // चतुर् + थ is PVM shorthand for 5.2.48 डट् with 5.2.51 थुक्; the generator derives the ordinal from its number instead.
            runCatching {
                // Only there: any other affix the derivation cannot read stays as written.
                require(pada.stems.map(String::trim).let { it.size == 2 && it[1] == "थ" && it[0] in setOf("चतुर्", "षष्") })
                val stem = sankhyaGenerator.ordinal(requireNotNull(PuranaPratyayaResolver.ordinalValue(pada))).final.surface
                val supAffix = requireNotNull(SupAffix.fromUpadesha(pada.sup.text))
                subantaEngine.derive(SubantaDerivationRequest(stem, supAffix.vibhakti, supAffix.vacana, linga ?: Linga.PUMS)).final.surface
            }.getOrDefault(pada.sourceText)
        }
    }

    fun sadhayaSankhyaAbhyasa(pada: SankhyaAbhyasaPada): String {
        return try {
            val lastStem = pada.stems.lastOrNull() ?: return pada.sourceText
            val numStems = sankhyaAbhyasaRenderer.numericStems(pada.stems)
            val count = if (numStems.isNotEmpty()) {
                sankhyaEvaluator.evaluateStems(numStems).value
            } else {
                sankhyaEvaluator.evaluateStems(pada.stems).value
            }
            sankhyaAbhyasaRenderer.render(lastStem, count)
        } catch (_: Throwable) {
            pada.sourceText
        }
    }

    /** 2.3.47 सम्बोधने च: whether the word being declined is said to someone, as भगवन् is. */
    private var isAddressed = false
    private fun addressed(word: () -> String): String { isAddressed = true; return try { word() } finally { isAddressed = false } }

    fun sadhayaSubanta(subanta: SubantaPada, lingaOverride: Linga? = null): String {
        // An ordinal adjective has numeric reference, but is not a cardinal
        // stem: preserving its nominal morphology is essential for rendering.
        // अर्धम्, पादः, त्रिभागः: a fraction word is a noun (भिन्न), declined as written, not a cardinal.
        val normalized = if (PuranaPratyayaResolver.ordinalValue(subanta) != null || ValuePhrases.fractionDenominator(subanta) != null) subanta
            else NumeralAstNormalizer.normalize(subanta)
        // ऋण-त्रि + जस्: the compound ऋण + the declined magnitude, joined as compound members are (ऋणत्रीणि, ऋणैकम्).
        (normalized.pratipadika as? SankhyaPratipadika)?.semanticValue?.value?.takeIf { it < 0L && it != Long.MIN_VALUE }?.let { negative ->
            val supAffix = SupAffix.fromUpadesha(normalized.sup.text) ?: return subanta.sourceText
            val magnitude = -negative
            SankhyaVacana.requireCompatible(magnitude, supAffix.vacana)
            val declined = sankhyaGenerator.decline(magnitude, supAffix.vibhakti, supAffix.vacana,
                sankhyaGenerator.intrinsicLinga(magnitude) ?: lingaOverride ?: Linga.NAPUMSAKA)
            return sandhiEngine.render(sandhiEngine.joinSamasaMembers("ऋण", declined))
        }
        // A word that no sūtra makes is shown as it is written.
        StatedAffixReading.words(normalized.pratipadika)?.let { words ->
            val word = words.firstOrNull() ?: return subanta.sourceText
            if (!word.sutra.startsWith(dev.panini.derivation.UnadiWords.SOURCE)) return declineStated(word, normalized, lingaOverride)
            // The word of an Uṇādi sūtra is a stem like any other, with the genders the sūtra gives it: कर्मन्, सरित्.
            return sadhayaSubanta(normalized.copy(pratipadika = MulaPratipadika(word.stem, word.stem, normalized.pratipadika.vikarasOf())),
                lingaOverride?.takeIf { word.lingas.isEmpty() || it in word.lingas } ?: word.lingas.firstOrNull())
        }
        val samasa = normalized.pratipadika as? SamasaPratipadika
        if (samasa != null) {
            return try {
                val padas = samasa.angas.map { anga ->
                    val vibhakti = anga.sup?.text
                        ?.let { SupAffix.fromUpadesha(it)?.vibhakti }
                        ?: Vibhakti.PRATHAMA
                    anga.pratipadika.toSamasaPada(anga.pratipadika.baseText(), vibhakti)
                }.let { members ->
                    // 2.4.26 परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः: the compound takes its final member's gender,
                    // which the lexicon resolves through the Liṅgānuśāsana.
                    val last = members.last()
                    val lastEntry = lexicalEntry(last.upadesha)
                    members.dropLast(1) + last.copy(linga = lastEntry?.let(::entryLinga),
                        stemFormation = lastEntry?.stemFormation ?: NominalStemFormation.UNSPECIFIED)
                }
                val outerAffix = SupAffix.fromUpadesha(normalized.sup.text)
                    ?: return subanta.sourceText
                // उत्तर + टाप् after तद्: the feminine affix is still to be joined, which the way below does (तदुत्तराभिः).
                require(samasa.vikaras.none { it is StriVikara } || padas.last().varnas.lastOrNull() != dev.panini.shiksha.Svara.A)
                val samasaLinga = if (samasa.vikaras.any { it is StriVikara }) Linga.STRI else lingaOverride
                samasaEngine.derive(
                    padas, SamasaType.TATPURUSA,
                    outputLinga = samasaLinga,
                    outputVacana = outerAffix.vacana,
                    outputVibhakti = outerAffix.vibhakti,
                ).final.surface
            } catch (_: Exception) {
                // A source-written luk compound can still be declined compositionally
                // when the full samasa derivation has no productive feminine path yet.
                runCatching {
                    require(samasa.angas.dropLast(1).all { it.supLopa == dev.panini.core.SupLopa.LUK })
                    val outerAffix = requireNotNull(SupAffix.fromUpadesha(normalized.sup.text))
                    val compoundBase = samasa.angas.map { it.pratipadika.baseText() }
                        .reduce(sandhiEngine::joinPadas).replace(" ", "")
                    val feminine = samasa.vikaras.singleOrNull { it is StriVikara } as? StriVikara
                    val declinedBase = if (feminine == null) compoundBase else {
                        val samjna = when (feminine.pratyaya) {
                            "टाप्" -> dev.panini.shiksha.Samjna.TAP
                            "ङीप्" -> dev.panini.shiksha.Samjna.NIP
                            "ङीष्" -> dev.panini.shiksha.Samjna.NIS
                            "ङीन्" -> dev.panini.shiksha.Samjna.NIN
                            else -> error("Unsupported feminine compound affix: ${feminine.pratyaya}")
                        }
                        striPratyayaEngine.derive(StriPratyayaRequest(compoundBase, samjna)).final.surface
                    }
                    subantaEngine.derive(SubantaDerivationRequest(
                        declinedBase,
                        outerAffix.vibhakti,
                        outerAffix.vacana,
                        if (feminine == null) lingaOverride ?: Linga.PUMS else Linga.STRI,
                        // आप् only when the stated feminine affix is टाप्; ङी-formed stems are not आबन्त.
                        if (feminine?.pratyaya == "टाप्") NominalStemFormation.AP
                        else NominalStemFormation.UNSPECIFIED,
                    )).final.surface
                }.getOrElse { subanta.sourceText }
            }
        }
        val kridanta = normalized.pratipadika as? KridantaPratipadika
        val sourceStem = kridanta?.let {
            krdantaEngine.deriveSourceStem(
                it.dhatu.mulaDhatu,
                it.krtPratyaya,
                it.dhatu.sanadiPratyayas,
                it.upasargas,
                future = it.future,
            )
        }
        val mula = normalized.pratipadika as? MulaPratipadika
        // मतुप् (5.2.94) and the degree affixes तरप्, तमप् (5.3.57, 5.3.55) are derived, not dropped.
        val derivedTaddhitas = mula?.vikaras?.filterIsInstance<TaddhitaVikara>()?.mapNotNull { vikara ->
            when {
                vikara.pratyayaClass == TaddhitaPratyayaClass.POSSESSIVE -> vikara to dev.panini.shiksha.Samjna.MATUP
                vikara.affix == dev.panini.core.TaddhitaAffix.TARAP -> vikara to dev.panini.shiksha.Samjna.TARAP
                vikara.affix == dev.panini.core.TaddhitaAffix.TAMAP -> vikara to dev.panini.shiksha.Samjna.TAMAP
                vikara.affix == dev.panini.core.TaddhitaAffix.CARAT -> vikara to dev.panini.shiksha.Samjna.CARAT
                vikara.affix == dev.panini.core.TaddhitaAffix.TAYAP -> vikara to dev.panini.shiksha.Samjna.AVAYAVA
                else -> null
            }
        }.orEmpty()
        if (derivedTaddhitas.size > 1) return subanta.sourceText
        val derivedTaddhita = derivedTaddhitas.singleOrNull()
        val taddhitaDerivation = derivedTaddhita?.let { (_, samjna) ->
            val source = requireNotNull(mula).text
            runCatching { taddhitaEngine.derive(source, samjna) }
                    .getOrNull()
        }
        val taddhitaBase = taddhitaDerivation?.final?.surface
        val sourceAffixItMarkers = taddhitaDerivation?.final?.allEffectiveTerms
            ?.filter { it.kind == dev.panini.derivation.TermKind.PRATYAYA }
            ?.flatMap { it.itMarkers + it.sthaniProps?.itMarkers.orEmpty() }?.toSet()
            // क्तवतुँ and क्वसुँ are उगित्, so their feminine takes ङीप् (4.1.6): कृतवती, जग्मुषी.
            ?: if (kridanta?.krtAffix in setOf(dev.panini.core.KrtAffix.KTAVATU, dev.panini.core.KrtAffix.KVASU, dev.panini.core.KrtAffix.SHATR) || mula?.text in likeShatr) setOf(dev.panini.core.ItMarker.U) else emptySet()
        val sourceDhatuId = (sourceStem as? KrdantaSourceStem.Productive)?.derivation?.final?.terms
            // The doubled part of ददत् stands first and names no root.
            ?.firstNotNullOfOrNull { term -> term.sourceDhatuId.takeIf { term.kind == dev.panini.derivation.TermKind.DHATU } }
        // शतृ with its class sign, and the root where there is none: भवन्ती, कुर्वती, ददत् (7.1.78–7.1.81).
        val satr = (sourceStem as? KrdantaSourceStem.Productive)?.takeIf { kridanta?.krtAffix == dev.panini.core.KrtAffix.SHATR }
        fun feminineRequest(samjna: dev.panini.shiksha.Samjna, baseText: String) = StriPratyayaRequest(baseText, samjna, sourceAffixItMarkers,
            satr?.satrMaking ?: setOfNotNull(kridanta?.krtPratyaya, derivedTaddhita?.first?.affix?.upadesha), if (satr != null) satr.satrRoot else sourceDhatuId)
        fun feminine(samjna: dev.panini.shiksha.Samjna, baseText: String) = striPratyayaEngine.derive(feminineRequest(samjna, baseText)).final.surface
        if (derivedTaddhita != null && taddhitaBase == null) return subanta.sourceText
        val baseText = when {
            taddhitaBase != null -> taddhitaBase
            else -> sourceStem?.surface ?: normalized.pratipadika.baseText()
        }
        val striVikaras = ((normalized.pratipadika as? MulaPratipadika)?.vikaras ?: kridanta?.vikaras)
            ?.filterIsInstance<StriVikara>()
            .orEmpty()
        if (striVikaras.size > 1) return subanta.sourceText
        val explicitStri = striVikaras.singleOrNull()
        val isTyadadiPronoun = baseText in setOf("त्यद्", "तद्", "यद्", "एतद्", "किम्", "इदम्")
        val explicitlyFeminineBase = explicitStri?.let { vikara ->
            // त्यदादि pronouns form their feminine paradigm inside SubantaEngine;
            // टाप् here conveys gender and must not replace the lexical pronoun stem first.
            if (isTyadadiPronoun) return@let null
            val samjna = when (vikara.pratyaya) {
                "टाप्" -> dev.panini.shiksha.Samjna.TAP
                "ङीप्" -> dev.panini.shiksha.Samjna.NIP
                "ङीष्" -> dev.panini.shiksha.Samjna.NIS
                "ङीन्" -> dev.panini.shiksha.Samjna.NIN
                else -> return subanta.sourceText
            }
            runCatching { feminine(samjna, baseText) }
                .getOrNull() ?: return subanta.sourceText
        }
        val lexicalSurface = taddhitaBase ?: (normalized.pratipadika as? MulaPratipadika)?.text ?: baseText
        // An आप्-formed stem is known from its declared morphology (गणना: टाप्), never from a written आ.
        val feminineAaBase = lexicalSurface.takeIf {
            lexicalEntry(it)?.stemFormation == NominalStemFormation.AP
        }
        val supAffix = SupAffix.fromUpadesha(normalized.sup.text) ?: return baseText
        when (sourceStem) {
            is dev.panini.derivation.KrdantaSourceStem.Productive -> Unit
            is dev.panini.derivation.KrdantaSourceStem.Unresolved -> return subanta.sourceText
            null -> Unit
        }
        val sankhya = normalized.pratipadika as? SankhyaPratipadika
        val intrinsicNumeralLinga = sankhya?.semanticValue?.value
            ?.let { sankhyaGenerator.intrinsicLinga(it) }
        // 2.4.26 परवल्लिङ्गं द्वन्द्वतत्पुरुषयोः: a hyphen-joined compound (चतुर्-भाग) has its last member's gender.
        val lastMember = subanta.pratipadika.sourceText.trim().takeIf { "-" in it }?.substringAfterLast("-")?.trim()
        // A participle is an adjective: जात, born, is not the noun जात, a class, of the noun list.
        val ownEntry = if (kridanta?.krtAffix in participleAffixes) pratipadikaLexicon.findPratipadika(baseText) else lexicalEntry(baseText)
        val lexicalLinga = (ownEntry?.takeIf { it.linga.isNotEmpty() } ?: lastMember?.let(::lexicalEntry))?.takeIf { it.linga.isNotEmpty() }?.let(::entryLinga)
        val linga = when {
            explicitStri != null -> Linga.STRI
            intrinsicNumeralLinga != null -> intrinsicNumeralLinga
            lingaOverride != null -> lingaOverride
            // सर्वे भवन्तु सुखिनः: with no noun said, सर्व is everything in the singular (सर्वम्) and everyone in the plural.
            baseText == "सर्व" && subanta.pratipadika is MulaPratipadika && supAffix.vacana == Vacana.BAHUVACANA -> Linga.PUMS
            sankhya != null -> Linga.NAPUMSAKA
            // भावे ल्युडन्तः (Liṅgānuśāsana 119).
            kridanta?.krtPratyaya == "ल्युट्" -> lingaEngine.resolve(LingaRuleContext(baseText, pratyaya = "ल्युट्",
                semanticClasses = setOf(LingaSemanticClass.BHAVA), applicableSutraNumbers = setOf("119"))).linga
            // The lexicon resolves through the Liṅgānuśāsana; the engine's own default is masculine.
            else -> lexicalLinga ?: lingaEngine.resolveOrNull(LingaRuleContext(lexicalSurface))?.linga
                // No sūtra and no lexical gender: an ā-final stem is almost always आबन्त (feminine), but आप् is
                // known only from declared morphology, so a masculine paradigm here would be a guess. Leave it as written.
                ?: if (undeclaredAaStem(lexicalSurface)) return subanta.sourceText
                else defaultLinga(lexicalSurface)
        }
        return try {
            if (sankhya?.semanticValue != null) {
                SankhyaVacana.requireCompatible(sankhya.semanticValue.value, supAffix.vacana)
                return sankhyaGenerator.decline(sankhya.semanticValue.value, supAffix.vibhakti, supAffix.vacana, linga)
            }
            // त्यदादि pronouns take their feminine paradigm in SubantaEngine (सा, ताम्), never a separate टाप् stem.
            val derivedFeminineAffix = if (lingaOverride == Linga.STRI && explicitStri == null && lexicalLinga != Linga.STRI && !isTyadadiPronoun) {
                if (dev.panini.core.ItMarker.U in sourceAffixItMarkers || derivedTaddhita?.first?.affix in setOf(dev.panini.core.TaddhitaAffix.CARAT,
                        dev.panini.core.TaddhitaAffix.TAYAP)) dev.panini.shiksha.Samjna.NIP
                // 4.1.41 षिद्गौरादिभ्यश्च: सुन्दरी.
                else if (dev.panini.ganapatha.GanaPatha.isEligibleMember(48, baseText, emptySet())) dev.panini.shiksha.Samjna.NIS
                else dev.panini.shiksha.Samjna.TAP
            } else null
            val derivationBase = explicitlyFeminineBase
                ?: feminineAaBase
                ?: derivedFeminineAffix?.let {
                    feminine(it, baseText)
                }
                ?: baseText
            // आप् (टाप्, डाप्, चाप्) is known from the affix that formed the stem, never from a written आ:
            // an explicit vikāra, the lexicon's declared formation, or the टाप् derived just above.
            val apAffixes = setOf("टाप्", "डाप्", "चाप्")
            val isApFormed = when {
                explicitlyFeminineBase != null -> explicitStri?.pratyaya in apAffixes
                feminineAaBase != null -> true
                derivedFeminineAffix != null -> derivedFeminineAffix == dev.panini.shiksha.Samjna.TAP
                else -> lexicalEntry(baseText)?.stemFormation == NominalStemFormation.AP
            }
            val stemFormation = if (linga == Linga.STRI && isApFormed) NominalStemFormation.AP
            else NominalStemFormation.UNSPECIFIED
            val req = SubantaDerivationRequest(
                derivationBase,
                supAffix.vibhakti,
                supAffix.vacana,
                linga,
                stemFormation,
                // सर्वा is still सर्व, a pronoun (1.1.27), with टाप्: सर्वस्यै, सर्वासाम्.
                pratipadikaUpadesha = if (isApFormed && derivationBase != baseText && dev.panini.ashtadhyayi.adhyaya1.pada1.SarvanamaSutra.let { it.isEligibleStem(baseText) || relativePosition && it.isListedStem(baseText) }) baseText else derivationBase,
                lexicalUses = if (relativePosition) setOf(dev.panini.shiksha.LexicalUse.RELATIVE_POSITION) else emptySet(),
                // A क्विबन्त stem is the dhātu itself (गिर् from गॄ); 8.2.76 reads its dhātu from here. A क्वसु stem needs it for
                // its bha forms (6.4.131: जग्मुषः from जगन्वस्, निन्युषः from निनीवस्).
                sourceDhatuId = sourceDhatuId?.takeIf { kridanta?.krtAffix in setOf(dev.panini.core.KrtAffix.KVIP, dev.panini.core.KrtAffix.KVASU) && linga != Linga.STRI ||
                    kridanta?.krtAffix == dev.panini.core.KrtAffix.KVIP ||
                    satr != null && linga != Linga.STRI && satr.satrRoot != null },
                sourceSuffixUpadeshas = buildSet {
                    // Once ङीप् has made the stem (जग्मुषी) it no longer ends in the उगित् affix, so 7.1.70 does not see it.
                    if (satr != null) { if (linga != Linga.STRI) addAll(satr.satrMaking) } else kridanta?.krtPratyaya?.takeUnless { derivedFeminineAffix == dev.panini.shiksha.Samjna.NIP || explicitStri != null }?.let(::add)
                    (mula?.vikaras ?: kridanta?.vikaras)?.forEach { vikara ->
                        when (vikara) {
                            is TaddhitaVikara -> add(vikara.pratyaya)
                            is StriVikara -> if (!isTyadadiPronoun) add(vikara.pratyaya)
                            else -> Unit
                        }
                    }
                },
                sambodhana = isAddressed && supAffix.vibhakti == Vibhakti.PRATHAMA,
            )
            subantaEngine.derive(req).final.surface.also { surface ->
                // The other forms the options of the grammar allow: तुदती beside तुदन्ती (7.1.80), ददति beside ददन्ति (7.1.79).
                if (certificates != null) {
                    val samjna = derivedFeminineAffix ?: dev.panini.shiksha.Samjna.NIP.takeIf { explicitStri?.pratyaya == "ङीप्" && explicitlyFeminineBase != null }
                    val stems = if (samjna == null) listOf(derivationBase) else (listOf(derivationBase) +
                        striPratyayaEngine.deriveAll(feminineRequest(samjna, baseText)).filter(::plainlySpelt).map { it.final.surface }).distinct()
                    lastAlternatives = stems.flatMap { stem -> subantaEngine.deriveAll(req.copy(pratipadika = stem)) }.filter(::plainlySpelt).map { it.final.surface }
                        .distinct().filter { devoiced(it) != devoiced(surface) }
                }
            }
        } catch (e: Exception) {
            subanta.sourceText
        }
    }

    /** Doubling and the nasal at a pause (8.4.46, 8.4.47, 8.4.57) are ways to write a form, not other forms. */
    /** The gender of a stated word: what the sentence asks of it, or the affix's own (तल् is feminine, त्व neuter), or the masculine. */
    private fun declineStated(word: dev.panini.derivation.StatedWord, subanta: SubantaPada, lingaOverride: Linga?): String {
        val sup = SupAffix.fromUpadesha(subanta.sup.text) ?: return subanta.sourceText
        val vikara = subanta.pratipadika.vikarasOf().lastOrNull() as? StriVikara
        val own = StatedAffixReading.linga(word)
        val linga = if (vikara != null) Linga.STRI else own ?: lingaOverride ?: Linga.PUMS
        val making = setOf(word.affix)
        // A word feminine by itself already has its आप् or ङीप् (गोत्रा, नगरता).
        val feminine = if (linga != Linga.STRI || own == Linga.STRI && word.stem.toVarnas().last() is dev.panini.shiksha.Svara && !word.stem.toVarnas().last().equals(dev.panini.shiksha.Svara.A)) null else {
            val samjna = StatedAffixReading.feminineSamjna(word)
            // आश्विक + टाप्: a word in ठक् takes ङीप् (4.1.15), so this is no word.
            if (vikara != null && StatedAffixReading.feminineAffix(vikara.pratyaya) != samjna) return subanta.sourceText
            runCatching { striPratyayaEngine.derive(StriPratyayaRequest(word.stem, samjna, sourceSuffixUpadeshas = making)).final.surface to samjna }.getOrElse { return subanta.sourceText }
        }
        val stem = feminine?.first ?: word.stem
        val ap = linga == Linga.STRI && (feminine?.second == dev.panini.shiksha.Samjna.TAP || feminine == null && stem.toVarnas().last() == dev.panini.shiksha.Svara.AA)
        val result = runCatching { subantaEngine.derive(SubantaDerivationRequest(stem, sup.vibhakti, sup.vacana, linga,
            if (ap) NominalStemFormation.AP else NominalStemFormation.UNSPECIFIED, sourceSuffixUpadeshas = if (feminine == null) making else emptySet())) }.getOrElse { return subanta.sourceText }
        return result.final.surface
    }

    private fun Pratipadika.vikarasOf() = when (this) {
        is MulaPratipadika -> vikaras
        is KridantaPratipadika -> vikaras
        is SamasaPratipadika -> vikaras
        is UnadyantaPratipadika -> vikaras
        else -> emptyList()
    }

    private fun plainlySpelt(result: dev.panini.derivation.DerivationResult) = result.applications.none { it.sutra in setOf("8.4.46", "8.4.47", "8.4.57") }

    /** So is the stop at a pause (8.4.56): भवत्, भवद्. */
    private fun devoiced(form: String): String = if (!form.endsWith("्") || form.length < 2) form else
        form.dropLast(2) + (mapOf('ग' to 'क', 'ज' to 'च', 'ड' to 'ट', 'द' to 'त', 'ब' to 'प')[form[form.length - 2]] ?: form[form.length - 2]) + "्"

    private fun matchingDhatus(written: String) = DhatuPatha.all.filter { candidate ->
        sameDhatuSurface(candidate.upadesha, written) ||
            sameDhatuSurface(candidate.derivationalSurface, written) ||
            sameDhatuSurface(candidate.sourceSurface, written)
    }

    private fun chosenDhatu(matching: List<dev.panini.dhatupatha.Dhatu>, gana: DhatuGana?): dev.panini.dhatupatha.Dhatu? =
        gana?.let { asked -> matching.firstOrNull { it.gana == asked } }
            ?: matching.firstOrNull { it.preferredForSourceDerivation }
            ?: matching.firstOrNull { it.operations.isNotEmpty() }
            ?: matching.singleOrNull()

    /** ससर्ज: of the homonyms the ending agrees with only one, चुरादि roots being left out where there is no णिच् (3.1.25). */
    private fun dhatuByPada(matching: List<dev.panini.dhatupatha.Dhatu>, tinganta: TingantaPada): dev.panini.dhatupatha.Dhatu? =
        if (tinganta.isKarmani || tinganta.upasargas.isNotEmpty() || tinganta.dhatu.sanadiPratyayas.isNotEmpty()) null
        else matching.filter { it.gana != DhatuGana.CURADI && (it.pada == dev.panini.core.PadaType.UBHAYAPADA || it.pada == tinganta.ting.affix?.pada) }.singleOrNull()

    /** The root of the Dhātupāṭha that [tinganta] is derived from, or null where what is written does not settle it. */
    fun dhatuOf(tinganta: TingantaPada): dev.panini.dhatupatha.Dhatu? =
        rootOf(matchingDhatus(tinganta.dhatu.mulaDhatu), tinganta)

    private fun rootOf(matching: List<dev.panini.dhatupatha.Dhatu>, tinganta: TingantaPada): dev.panini.dhatupatha.Dhatu? {
        val gana = tinganta.lexicalGanaConstraint()
        val chosen = chosenDhatu(matching, gana)
        val byPada = if (gana == null) dhatuByPada(matching, tinganta) else null
        // विदँ + तिप्: the chosen homonym takes the other pada and one that takes the written pada is there.
        val contradicted = chosen?.pada != null && chosen.pada != dev.panini.core.PadaType.UBHAYAPADA && chosen.pada != tinganta.ting.affix?.pada
        return if (chosen == null || contradicted && byPada != null) byPada else chosen
    }

    fun sadhayaTinganta(tinganta: TingantaPada): String {
        if (NaturalScriptStop.matchesHead(tinganta) && !tinganta.isBhaveImperative()) return "विरम"
        if (tinganta.hasContradictorySanadiVikarana()) return tinganta.sourceText
        tinganta.priorAction?.let { derivation ->
            val source = (derivation.upasargas + derivation.dhatu.sourceText + derivation.pratyaya)
                .joinToString(" + ")
            return sadhayaPada(AvyayaPada(source, source, derivation))
        }
        val rawDhatu = tinganta.dhatu.mulaDhatu
        val explicitGana = tinganta.lexicalGanaConstraint()
        val matchingDhatus = matchingDhatus(rawDhatu)
        if (explicitGana != null && matchingDhatus.none { it.gana == explicitGana }) {
            return tinganta.sourceText
        }
        val derivationEntry = rootOf(matchingDhatus, tinganta)
        // With क्यङ् the "root" is a nominal stem (3.1.11), written as it is: शब्द is not the curādi root शब्दँ.
        val nominalAffix = tinganta.dhatu.sanadiPratyayas.firstOrNull() in setOf("क्यङ्", "क्यच्", "काम्यच्", "क्यष्", "णिङ्", "क्विप्", KandvadiRoots.YAK)
        // सेनयति, मुण्डयति: a णिच् after a noun that no root is spelled like (3.1.21, 3.1.25).
        val nama = if (derivationEntry == null || nominalAffix) NamadhatuVerbs.root(rawDhatu, tinganta.dhatu.sanadiPratyayas) else null
        val derivationDhatu = if (nominalAffix || nama != null) rawDhatu else derivationEntry?.upadesha ?: rawDhatu
        // The upasarga joins read only the root's upadeśa as the Dhātupāṭha teaches it (6.1.89, 8.2.19, 8.3.64–8.3.102):
        // the Dhātupāṭha entry, not an executable one (स्थाञँ beside ष्ठा), and certain when the entries share it
        // (तपँ of 1.1140, 4.54 and 10.350).
        val joinEntry = matchingDhatus.filter { it.operations.isEmpty() }.takeIf { it.distinctBy { d -> d.upadesha }.size == 1 }
            ?.first() ?: derivationEntry ?: nama
        val tingAffix = TingAffix.fromUpadesha(tinganta.ting.text) ?: return tinganta.sourceText
        val dhatuIdentity = tinganta.canonicalDhatuIdentity()
        val specialSurface = when {
            dhatuIdentity == CanonicalDhatuIdentity.AS &&
                derivationEntry?.gana == DhatuGana.ADADI &&
                tinganta.dhatu.sanadiPratyayas.isEmpty() &&
                tinganta.lakara == Lakara.LAT -> when (tingAffix) {
                TingAffix.TIP -> "अस्ति"
                TingAffix.TAS -> "स्तः"
                TingAffix.JHI -> "सन्ति"
                TingAffix.SIP -> "असि"
                TingAffix.THAS -> "स्थः"
                TingAffix.THA -> "स्थ"
                TingAffix.MIP -> "अस्मि"
                TingAffix.VAS -> "स्वः"
                TingAffix.MAS -> "स्मः"
                else -> null
            }
            else -> null
        }
        if (specialSurface != null) {
            return joinUpasargas(tinganta.upasargas, specialSurface, joinEntry)
        }
        return try {
            val req = TingantaDerivationRequest(
                dhatu = derivationDhatu,
                vacana = tingAffix.vacana,
                purusha = tingAffix.purusha,
                lakara = tinganta.lakara,
                pada = tingAffix.pada,
                sanadiPratyayas = tinganta.dhatu.sanadiPratyayas,
                gana = derivationEntry?.gana,
                nama = nama?.let { NamadhatuVerbs.meaning(rawDhatu, tinganta.dhatu.sanadiPratyayas) },
                // 3.1.67 सार्वधातुके यक्: the written यक् says the sentence is कर्मणि or भावे.
                prayoga = if (tinganta.isKarmani) dev.panini.core.Prayoga.KARMANI
                    else dev.panini.core.Prayoga.KARTARI,
                upasargas = tinganta.upasargas,
                environments = if (saidWithMang) setOf(dev.panini.derivation.DerivationalEnvironment.MANG_YOGA) else emptySet(),
            )
            val engineFinal = tingantaEngine.derive(req).final
            val engineSurface = engineFinal.surface
            // The abhyāsa at the start of the form (तस्थौ), for 8.3.64 when an upasarga joins it.
            val abhyasaLength = engineFinal.terms.firstOrNull()?.takeIf { it.id == "abhyasa" }?.varnas?.size ?: 0
            // An optional rule (vibhāṣā) may allow more than one form; the sentence keeps the first, the ordinary one,
            // and the certificate names the rest.
            if (certificates != null) {
                lastAlternatives = tingantaEngine.deriveAll(req).map { joinUpasargas(tinganta.upasargas, it.final.surface, joinEntry) }
                    .distinct().filter { it != joinUpasargas(tinganta.upasargas, engineSurface, joinEntry) }
            }
            joinUpasargas(tinganta.upasargas, engineSurface, joinEntry, abhyasaLength)
        } catch (e: Exception) {
            tinganta.sourceText
        }
    }

    /**
     * Joins an upasarga to an already-derived verbal form. The final म् of
     * सम् undergoes anusvāra and, before a stop, homorganic replacement
     * (Aṣṭādhyāyī 8.3.23 and 8.4.58). Thus सम् + योजय becomes संयोजय and
     * सम् + गणय becomes सङ्गणय rather than mechanical concatenations.
     */
    private fun joinUpasargas(upasargas: List<String>, verbalSurface: String, dhatu: Dhatu? = null, abhyasaLength: Int = 0): String {
        if (upasargas.isEmpty()) return verbalSurface
        // Only the innermost upasarga stands directly before the dhātu's form (6.1.89 needs the root).
        return upasargas.foldRightIndexed(verbalSurface) { index, prefix, following ->
            val inner = index == upasargas.lastIndex
            // आङ्'s ङ् is an it (1.3.3, 1.3.9): आनय.
            sandhiEngine.joinPrefix(if (prefix == "आङ्") "आ" else prefix, following, dhatu.takeIf { inner }, abhyasaLength = if (inner) abhyasaLength else 0)
        // The join leaves the end of the verb alone: of the two pausal forms of 8.4.56 it keeps the one the verb was derived with.
        }.let { if (verbalSurface.endsWith("त्") && it.endsWith("द्")) it.dropLast(2) + "त्" else it }
    }

    /** Source spelling may retain the final virāma that a lexicon stem omits. */
    private fun sameDhatuSurface(left: String, right: String): Boolean =
        left == right || left.removeSuffix("्") == right.removeSuffix("्")

    private fun Pratipadika.baseText(): String = when (this) {
        is MulaPratipadika -> text
        is SankhyaPratipadika -> sourceText
        is KridantaPratipadika -> krdantaEngine.deriveSourceStem(
            dhatu.mulaDhatu,
            krtPratyaya,
            dhatu.sanadiPratyayas,
            upasargas,
            future = future,
        ).surface
        is UnadyantaPratipadika -> StatedAffixReading.words(this)?.firstOrNull()?.stem ?: sourceText
        is SamasaPratipadika -> angas.joinToString("") { it.pratipadika.baseText() }
    }

}
