package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.85 जाग्रोऽविचिण्णल्ङित्सु: जागृ takes guṇa before every affix but वि, चिण्, णल् and a ṅit one, so even before a kit: जागरितः.
 * Here it governs the लिट् endings (जजागरतुः); for the niṣṭhā and क्त्वा 7.3.84 reads the same exception.
 */
object JagroAvicinnalngitsuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.85",
    text = "जाग्रोऽविचिण्णल्ङित्सु",
    hindiExplanation = "वि, चिण्, णल् और ङित् से भिन्न प्रत्यय परे रहते जागृ को गुण होता है: जजागरतुः, जागरितः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730085,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        // जागर्यात्: the kit यासुट् of āśīrliṅ is no exception either.
        dev.panini.ashtadhyayi.adhyaya7.pada4.rootBeforeKitYasut(context)?.takeIf { it.sourceDhatuId == "02.0067" && it.varnas.lastOrNull() == Svara.R }?.let { return it }
        // Before णि: जागरयति.
        // जागरक, जागर, जागर्य, जागरम्: guṇa in the place of vṛddhi.
        if (sutra !in context.appliedSutras) context.terms.zipWithNext().firstOrNull { (root, affix) -> root.sourceDhatuId == "02.0067" && root.varnas.lastOrNull() == Svara.R &&
            affix.matchesAnyAffix(dev.panini.core.KrtAffix.NVUL, dev.panini.core.KrtAffix.GHAN, dev.panini.core.KrtAffix.NYAT, dev.panini.core.KrtAffix.NAMUL) }?.let { return it.first }
        val nic = context.terms.indexOfFirst { it.matchesAffix(dev.panini.core.SanadiAffix.NIC) && !it.itProcessingPending }
        if (nic > 0 && sutra !in context.appliedSutras) context.terms[nic - 1].takeIf { it.sourceDhatuId == "02.0067" && it.varnas.lastOrNull() == Svara.R }?.let { return it }
        if (sutra in context.appliedSutras || context.appliedSutras.none { it in setOf("3.4.79", "3.4.80", "3.4.81", "3.4.82") }) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.listedRoot()?.upadesha != "जागृ" || root.varnas.lastOrNull() != Svara.R) return null
        val affix = context.terms.last()
        return root.takeIf { affix.kind == TermKind.PRATYAYA && !affix.itProcessingPending && affix.upadesha != "णल्" }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.A, Vyanjana.RA), sutra), "7.3.85 gives जागृ guṇa.")
    }
}
