package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDirgha
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.14 अत्वसन्तस्य चाधातोः: before सु that is not a सम्बुद्धि (सौ, from 6.4.13; असम्बुद्धौ, from 6.4.8), the
 * upadhā of an aṅga ending in अतु (डवतुँ, क्तवतुँ, मतुँप्, वतुँप्) or अस् is lengthened, if it is not a dhātu.
 * Kāśikā: भवान्, कृतवान्, गोमान्; सुपयाः, सुयशाः, सुस्रोताः; not पिण्डग्रः, चर्मवः (dhātu-final); not हे गोमन्, हे सुपयः.
 * The lengthening comes before नुम् (7.1.70), so the upadhā is still the vowel before the final त्/स्.
 * An अस् with no meaning counts too (परिभाषा 16). An अतु counts only where the derivation recorded its उक् it
 * (the same evidence 7.1.70 needs); a bare spelling such as गोमत् is not taken as proof.
 */
object AtvasantasyaCadhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.14",
    text = "अत्वसन्तस्य चाधातोः",
    hindiExplanation = "अतु-अन्त और अस्-अन्त अधातु अङ्ग की उपधा को दीर्घ होता है असम्बुद्धि सु परे।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640014,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1"),
), DerivationSutra {
    private val atuAffixes = setOf("डवतुँ", "क्तवतुँ", "मतुँप्", "वतुँप्")

    private fun DerivationTerm.hasRecordedAtu() = adeshaOrigins.any { origin ->
        origin.itMarkerProvenance.any { it.designatedText.startsWith("उ") }
    }

    private fun target(context: DerivationState): Int? {
        if ("6.4.1" !in context.activeAdhikaras || context.terms.size < 2) return null
        if (context.terms.any { it.kind == TermKind.DHATU }) return null
        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        if (stem.kind != TermKind.PRATIPADIKA || affix.sourceSupAffix != SupAffix.SU) return null
        // अधातोः: a root's own अस् stays short: पिण्डग्रः, चर्मवः, उखास्रत्.
        if (stem.sourceDhatuId != null && dev.panini.core.KrtAffix.KVIP.upadesha in stem.sourceSuffixUpadeshas) return null
        if (context.samjnas.any { it.targetId == affix.id && it.samjna == Samjna.SAMBUDDHI }) return null
        if (context.substitutions.any { it.targetId == stem.id && it.sutra == sutra }) return null
        // An avyaya loses its सु (2.4.82 अव्ययादाप्सुपः): भूयः, not *भूयाः.
        if (context.samjnas.any { it.targetId == stem.id && it.samjna == Samjna.AVYAYA }) return null
        // वसु (विद्वस्) is उगित्: 7.1.70 gives नुम् and 6.4.10 the lengthening (विद्वान्).
        if (stem.upadesha == "विद्वस्" || stem.compoundHeadUpadesha == "विद्वस्" ||
            (stem.varnas.lastOrNull() == Vyanjana.SA && (stem.hasRecordedAtu() || stem.sourceSuffixUpadeshas.any { "ुँ" in it }))) return null
        // नुम् may already stand before the final त् (गोमन्त्); the upadhā is then the अ before it.
        val v = if (stem.varnas.size >= 3 && stem.varnas[stem.varnas.size - 2] == Vyanjana.NA && stem.varnas.last() == Vyanjana.TA)
            stem.varnas.take(stem.varnas.size - 2) + Vyanjana.TA else stem.varnas
        if (v.size < 2 || v[v.size - 2] != Svara.A) return null
        val isAs = v.last() == Vyanjana.SA
        val isAtu = v.last() == Vyanjana.TA &&
            (stem.hasRecordedAtu() || stem.sourceSuffixUpadeshas.any { it in atuAffixes } ||
                context.terms.dropLast(1).any { it.upadesha in atuAffixes })
        return if (isAs || isAtu) v.size - 2 else null
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(target(context))
        val stem = context.terms[context.terms.size - 2]
        return DerivationChange(
            state = context.replaceTermVarna(stem.id, index, listOf((stem.varnas[index] as Svara).toDirgha()), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "6.4.14: lengthened the upadhā of the अतु/अस्-final aṅga ${stem.surface} before सु.",
        )
    }
}
