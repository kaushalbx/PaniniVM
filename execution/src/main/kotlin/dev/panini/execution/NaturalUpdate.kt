package dev.panini.execution

import dev.panini.core.Lakara
import dev.panini.core.Purusha
import dev.panini.core.SanadiAffix
import dev.panini.core.SupAffix
import dev.panini.core.Upasarga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.DhatuPrakriti
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SankhyaPada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SupBearingPada
import dev.panini.vyakaranam.ast.SupPratyaya
import dev.panini.vyakaranam.ast.TingPratyaya
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.execution.binding.referenceKey

/**
 * Giving a name its value without saying that it is placed anywhere:
 * अङ्कः पञ्च भवतु, "let अङ्क be five" (लोट् 3.3.162); अङ्कम् एकेन वर्धय, "increase it by one"; अङ्कात् एकम् अपनय, "take one
 * from it" (1.4.24 ध्रुवमपायेऽपादानम्). Each does what अङ्के … स्थापय does. In the passive the verb expresses the object, which then
 * stands in the nominative (3.4.69, 2.3.46): अङ्कः एकेन वर्ध्यताम्, अङ्कात् एकम् अपनीयताम्.
 */
object NaturalUpdate {
    /** The names whose value [node] changes without a plain placing: by भवतु, वर्धय or अपनय, or by a change inside what they hold. */
    fun changedNames(node: Invocation, procedures: Set<String> = emptySet()): Set<String> = listOfNotNull(
        placing(node)?.vakya?.padas?.filterIsInstance<SubantaPada>()?.firstOrNull { it.sup.affixCandidates == listOf(SupAffix.NGI) },
        NestedData.change(node, procedures)?.path?.owner, NestedData.placing(node, procedures)?.path?.owner,
        NestedData.placings(node, procedures)?.first,
    ).map { it.pratipadika.referenceKey() }.toSet()

    /** The same change as a placing, or null when [node] makes none. */
    fun placing(node: Invocation): Invocation? {
        val sentence = dev.panini.execution.binding.StatedMeans.unsaid(node).vakya as? AkhyataVakya ?: return null
        val verb = sentence.tinganta
        val words = sentence.padas.filterNot { it === verb }
        val nominals = words.map { it as? SupBearingPada ?: return null }
        if (nominals.size != 2) return null
        val padas = being(verb, nominals) ?: changing(verb, nominals) ?: return null
        return node.copy(vakya = sentence.copy(padas = padas, tinganta = padas.last() as TingantaPada))
    }

    private fun being(verb: TingantaPada, nominals: List<SupBearingPada>): List<Pada>? {
        if (verb.lakara != Lakara.LOT || verb.ting.affix?.purusha != Purusha.PRATHAMA || verb.upasargas.isNotEmpty() ||
            verb.dhatu.sanadiPratyayas.isNotEmpty() || verb.isKarmani ||
            verb.canonicalDhatuIdentity() !in setOf(CanonicalDhatuIdentity.BHU, CanonicalDhatuIdentity.AS)) return null
        if (nominals.any { !it.sup.supports(Vibhakti.PRATHAMA) || stem(it) in comparisons }) return null
        // उद्देश्य before विधेय: the first is what is named. A numeral is never a name, so beside one the order is free.
        val name = nominals.firstOrNull { isName(it) } as? SubantaPada ?: return null
        val value = nominals.single { it !== name }
        return listOf(value.inCase(Vibhakti.DVITIYA) ?: return null, name.place(), placingVerb(verb))
    }

    private fun changing(verb: TingantaPada, nominals: List<SupBearingPada>): List<Pada>? {
        if (!verb.lakara.commands) return null
        val root = verb.dhatu.mulaDhatu
        val grows = growsBy(verb)
        val takes = root in setOf("नी", "णीञ्") && verb.dhatu.sanadiAffixes.isEmpty() && verb.upasargaIdentities == listOf(Upasarga.APA)
        if (!grows && !takes) return null
        val objectCase = if (verb.isKarmani) Vibhakti.PRATHAMA else Vibhakti.DVITIYA
        val (nameCase, byCase) = if (grows) objectCase to Vibhakti.TRTIYA else Vibhakti.PANCHAMI to objectCase
        val name = nominals.singleOrNull { isName(it) && it.sup.supports(nameCase) } as? SubantaPada ?: return null
        val by = nominals.single { it !== name }.takeIf { it.sup.supports(byCase) } ?: return null
        val head = if (grows) "योग" else ValuePhrases.DIFFERENCE
        return listOf(name.inCase(Vibhakti.SASTHI) ?: return null, by.inCase(Vibhakti.SASTHI) ?: return null, AvyayaPada("च", "च"),
            SubantaPada("$head + अम्", MulaPratipadika(head, head), SupPratyaya("अम्", "अम्")), name.place(), placingVerb(verb))
    }

    /** Whether [verb] is वर्धय, whose instrumental says by how much; it is a means, also where its operation declares no such slot. */
    internal fun growsBy(verb: TingantaPada): Boolean = verb.dhatu.mulaDhatu in setOf("वृध्", "वृधुँ") &&
        verb.dhatu.sanadiAffixes == listOf(SanadiAffix.NIC) && verb.upasargas.isEmpty()

    private val comparisons = setOf("सम", "न्यून", "अधिक")

    private fun stem(pada: Pada): String? = ((pada as? SubantaPada)?.pratipadika as? MulaPratipadika)?.text

    private fun isName(pada: Pada): Boolean = pada is SubantaPada &&
        runCatching { dev.panini.execution.binding.NumeralPadaBinder.resolveSemanticValue(pada) }.getOrNull() == null &&
        nominalTruthValue(pada.pratipadika) == null && !dev.panini.execution.binding.PhalaReference.isReference(pada)

    private fun SubantaPada.place() = copy(sourceText = "${pratipadika.sourceText} + ङि", sup = SupPratyaya("ङि", "ङि")).inheritLocation(this)

    /** The word in [case], keeping its number. */
    private fun SupBearingPada.inCase(case: Vibhakti): SupBearingPada? {
        val vacana = sup.affixCandidates.map { it.vacana }.distinct().singleOrNull() ?: Vacana.EKAVACANA
        val text = SupAffix.entries.first { it.vibhakti == case && it.vacana == vacana }.upadesha
        val changed = SupPratyaya(text, text)
        return when (this) {
            is SubantaPada -> copy(sourceText = "${pratipadika.sourceText} + $text", sup = changed).inheritLocation(this)
            is SankhyaPada -> copy(sourceText = stems.joinToString(" + ") + " + $text", sup = changed).locatedAt(sourceSpan)
            else -> null
        }
    }

    private fun placingVerb(verb: TingantaPada) = TingantaPada("स्था + णिच् + लोट् + सिप्", emptyList(),
        DhatuPrakriti("स्था + णिच्", "स्था", listOf("णिच्")), Lakara.LOT, TingPratyaya("सिप्", "सिप्")).inheritLocation(verb)
}
