package dev.panini.execution

import dev.panini.core.SanadiAffix
import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.PhalaReference
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SankhyaPuranaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SupBearingPada
import dev.panini.vyakaranam.ast.SupPratyaya
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.withPadas

/**
 * गृहकोशस्य रामस्य अर्घे नव स्थापय: a chain of genitives, each owning the next (षष्ठी शेषे 2.3.50), leads to a place inside a value.
 * Each owner on the way is taken out, the innermost is changed, and each is placed back in the one before it, so the sentence
 * gives the whole outer value. With a verb that changes a name (वर्धय, अपनय, भवतु) the name itself is given that new value.
 */
internal object NestedData {
    /** One genitive after the owner: the key or position it names, and how many words name it. */
    class Step(val key: ValuePhrases.Source, val pada: SupBearingPada, val sup: SupPratyaya, val length: Int)

    class Path(val indices: IntRange, val owner: SubantaPada, val steps: List<Step>)

    /** Words that name something of their own beside a genitive, never a key. */
    private val heads = setOf("योग", "घात", "शेष", "लब्धि", "भिन्न", "सदस्य", "अक्षर", "मात्रा", "भाग", "अंश", "अन्तिम", ValuePhrases.DIFFERENCE)

    fun isGenitive(pada: Pada?): Boolean = (pada as? SupBearingPada)?.sup?.affixCandidates?.contains(SupAffix.NGAS) == true

    /** The name of a value that may hold keys: an underived noun, not a numeral. */
    fun isOwner(pada: Pada?): Boolean = pada is SubantaPada && isGenitive(pada) && plain(pada)

    fun isKey(pada: Pada?, procedures: Set<String>): Boolean = pada is SubantaPada && plain(pada) && !PhalaReference.isReference(pada) &&
        pada.pratipadika.referenceKey().let { it !in heads && !it.startsWith("__pvm") && !it.endsWith("-गुण") && it !in procedures && !AskedValue.isCase(it) &&
            !AskedValue.isWeight(it) } && PuranaPratyayaResolver.ordinalValue(pada) == null

    private fun plain(pada: SubantaPada): Boolean = when (val stem = pada.pratipadika) {
        is MulaPratipadika -> stem.vikaras.isEmpty()
        is dev.panini.vyakaranam.ast.SamasaPratipadika -> stem.vikaras.isEmpty()
        else -> false
    } && runCatching { dev.panini.execution.binding.NumeralPadaBinder.resolveSemanticValue(pada) }.getOrNull() == null

    private fun step(padas: List<Pada>, at: Int, procedures: Set<String>, last: Boolean): Step? {
        val pada = padas.getOrNull(at) as? SupBearingPada ?: return null
        val ordinal = PuranaPratyayaResolver.ordinalValue(pada)
        if (ordinal != null) {
            val key = ValuePhrases.Source.Literal(SanskritValue.Sankhya(ordinal, renderSankhyaResult(ordinal) ?: ordinal.toString()))
            val head = padas.getOrNull(at + 1) as? SubantaPada
            if (head != null && head.pratipadika.referenceKey() == "सदस्य" && head.sup.text == pada.sup.text) return Step(key, pada, pada.sup, 2)
            // द्वितीये … स्थापय: a place needs no noun.
            return if (last) Step(key, pada, pada.sup, 1) else null
        }
        return if (isKey(pada, procedures)) Step(ValuePhrases.Source.Name((pada as SubantaPada).pratipadika.referenceKey()), pada, pada.sup, 1) else null
    }

    /** The owner at [start] and every step after it, ending at the first that is not genitive. */
    private fun path(padas: List<Pada>, start: Int, procedures: Set<String>): Path? {
        val owner = padas[start] as? SubantaPada ?: return null
        if (!isOwner(owner) || start > 0 && isGenitive(padas[start - 1])) return null
        val steps = mutableListOf<Step>()
        var at = start + 1
        while (true) {
            val genitive = isGenitive(padas.getOrNull(at))
            val step = step(padas, at, procedures, last = !genitive) ?: return null
            steps += step
            at += step.length
            if (!genitive) return Path(start until at, owner, steps)
        }
    }

    class Placing(val path: Path, val rest: List<Pada>)

    /** … रामस्य अर्घे नव स्थापय, with an owner within an owner; one level is the plain placing of a list or kośa. */
    fun placing(invocation: Invocation, procedures: Set<String>): Placing? {
        val padas = invocation.vakya.padas
        val verb = padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return null
        if (verb.canonicalDhatuIdentity() != CanonicalDhatuIdentity.STHA || verb.dhatu.sanadiAffixes != listOf(SanadiAffix.NIC) ||
            verb.upasargas.isNotEmpty()) return null
        val path = padas.indices.firstNotNullOfOrNull { start -> path(padas, start, procedures)?.takeIf {
            it.steps.size > 1 && it.steps.last().sup.affixCandidates == listOf(SupAffix.NGI) } } ?: return null
        val rest = padas.filterIndexed { at, pada -> at !in path.indices && pada !== verb }
        return Placing(path, rest).takeIf { rest.isNotEmpty() }
    }

    /**
     * कोशस्य लाभे त्रीणि व्यये एकं च स्थापय: one owner, and one verb over several places and what goes in them. The sentence gives the
     * owner with all of them placed, as with one.
     */
    fun placings(invocation: Invocation, procedures: Set<String>): Pair<SubantaPada, List<Pair<Step, Pada>>>? {
        val padas = invocation.vakya.padas
        val verb = padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return null
        if (verb.canonicalDhatuIdentity() != CanonicalDhatuIdentity.STHA || verb.dhatu.sanadiAffixes != listOf(SanadiAffix.NIC) ||
            verb.upasargas.isNotEmpty()) return null
        val written = padas.filter { it !== verb }
        // The parser keeps च either as a word of its own or with the words it joins.
        val joined = written.lastOrNull() as? dev.panini.vyakaranam.ast.SamuccitaSubanta
        if (joined == null && (written.lastOrNull() as? dev.panini.vyakaranam.ast.AvyayaPada)?.form != "च") return null
        val words = written.dropLast(1) + joined?.members.orEmpty()
        val owner = words.first() as? SubantaPada ?: return null
        val rest = words.drop(1)
        if (!isOwner(owner) || rest.size < 4 || rest.size % 2 != 0) return null
        return owner to rest.chunked(2).map { pair ->
            val at = pair.indexOfFirst { (it as? SupBearingPada)?.sup?.affixCandidates == listOf(SupAffix.NGI) }
            if (at < 0 || !isAccusative(pair[1 - at])) return null
            (step(pair, at, procedures, last = true)?.takeIf { it.length == 1 } ?: return null) to pair[1 - at]
        }
    }

    /**
     * आम्रात् अर्घं निर्हर: the kośa is what the key is taken out of (1.4.24 ध्रुवमपायेऽपादानम्). गृहकोशस्य रामात् अर्घं निर्हर: it stands inside
     * another, at the end of [Removal.path]. सूच्याः फलं निर्हर, सूच्याः त्रीन् निर्हर: a list is what a member is taken out of.
     */
    class Removal(val owner: SubantaPada, val path: Path?, val keys: List<Pada>)

    fun removal(invocation: Invocation, procedures: Set<String>): Removal? {
        val padas = invocation.vakya.padas
        val verb = padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return null
        if (verb.canonicalDhatuIdentity() != CanonicalDhatuIdentity.HR || verb.dhatu.sanadiAffixes.isNotEmpty() || !verb.lakara.commands ||
            verb.upasargas != listOf("निस्")) return null
        val words = padas.filter { it !== verb && (it as? dev.panini.vyakaranam.ast.AvyayaPada)?.form != "च" }
            .flatMap { (it as? dev.panini.vyakaranam.ast.SamuccitaSubanta)?.members ?: listOf(it) }
        val path = words.indices.firstNotNullOfOrNull { start -> path(words, start, procedures)?.takeIf { it.steps.last().sup.affixCandidates == listOf(SupAffix.NGASI) } }
        if (path != null) {
            val taken = words.filterIndexed { at, _ -> at !in path.indices }
            if (taken.isEmpty() || taken.any { !isKey(it, procedures) || !isAccusative(it) }) return null
            return Removal(path.owner, path, taken)
        }
        val from = words.singleOrNull { (it as? SupBearingPada)?.sup?.affixCandidates == listOf(SupAffix.NGASI) } as? SubantaPada ?: return null
        val keys = words.filter { it !== from }
        if (!plain(from) || keys.isEmpty() || keys.any { !(isKey(it, procedures) || isCardinal(it)) || !isAccusative(it) }) return null
        return Removal(from, null, keys)
    }

    private fun isCardinal(pada: Pada): Boolean =
        runCatching { dev.panini.execution.binding.NumeralPadaBinder.resolveSemanticValue(pada) }.getOrNull() is dev.panini.execution.SanskritValue.Sankhya

    private const val PLACE = "__pvm_place"

    class Change(val path: Path, val sentence: Invocation, /** The words of the new value; [PLACE] among them is the old one. */ val value: List<Pada>)

    /** आम्रस्य अर्घम् एकेन वर्धय, आम्रस्य अर्घः नव भवतु: the change [NaturalUpdate] makes of a name, made of a place inside one. */
    fun change(invocation: Invocation, procedures: Set<String>): Change? {
        val padas = invocation.vakya.padas
        if (padas.none(::isGenitive)) return null
        val path = padas.indices.firstNotNullOfOrNull { path(padas, it, procedures) } ?: return null
        val sup = path.steps.last().sup
        val place = SubantaPada("$PLACE + ${sup.text}", MulaPratipadika(PLACE, PLACE), sup)
        val words = padas.mapIndexedNotNull { at, pada -> if (at == path.indices.last) place else pada.takeIf { at !in path.indices } }
        val sentence = NaturalUpdate.placing(invocation.withPadas(words)) ?: return null
        val placed = sentence.vakya.padas.dropLast(1)
        // एकः आम्रस्य अर्घः भवतु could name either; the place is what is changed.
        if (!isPlace(placed.last()) ) return null
        return Change(path, sentence, placed.dropLast(1))
    }

    fun isPlace(pada: Pada): Boolean = (pada as? SubantaPada)?.pratipadika?.referenceKey() == PLACE

    fun rename(pada: Pada, name: String): Pada = if (pada is SubantaPada && isPlace(pada))
        pada.copy(sourceText = "$name + ${pada.sup.text}", pratipadika = MulaPratipadika(name, name)) else pada

    /** [pada] in the locative singular, as the place of a placing. */
    fun inPlace(pada: Pada): Pada {
        val locative = SupPratyaya("ङि", "ङि")
        return when (pada) {
            is SubantaPada -> pada.copy(sourceText = "${pada.pratipadika.sourceText} + ङि", sup = locative)
            is SankhyaPuranaPada -> pada.copy(sourceText = pada.stems.joinToString(" + ") + " + ङि", sup = locative)
            else -> pada
        }
    }

    fun isAccusative(pada: Pada?): Boolean = (pada as? SupBearingPada)?.sup?.supports(Vibhakti.DVITIYA) == true
}
