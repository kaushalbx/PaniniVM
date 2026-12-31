package dev.panini.execution

import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.NumeralPadaBinder
import dev.panini.execution.binding.PhalaReference
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.execution.binding.referenceKey
import dev.panini.sankhya.PrimitiveSankhya
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.NamaVakya
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SupBearingPada
import dev.panini.vyakaranam.ast.SupPratyaya
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.withPadas

/**
 * A noun phrase that names a value to be worked out, standing in any case of a sentence (षष्ठी शेषे 2.3.50):
 * सूच्याः प्रथमः सदस्यः, सूच्याः क्रमे सदस्यः, द्वयोः त्रयाणां च योगः, अङ्कस्य द्विगुणम्. Each is replaced by a private name in the same
 * case; both backends work the value out just before the sentence, in the order the phrases are written.
 */
object ValuePhrases {
    /** What an operand of a phrase names. */
    sealed interface Source {
        data class Literal(val value: SanskritValue) : Source
        data class Name(val key: String) : Source
        data object PriorResult : Source
    }

    sealed interface Phrase {
        /** The member of [list] at [position], or its last when that is null. */
        data class Member(val list: Source, val position: Source?) : Phrase
        /** The [part]th of [count] things taken apart in order (1.3.10). */
        data class Part(val whole: Source, val part: Int, val count: Int) : Phrase
        data class Sum(val operands: List<Source>) : Phrase
        data class Product(val operands: List<Source>) : Phrase
        data class Difference(val from: Source, val taken: Source) : Phrase
        // The remainder and quotient of dividing [dividend] by [divisor] (शेष, लब्धि).
        data class Remainder(val dividend: Source, val divisor: Source) : Phrase
        data class Quotient(val dividend: Source, val divisor: Source) : Phrase
        // सीमायाः योगः, सूच्याः घातः: all the members of one collection added or multiplied.
        data class Total(val collection: Source, val product: Boolean) : Phrase
        // भिन्न: [dividend] over [divisor], kept as an exact fraction.
        data class Fraction(val dividend: Source, val divisor: Source) : Phrase
        // रामस्य तृतीया, रामस्य अक्षराणि: what AskedValue answers of one value.
        data class Asked(val of: Source, val what: String) : Phrase
        // आम्रस्य अर्घः: what [owner] holds under [key]; [many] for the plural, one value from each of several owners.
        data class Field(val owner: Source, val key: Source, val many: Boolean) : Phrase
        // [container] with [value] in the place [key] ([NestedData]).
        data class Placed(val container: Source, val key: Source, val value: Source) : Phrase
        // [kosha] without the key [key], or a list without its members [key] ([NestedData.removal]).
        data class Without(val kosha: Source, val key: Source) : Phrase
    }

    data class Operand(val name: String, val phrase: Phrase)
    /**
     * [undecided] is a name whose genitive owns a key only when its value has keys, which is known as the program runs. The caller
     * finds out and projects [invocation] again, with the answer in `owners`.
     */
    data class Projection(val invocation: Invocation, val operands: List<Operand>, val undecided: Source? = null)

    private data class Match(val indices: List<Int>, val phrase: Phrase, val sup: SupPratyaya,
        /** The coordination whose first member is the phrase's head. */
        val joined: SamuccitaSubanta? = null,
        /** How many of [joined]'s leading members the phrase takes. */
        val taken: Int = 1,
        /** The phrase stands only if this has keys. */
        val undecided: Source? = null)

    fun present(invocation: Invocation): Boolean = find(invocation, emptySet(), emptyMap()) != null ||
        NestedData.placing(invocation, emptySet()) != null || NestedData.removal(invocation, emptySet()) != null ||
        NestedData.placings(invocation, emptySet()) != null

    /** Without [owners] no genitive is asked whether it owns a key. */
    fun project(invocation: Invocation, prefix: String, knownOperationStems: Set<String> = emptySet(),
        owners: Map<Source, Boolean>? = null): Projection {
        var current = invocation
        val operands = mutableListOf<Operand>()
        val certain = mutableSetOf<Source>()
        var stopped: Source? = null
        fun add(phrase: Phrase): Source.Name = "$prefix${operands.size}".let { operands += Operand(it, phrase); Source.Name(it) }
        /** The value [words] name, worked out before the placing it is for. */
        fun value(words: List<Pada>): Source? {
            val inner = project(current.withPadas(words + GIVES, GIVES), "$prefix${operands.size}_", knownOperationStems, owners)
            if (inner.undecided != null) { stopped = inner.undecided; return null }
            val word = inner.invocation.vakya.padas.singleOrNull { it !is TingantaPada } ?: return null
            if (!NestedData.isAccusative(word)) return null
            return source(word)?.also { operands += inner.operands }
        }
        /** The owners along [path], outermost first, each taken out of the one before it. */
        fun containers(path: NestedData.Path): List<Source> = path.steps.dropLast(1).runningFold(source(path.owner)!!) { owner, step ->
            add(Phrase.Member(owner, step.key)) }
        if (owners != null) {
            NestedData.placings(current, knownOperationStems)?.let { (owner, placed) ->
                if (placed.any { source(it.second) == null }) return@let
                val whole = placed.fold(source(owner)!!) { held, (place, value) -> add(Phrase.Placed(held, place.key, source(value)!!)) } as Source.Name
                return Projection(current.withPadas(listOf(nominative(whole.key), GIVES), GIVES), operands)
            }
            NestedData.placing(current, knownOperationStems)?.let { placing ->
                stopped = null
                val value = value(placing.rest)
                stopped?.let { return Projection(invocation, emptyList(), it) }
                if (value != null) {
                    val steps = placing.path.steps
                    val held = containers(placing.path)
                    val whole = (steps.lastIndex downTo 1).fold(value) { inner, at -> add(Phrase.Placed(held[at], steps[at].key, inner)) }
                    return Projection(current.withPadas(listOf(placing.path.owner, NestedData.inPlace(steps.first().pada),
                        accusative((whole as Source.Name).key), current.vakya.padas.first { it is TingantaPada })), operands)
                }
            }
            NestedData.change(current, knownOperationStems)?.let { change ->
                val steps = change.path.steps
                val owner = source(change.path.owner)!!
                if (steps.first().key is Source.Name) when (owners[owner]) {
                    null -> return Projection(invocation, emptyList(), owner)
                    false -> return@let
                    true -> Unit
                }
                val held = containers(change.path)
                val old = if (change.value.any(NestedData::isPlace)) add(Phrase.Member(held.last(), steps.last().key)).key else ""
                stopped = null
                val value = value(change.value.map { NestedData.rename(it, old) })
                stopped?.let { return Projection(invocation, emptyList(), it) }
                if (value == null) { operands.clear(); return@let }
                val whole = accusative((steps.indices.reversed().fold(value) { inner, at -> add(Phrase.Placed(held[at], steps[at].key, inner)) } as Source.Name).key)
                // What फल holds is a value, not a name to keep it under.
                return if (owner == Source.PriorResult) Projection(current.withPadas(listOf(nominative(whole.pratipadika.referenceKey()), GIVES), GIVES), operands)
                    else (change.sentence.vakya.padas.last() as TingantaPada).let { verb ->
                        Projection(current.withPadas(listOf(whole, NestedData.inPlace(change.path.owner), verb), verb), operands) }
            }
        }
        // गृहकोशस्य रामात् अर्घं निर्हर gives the whole गृहकोश, as a placing inside it does.
        owners?.let { NestedData.removal(current, knownOperationStems) }?.let { removal ->
            val path = removal.path ?: return@let
            val owner = source(path.owner)!!
            when (owners[owner]) {
                null -> return Projection(invocation, emptyList(), owner)
                false -> return@let
                true -> Unit
            }
            val held = containers(path)
            val inner = removal.keys.fold<Pada, Source>(add(Phrase.Member(held.last(), path.steps.last().key))) { rest, key -> add(Phrase.Without(rest, source(key)!!)) }
            val whole = path.steps.indices.reversed().fold(inner) { value, at -> add(Phrase.Placed(held[at], path.steps[at].key, value)) } as Source.Name
            return Projection(current.withPadas(listOf(nominative(whole.key), GIVES), GIVES), operands)
        }
        while (true) {
            val match = find(current, knownOperationStems, owners, certain) ?: run {
                val removal = owners?.let { NestedData.removal(current, knownOperationStems) }?.takeIf { it.path == null } ?: return Projection(current, operands)
                val of = source(removal.owner)!!
                val left = removal.keys.fold(of) { rest, key -> add(Phrase.Without(rest, source(key)!!)) } as Source.Name
                return Projection(current.withPadas(listOf(nominative(left.key), GIVES), GIVES), operands)
            }
            if (match.undecided != null) return Projection(current, operands, match.undecided)
            taking(current, match)?.let { return Projection(it, operands) }
            val name = "$prefix${operands.size}"
            if (match.phrase is Phrase.Field) certain += Source.Name(name)
            operands += Operand(name, match.phrase)
            val replacement = SubantaPada("$name + ${match.sup.text}", MulaPratipadika(name, name), match.sup)
            // The head is the last of its words; the phrase's other words go with it.
            val padas = current.vakya.padas.mapIndexedNotNull { at, pada ->
                if (at == match.indices.last()) match.joined?.copy(members = listOf(replacement) + match.joined.members.drop(match.taken)) ?: replacement
                else pada.takeIf { at !in match.indices } }
            // रामस्य तृतीयां कारय: the form is what is made, so the sentence only gives it.
            val made = (match.phrase as? Phrase.Field)?.takeIf { padas.size == 2 &&
                padas.filterIsInstance<TingantaPada>().singleOrNull()?.let(::takes) == true } ?: (match.phrase as? Phrase.Asked)?.takeIf { AskedValue.isForm(it.what) && padas.size == 2 &&
                padas.filterIsInstance<TingantaPada>().singleOrNull()?.canonicalDhatuIdentity() == CanonicalDhatuIdentity.KRU }
            current = if (made == null) current.withPadas(padas)
                else current.withPadas(listOf(replacement.copy(sourceText = "$name + सुँ", sup = SupPratyaya("सुँ", "सुँ")), GIVES), GIVES)
        }
    }

    private fun accusative(name: String) = SubantaPada("$name + अम्", MulaPratipadika(name, name), SupPratyaya("अम्", "अम्"))

    private fun nominative(name: String) = SubantaPada("$name + सुँ", MulaPratipadika(name, name), SupPratyaya("सुँ", "सुँ"))

    private fun takes(verb: TingantaPada) = verb.canonicalDhatuIdentity() == CanonicalDhatuIdentity.GRAH && verb.upasargas.isEmpty() &&
        verb.dhatu.sanadiPratyayas.isEmpty() && verb.lakara.commands

    /** आम्रस्य अर्घं गृहाण is आम्रात् अर्घे मूल्यं गृहाण, a ग्रहण like any other. */
    private fun taking(invocation: Invocation, match: Match): Invocation? {
        val field = match.phrase as? Phrase.Field ?: return null
        val padas = invocation.vakya.padas
        if (field.many || padas.size != 3 || padas.filterIsInstance<TingantaPada>().singleOrNull()?.let(::takes) != true ||
            match.sup.affixCandidates != listOf(SupAffix.AM)) return null
        val owner = padas[match.indices.first()] as SubantaPada
        val from = SupPratyaya("ङसिँ", "ङसिँ")
        return invocation.withPadas(listOf(owner.copy(sourceText = "${owner.pratipadika.sourceText} + ङसिँ", sup = from),
            NestedData.inPlace(padas[match.indices.last()]), SubantaPada("मूल्य + अम्", MulaPratipadika("मूल्य", "मूल्य"), SupPratyaya("अम्", "अम्")),
            padas.first { it is TingantaPada }))
    }

    /** आम्रस्य अर्घः: the genitive's own key, where the genitive has keys. */
    private fun field(padas: List<Pada>, index: Int, procedures: Set<String>, owners: Map<Source, Boolean>, certain: Set<Source>): Match? {
        val owner = padas[index] as? SubantaPada ?: return null
        val key = padas.getOrNull(index + 1) as? SubantaPada ?: return null
        if (!NestedData.isOwner(owner) || !NestedData.isKey(key, procedures) || key.sup.affixCandidates == listOf(SupAffix.NGI) ||
            index > 0 && NestedData.isOwner(padas[index - 1])) return null
        val of = source(owner) ?: return null
        // गृहकोशस्य रामस्य अर्घः: what is read has keys too. Before च the next genitive may be another thing to add.
        val joined = padas.drop(index).dropWhile(::genitive).firstOrNull().let { it is AvyayaPada && it.form == "च" }
        val decided = owners[of] ?: if (of in certain && !joined) true else null
        if (decided == false) return null
        val many = key.sup.affixCandidates.all { it.vacana == dev.panini.core.Vacana.BAHUVACANA }
        // अर्घाणां योगः: the values read are one list.
        val sup = if (many && key.sup.supports(Vibhakti.SASTHI)) SupPratyaya("ङस्", "ङस्") else key.sup
        return Match(listOf(index, index + 1), Phrase.Field(of, Source.Name(key.pratipadika.referenceKey()), many), sup, undecided = of.takeIf { decided == null })
    }

    private fun find(invocation: Invocation, procedures: Set<String>, owners: Map<Source, Boolean>?, certain: Set<Source> = emptySet()): Match? {
        val padas = invocation.vakya.padas
        val verb = padas.filterIsInstance<TingantaPada>().singleOrNull()
        fun within(order: List<Int>): Match? {
            val arranged = order.map(padas::get)
            return arranged.indices.firstNotNullOfOrNull { index ->
                asked(arranged, index, verb) ?: part(arranged, index) ?: member(arranged, index, verb) ?:
                    owners?.let { field(arranged, index, procedures, it, certain) } ?: total(arranged, index, procedures) ?: arithmetic(arranged, index, verb, procedures) ?: multiple(arranged, index, procedures) ?: fraction(arranged, index)
            }?.let { it.copy(indices = it.indices.map(order::get)) }
        }
        within(padas.indices.toList())?.let { return it }
        // आद्यन्तयोः योगं द्वे च विभज्य: च has joined the phrase's head to another object, so it is read as the first of them.
        padas.withIndex().forEach { (at, pada) ->
            val first = (pada as? SamuccitaSubanta)?.members?.firstOrNull() as? SubantaPada ?: return@forEach
            val written = padas.toMutableList().also { it[at] = first }
            written.indices.firstNotNullOfOrNull { index ->
                asked(written, index, verb) ?: member(written, index, verb) ?: arithmetic(written, index, verb, procedures) ?: multiple(written, index, procedures) ?: fraction(written, index)
            }?.takeIf { it.indices.last() == at }?.let { return it.copy(joined = pada) }
        }
        // तृतीयं भागं त्रीणि च गुणय: a fraction may be the first members of a coordination; it replaces just those members.
        padas.withIndex().forEach { (at, pada) ->
            val group = pada as? SamuccitaSubanta ?: return@forEach
            val expanded = padas.take(at) + group.members + padas.drop(at + 1)
            fraction(expanded, at)?.takeIf { match -> match.indices.first() == at && match.indices.size < group.members.size &&
                match.indices.all { it < at + group.members.size } }?.let { match ->
                return match.copy(indices = listOf(at), joined = group, taken = match.indices.size) }
        }
        // Word order is free: with one genitive in the sentence there is nothing else its selector and head could go with.
        val genitive = padas.indices.filter { genitive(padas[it]) }.singleOrNull() ?: return null
        val rest = padas.indices - genitive
        rest.forEach { head ->
            // With more words than the owner, its key and the verb, the key stands beside its owner.
            within(listOf(genitive, head))?.takeIf { it.phrase !is Phrase.Field || padas.size == 3 }?.let { return it }
            rest.forEach { selector -> if (selector != head) within(listOf(genitive, selector, head))?.takeIf { it.phrase !is Phrase.Field }?.let { return it } }
        }
        return null
    }

    /** A private operand written by [PairedPlacement], not by the program. */
    internal fun partPada(whole: String, part: Int, count: Int) =
        SubantaPada("$whole + अम्", MulaPratipadika("$PART$part$PART$count$PART$whole", "$PART$part$PART$count$PART$whole"), SupPratyaya("अम्", "अम्"))

    /** A private head, written by [NaturalUpdate]: the first genitive less the second. */
    internal const val DIFFERENCE = "__pvm_difference"

    private const val PART = "__pvm_part_"

    /** Gives the value as it stands, a word, a number or a kośa. */
    private val GIVES: TingantaPada by lazy {
        ((dev.panini.vyakaranam.parser.PaniniParser().parse("एक + सुँ शब्द + क्यङ् + लोट् + त ।").body as Invocation).vakya as AkhyataVakya).tinganta.copy(
            dhatu = dev.panini.vyakaranam.ast.DhatuPrakriti("${DenominativeConversion.AS_IT_IS} + क्यङ्", DenominativeConversion.AS_IT_IS, listOf("क्यङ्"))) }

    /** रामस्य तृतीया, रामस्य तृतीयायाः बहुवचनम्, रामस्य (लघूनि) अक्षराणि, रामस्य (प्रथमस्य अक्षरस्य) मात्राः; and the words a lowering wrote. */
    private fun asked(padas: List<Pada>, index: Int, verb: TingantaPada?): Match? {
        AskedValue.read(padas[index])?.let { (what, name) ->
            return Match(listOf(index), Phrase.Asked(if (name == PhalaReference.KEY) Source.PriorResult else Source.Name(name), what), (padas[index] as SubantaPada).sup) }
        val owner = singularGenitive(padas, index) as? SubantaPada ?: return null
        val next = padas.getOrNull(index + 1) as? SupBearingPada ?: return null
        AskedValue.told(stem(next), next.sup.affixCandidates.all { it.vacana == dev.panini.core.Vacana.BAHUVACANA }, owner.pratipadika)?.let { what ->
            return Match(listOf(index, index + 1), Phrase.Asked(source(owner) ?: return null, what), next.sup) }
        val word = owner.takeIf { stem(it) != null } ?: return null
        val after = padas.getOrNull(index + 2) as? SupBearingPada
        fun of(length: Int, what: String?, head: SupBearingPada): Match? =
            what?.let { Match((index until index + length).toList(), Phrase.Asked(source(word) ?: return null, it), head.sup) }
        val written = stem(next)
        if (AskedValue.isCase(written)) {
            stem(after ?: next)?.takeIf { after != null && SupAffix.NGAS in next.sup.affixCandidates }?.let { number ->
                AskedValue.form(written!!, number)?.let { return of(3, it, after!!) } }
            // सूच्याः तृतीयां गृहाण, उद्धर and सूच्याः तृतीयायां स्थापय are the retrieval and placing frames of a list.
            if (verb?.canonicalDhatuIdentity() == CanonicalDhatuIdentity.GRAH || verb?.dhatu?.mulaDhatu in setOf("हृ", "हृञ्") ||
                verb?.canonicalDhatuIdentity() == CanonicalDhatuIdentity.STHA && next.sup.affixCandidates == listOf(SupAffix.NGI)) return null
            // सूच्याः तृतीयां सङ्ख्याम्: an ordinal beside its noun names no case.
            return if (padas.any { it !== next && it !== word && (it as? SupBearingPada)?.sup?.text == next.sup.text && !AskedValue.isCase(stem(it)) }) null else of(2, AskedValue.form(written!!), next)
        }
        if (written != null) AskedValue.syllables(written)?.let { return of(2, it, next) }
        val head = after?.let(::stem) ?: return null
        if (AskedValue.isWeight(written) && next.sup.text == after.sup.text) return of(3, AskedValue.syllables(head, written), after)
        val place = PuranaPratyayaResolver.ordinalValue(next) ?: 0L // an unknown place is no place: said, not counted as one word
        val last = padas.getOrNull(index + 3) as? SupBearingPada
        if (head == "अक्षर" && last != null && stem(last) == "मात्रा" && SupAffix.NGAS in next.sup.affixCandidates && SupAffix.NGAS in after.sup.affixCandidates)
            return of(4, AskedValue.syllables("मात्रा", position = place), last)
        return if (head == "अक्षर" && next.sup.sharesSlotWith(after.sup)) of(3, AskedValue.syllables(head, position = place), after) else null
    }

    private fun part(padas: List<Pada>, index: Int): Match? {
        val pada = padas[index] as? SubantaPada ?: return null
        val written = stem(pada)?.takeIf { it.startsWith(PART) }?.split(PART) ?: return null
        val whole = if (written[3] == PhalaReference.KEY) Source.PriorResult else Source.Name(written[3])
        return Match(listOf(index), Phrase.Part(whole, written[1].toInt(), written[2].toInt()), pada.sup)
    }

    private fun member(padas: List<Pada>, index: Int, verb: TingantaPada?): Match? {
        val list = singularGenitive(padas, index) ?: return null
        val head = padas.getOrNull(index + 2) as? SubantaPada ?: return null
        if (stem(head) != "सदस्य" || head.sup.affixCandidates.none { it in singular }) return null
        // सूच्याः प्रथमं सदस्यं गृहाण / उद्धर are the retrieval frames themselves, and सूच्याः प्रथमे सदस्यं स्थापय places one.
        // कोशस्य मासे सूच्याः प्रथमं सदस्यं स्थापय puts the member itself somewhere: it is read like any other object.
        // So is any other verb that puts a member in a place (प्रथमे सदस्यं निक्षिप्य): only printing, which takes no place, reads one there.
        val frame = verb?.canonicalDhatuIdentity() in setOf(CanonicalDhatuIdentity.GRAH, CanonicalDhatuIdentity.STHA) ||
            verb?.dhatu?.mulaDhatu in setOf("हृ", "हृञ्")
        val selector = padas[index + 1]
        val sup = (selector as? SupBearingPada)?.sup ?: return null
        val agrees = sup.sharesSlotWith(head.sup)
        val inPlace = sup.affixCandidates == listOf(SupAffix.NGI) && head.sup.affixCandidates != listOf(SupAffix.NGI)
        if (!agrees && !inPlace) return null
        val accusative = head.sup.affixCandidates == listOf(SupAffix.AM)
        val placed = agrees && verb?.canonicalDhatuIdentity() == CanonicalDhatuIdentity.STHA
        if (accusative && (frame && !placed || inPlace && verb?.canonicalDhatuIdentity() != CanonicalDhatuIdentity.MUDR)) return null
        val position: Source? = when {
            stem(selector) == "अन्तिम" -> if (agrees) null else return null
            else -> PuranaPratyayaResolver.ordinalValue(selector)?.let { Source.Literal(number(it)) }
                ?: (if (inPlace) source(selector) else null) ?: return null
        }
        return Match((index..index + 2).toList(), Phrase.Member(source(list) ?: return null, position), head.sup)
    }

    /** द्वयोः त्रयाणां च योगः, घातः: the coordinated genitives are what is added or multiplied. */
    private fun arithmetic(padas: List<Pada>, index: Int, verb: TingantaPada?, procedures: Set<String>): Match? {
        // च after the genitives joins them; the parser keeps it either as one coordinated pada or as a word of its own.
        val group = padas[index] as? SamuccitaSubanta
        val written: List<Pada> = group?.members ?: padas.drop(index).takeWhile { genitive(it) }
        val headIndex = if (group != null) index + 1 else {
            val joiner = index + written.size
            if ((padas.getOrNull(joiner) as? AvyayaPada)?.form != "च") return null
            joiner + 1
        }
        if (written.size < 2 || written.any { !genitive(it) }) return null
        val head = padas.getOrNull(headIndex) as? SubantaPada ?: return null
        val name = stem(head)
        // With कृ the genitives are a procedure's objects (2.3.65).
        if (name !in setOf("योग", "घात", "शेष", "लब्धि", "भिन्न", DIFFERENCE) || name in setOf("शेष", "लब्धि", "भिन्न") && written.size != 2 || verb?.canonicalDhatuIdentity() == CanonicalDhatuIdentity.KRU) return null
        if (qualified(padas, index)) return null
        // योजनस्य फलस्य त्रयाणां च योगः: an earlier action's result, read elsewhere.
        if (written.drop(1).any { it is SubantaPada && PhalaReference.isReference(it) }) return null
        val operands = written.map { source(it) ?: return null }
        return Match((index..headIndex).toList(), when (name) {
            "योग" -> Phrase.Sum(operands)
            DIFFERENCE -> Phrase.Difference(operands[0], operands[1])
            "शेष" -> Phrase.Remainder(operands[0], operands[1])
            "लब्धि" -> Phrase.Quotient(operands[0], operands[1])
            "भिन्न" -> Phrase.Fraction(operands[0], operands[1])
            else -> Phrase.Product(operands)
        }, head.sup)
    }

    /** सीमायाः योगः: one genitive collection and योग or घात. */
    private fun total(padas: List<Pada>, index: Int, procedures: Set<String>): Match? {
        val whole = singularGenitive(padas, index) as? SubantaPada ?: return null
        val head = padas.getOrNull(index + 1) as? SubantaPada ?: return null
        val name = stem(head)?.takeIf { it in setOf("योग", "घात") && it !in procedures } ?: return null
        if (PhalaReference.isReference(whole)) return null
        return Match(listOf(index, index + 1), Phrase.Total(source(whole) ?: return null, name == "घात"), head.sup)
    }

    private fun genitive(pada: Pada) = (pada as? SupBearingPada)?.sup?.supports(Vibhakti.SASTHI) == true

    /** अङ्कस्य द्विगुणम्: so many times the genitive. */
    private fun multiple(padas: List<Pada>, index: Int, procedures: Set<String>): Match? {
        val base = singularGenitive(padas, index) ?: return null
        val head = padas.getOrNull(index + 1) as? SubantaPada ?: return null
        val written = head.pratipadika.referenceKey()
        if (!written.endsWith("-गुण") || written in procedures || qualified(padas, index)) return null
        val times = PrimitiveSankhya.fromAnnotatedPratipadika(written.removeSuffix("-गुण"))?.value ?: return null
        return Match((index..index + 1).toList(), Phrase.Product(listOf(source(base) ?: return null, Source.Literal(number(times)))), head.sup)
    }

    /**
     * The हर a single fraction word names: अर्ध a half and पाद a quarter (Amarakośa: पादस्तुरीयो भागः). Null for any other word.
     */
    internal fun fractionDenominator(pada: Pada): Long? = when ((pada as? SubantaPada)?.pratipadika?.referenceKey()) {
        "अर्ध" -> 2L
        "पाद" -> 4L
        else -> null
    }

    private val segmented = dev.panini.sankhya.SankhyaEvaluator()

    /**
     * One part: अर्धम्, पादः, or an ordinal agreeing with भाग or अंश, as the kośa says it (कला तु षोडशो भागः, Amarakośa 1.3.206):
     * तृतीयः भागः is a third. The indices it spans, its हर and its sup.
     */
    private fun bhaga(padas: List<Pada>, at: Int): Triple<List<Int>, Long, SupPratyaya>? {
        val word = padas.getOrNull(at) ?: return null
        fractionDenominator(word)?.let { return Triple(listOf(at), it, (word as SubantaPada).sup) }
        // Word order is free: the ordinal may stand on either side of its noun (भागं तृतीयम्).
        fun noun(pada: Pada?) = (pada as? SubantaPada)?.takeIf {
            (it.pratipadika as? MulaPratipadika)?.takeIf { stem -> stem.vikaras.isEmpty() }?.text in setOf("भाग", "अंश") }
        val next = padas.getOrNull(at + 1) ?: return null
        val (ordinal, head) = noun(next)?.let { word to it } ?: noun(word)?.let { next to it } ?: return null
        if ((ordinal as? SupBearingPada)?.sup?.text != head.sup.text) return null
        val den = PuranaPratyayaResolver.ordinalValue(ordinal)?.takeIf { it >= 2L } ?: return null
        return Triple(listOf(at, at + 1), den, head.sup)
    }

    /**
     * त्रयः चतुर्थाः भागाः (¾): a count agreeing with the part is its अंश. अङ्कस्य तृतीयः भागः: a genitive before it is what it is a
     * part of (प्रभाग when that is itself a fraction).
     */
    private fun fraction(padas: List<Pada>, index: Int): Match? {
        fun literal(at: Int): Triple<List<Int>, SanskritValue, SupPratyaya>? {
            // सार्ध + द्वि, सपाद, पादोन: one segmented word the number grammar reads as a whole number and a part.
            (padas.getOrNull(at) as? dev.panini.vyakaranam.ast.SankhyaPada)?.let { word ->
                (runCatching { segmented.evaluateStems(word.stems) }.getOrNull() as? dev.panini.sankhya.SankhyaExpression.RationalFraction)
                    ?.takeIf { it.denominator > 1L }?.let { f -> return Triple(listOf(at), Fractions.of(f.numerator, f.denominator) ?: return null, word.sup) } }
            // The count may follow the part too: भागौ तृतीयौ द्वौ.
            bhaga(padas, at)?.let { (indices, den, sup) -> (padas.getOrNull(indices.last() + 1) as? SupBearingPada)?.takeIf { it.sup.text == sup.text }
                ?.let { count -> (NumeralPadaBinder.resolveSemanticValue(count) as? SanskritValue.Sankhya)?.value?.takeIf { it >= 2L } }
                ?.let { n -> return Triple(indices + (indices.last() + 1), Fractions.of(n, den) ?: return null, sup) } }
            bhaga(padas, at)?.let { (indices, den, sup) -> return Triple(indices, Fractions.of(1, den) ?: return null, sup) }
            val count = padas.getOrNull(at) as? SupBearingPada ?: return null
            val (indices, den, sup) = bhaga(padas, at + 1) ?: return null
            if (count.sup.text != sup.text) return null
            // एकम् अर्धम् is two members, one and a half; only a count of two or more counts parts (द्वौ तृतीयौ भागौ).
            val n = (NumeralPadaBinder.resolveSemanticValue(count) as? SanskritValue.Sankhya)?.value?.takeIf { it >= 2L } ?: return null
            return Triple(listOf(at) + indices, Fractions.of(n, den) ?: return null, sup)
        }
        // The literal first: in त्रयाणां चतुर्थानां भागानाम् the genitive count belongs to the fraction.
        literal(index)?.let { (indices, value, sup) ->
            // मुद्रय तृतीयं भागम् अङ्कस्य: word order is free, so a genitive elsewhere in the sentence is what the part is of.
            if (padas.indices.any { it !in indices && it != index - 1 && singularGenitive(padas, it) is SubantaPada }) return null
            return Match(indices, Phrase.Product(listOf(Source.Literal(value))), sup)
        }
        val base = singularGenitive(padas, index) ?: return null
        val (indices, value, sup) = literal(index + 1) ?: return null
        return Match(listOf(index) + indices, Phrase.Product(listOf(source(base) ?: return null, Source.Literal(value))), sup)
    }

    /** योजनस्य फलस्य …: a genitive that itself has a genitive names an earlier action's result, read elsewhere. */
    private fun qualified(padas: List<Pada>, index: Int): Boolean =
        (padas.getOrNull(index - 1) as? SupBearingPada)?.sup?.supports(Vibhakti.SASTHI) == true

    private fun singularGenitive(padas: List<Pada>, index: Int): SupBearingPada? =
        (padas[index] as? SupBearingPada)?.takeIf { SupAffix.NGAS in it.sup.affixCandidates || numeral(it) && it.sup.supports(Vibhakti.SASTHI) }
            ?.takeUnless { qualified(padas, index) }

    private fun numeral(pada: Pada) = pada !is SubantaPada

    private fun stem(pada: Pada): String? = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)
        ?.takeIf { it.vikaras.isEmpty() }?.text

    private fun source(pada: Pada): Source? {
        NumeralPadaBinder.resolveSemanticValue(pada)?.let { return Source.Literal(it) }
        val subanta = pada as? SubantaPada ?: return null
        return if (PhalaReference.isReference(subanta)) Source.PriorResult else Source.Name(subanta.pratipadika.referenceKey())
    }

    private fun number(value: Long): SanskritValue.Sankhya =
        SanskritValue.Sankhya(value, renderSankhyaResult(value) ?: value.toString())

    private val singular = setOf(SupAffix.SU, SupAffix.AM, SupAffix.TA, SupAffix.NGE, SupAffix.NGASI, SupAffix.NGAS, SupAffix.NGI)

    /** The value of [phrase], or the failure of working it out. */
    internal fun evaluate(phrase: Phrase, resolve: (String) -> SanskritValue?): ExecutionResult {
        fun value(source: Source): SanskritValue? = when (source) {
            is Source.Literal -> source.value
            is Source.Name -> resolve(source.key)
            Source.PriorResult -> resolve(PhalaReference.RUNTIME_KEY)
        }
        /** A word that names no value is itself the value (1.1.68). */
        fun named(source: Source) = value(source) ?: (source as? Source.Name)?.let { SanskritValue.Shabda(it.key) }
        fun failed(diagnostic: ExecutionDiagnostic) = CollectionDiagnostics.failure(diagnostic)
        val result = when (phrase) {
            is Phrase.Member -> {
                val list = value(phrase.list)
                val place = phrase.position?.let { value(it) ?: (it as? Source.Name)?.let { name -> SanskritValue.Shabda(name.key) } }
                val kosha = list as? SanskritValue.Rupa
                if (kosha != null && place != null) try { return success(Kosha.lookup(kosha, place)) }
                    catch (error: PersistentListOperationException) { return error.failure() }
                val items = membersOf(list)?.items ?: return failed(CollectionDiagnostics.notACollection())
                if (phrase.position == null) items.lastOrNull() ?: return failed(CollectionDiagnostics.empty())
                else {
                    val at = when (place) {
                        is SanskritValue.Sankhya -> place.value
                        is SanskritValue.Purana -> place.value
                        else -> return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "स्थानं सङ्ख्या भवेत्। (A place in a list is a number.)")
                    }
                    items.getOrNull(Math.toIntExact((at - 1L).coerceIn(-1L, Int.MAX_VALUE.toLong())))
                        ?: return failed(CollectionDiagnostics.position(at, items.size))
                }
            }
            is Phrase.Part -> try { correspondingPart(value(phrase.whole), phrase.part, phrase.count) }
                catch (error: PersistentListOperationException) { return error.failure() }
            is Phrase.Field -> try { fieldOf(value(phrase.owner) ?: return failed(CollectionDiagnostics.notACollection()), named(phrase.key)!!, phrase.many) }
                catch (error: PersistentListOperationException) { return error.failure() }
            is Phrase.Placed -> try {
                val container = named(phrase.container) ?: return failed(CollectionDiagnostics.notACollection())
                val place = named(phrase.key)!!
                Kosha.of(container)?.let { Kosha.place(it, place, named(phrase.value)!!) } ?: replaceListMember(container, place, named(phrase.value)!!)
            } catch (error: PersistentListOperationException) { return error.failure() }
            is Phrase.Without -> try {
                withoutMember(value(phrase.kosha) ?: return failed(CollectionDiagnostics.notACollection()), named(phrase.key)!!)
            } catch (error: PersistentListOperationException) { return error.failure() }
            is Phrase.Asked -> return AskedValue.answer(phrase.what, value(phrase.of) ?: (phrase.of as? Source.Name)?.let { SanskritValue.Shabda(it.key) })
            is Phrase.Total -> {
                val items = membersOf(value(phrase.collection))?.items ?: return failed(CollectionDiagnostics.notACollection())
                if (items.any { Fractions.parts(it) == null }) return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सङ्ख्या अपेक्षिता। (A sum or product is of numbers.)")
                items.drop(1).fold(items.firstOrNull() ?: number(if (phrase.product) 1L else 0L)) { a, b ->
                    Fractions.combine(if (phrase.product) Fractions.Operation.MULTIPLY else Fractions.Operation.ADD, a, b)
                        ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सङ्ख्या अतिमहती। (The number is too large.)") }
            }
            is Phrase.Sum, is Phrase.Product, is Phrase.Difference, is Phrase.Fraction -> {
                val (operands, operation) = when (phrase) {
                    is Phrase.Sum -> phrase.operands to Fractions.Operation.ADD
                    is Phrase.Product -> phrase.operands to Fractions.Operation.MULTIPLY
                    is Phrase.Difference -> listOf(phrase.from, phrase.taken) to Fractions.Operation.SUBTRACT
                    is Phrase.Fraction -> listOf(phrase.dividend, phrase.divisor) to Fractions.Operation.DIVIDE
                    else -> error("unreachable")
                }
                val values = operands.map { value(it)?.takeIf { v -> Fractions.parts(v) != null }
                    ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सङ्ख्या अपेक्षिता। (A sum or product is of numbers.)") }
                if (operation == Fractions.Operation.DIVIDE && Fractions.parts(values[1])?.first?.signum() == 0)
                    return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "शून्येन भागः न सम्भवति। (Division by zero.)")
                values.drop(1).fold(values.first()) { a, b -> Fractions.combine(operation, a, b)
                    ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सङ्ख्या अतिमहती। (The number is too large.)") }
            }
            is Phrase.Remainder, is Phrase.Quotient -> {
                val (dividend, divisor) = when (phrase) {
                    is Phrase.Remainder -> phrase.dividend to phrase.divisor
                    is Phrase.Quotient -> phrase.dividend to phrase.divisor
                    else -> error("unreachable")
                }.let { (a, b) -> value(a) to value(b) }
                if (Fractions.wholeOf(dividend) == null || Fractions.wholeOf(divisor) == null)
                    return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "सङ्ख्या अपेक्षिता। (A sum or product is of numbers.)")
                Fractions.divide(dividend, divisor, remainder = phrase is Phrase.Remainder)
                    ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "शून्येन भागः न सम्भवति। (Division by zero.)")
            }
        }
        return success(result)
    }

    private fun success(value: SanskritValue) =
        ExecutionResult.Success(value.toDisplayText(), "pvm.value-phrase", typedValue = value)
}

/** A value phrase could not be worked out. */
internal class ValuePhraseException(val failure: ExecutionResult.Failure) : RuntimeException(failure.message)
