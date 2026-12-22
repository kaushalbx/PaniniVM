package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.matchesAffix
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAnyAffix
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.9: सन्यङ्गोः.
 * Performs root reduplication before the desiderative 'सन्' or frequentative 'यङ्' suffix.
 */
object SanyAngasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.9",
    text = "सन्यङ्गोः",
    hindiExplanation = "सन् तथा यङ् परे होने पर अनभ्यास अङ्ग का द्वित्व होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610009,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val pratyaya = context.terms.lastOrNull {
            it.kind == TermKind.PRATYAYA && it.matchesAnyAffix(SanadiAffix.SAN, SanadiAffix.YANG)
        } ?: context.droppedTerms.lastOrNull { it.upadesha == "यङ्" && it.droppedBySutra == "2.4.74" } ?: return false
        val hasAbhyasa = context.terms.any { it.id == "abhyasa" }
        // A vowel-initial root doubles its second syllable instead (6.1.2 अजादेर्द्वितीयस्य: ओचिखिषति).
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU } ?: return false
        return !hasAbhyasa && with(dev.panini.ashtadhyayi.adhyaya7.pada4.SaniMiMaGhuSutra) { !context.withoutAbhyasa() } && root.varnas.firstOrNull() is dev.panini.shiksha.Vyanjana
    }

    override fun apply(context: DerivationState): DerivationChange {
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU }
        if (rootIndex < 0) return DerivationChange(context, "No root found for reduplication.")
        val root = context.terms[rootIndex]

        // As in लिट् (6.1.8): the whole root is copied, and 7.4.59 ff. shape the abhyāsa.
        // Before णि the vowel counts as it was before vṛddhi (1.1.59 द्विर्वचनेऽचि): यियावयिषति (7.4.80), नुनावयिषति, चुच्यावयिषति.
        val listed = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.sourceVarnas }.orEmpty()
        val u = context.allEffectiveTerms.any { it.matchesAffix(SanadiAffix.NIC) } && listed.count { it is dev.panini.shiksha.Svara } == 1 &&
            listed.last() in setOf<dev.panini.shiksha.Varna>(dev.panini.shiksha.Svara.U, dev.panini.shiksha.Svara.UU) &&
            root.varnas.first { it is dev.panini.shiksha.Svara } in setOf<dev.panini.shiksha.Varna>(dev.panini.shiksha.Svara.AU, dev.panini.shiksha.Svara.AA)
        val abhyasaSurface = when {
            u -> (root.varnas.takeWhile { it !is dev.panini.shiksha.Svara } + dev.panini.shiksha.Svara.U).toDevanagari()
            else -> {
                // एकाचो द्वे प्रथमस्य (6.1.1): only the first syllable of a root of two: दिदरिद्रासति, जिजागीर्षति.
                val vowels = root.varnas.indices.filter { root.varnas[it] is dev.panini.shiksha.Svara }
                if (vowels.size > 1) root.varnas.take(vowels[1]).toDevanagari() else root.surface
            }
        }
        val abhyasaTerm = DerivationTerm(
            id = "abhyasa",
            surface = abhyasaSurface,
            kind = TermKind.DHATU,
            upadesha = root.upadesha,
            createdBySutra = sutra,
        )

        val newTerms = context.terms.take(rootIndex) + abhyasaTerm + context.terms.drop(rootIndex)
        return DerivationChange(
            state = context.copy(
                terms = newTerms,
                stage = maxOf(context.stage, DerivationStage.ANGAKARYA),
            ),
            explanation = "6.1.9 performs reduplication of ${root.surface} into abhyāsa $abhyasaSurface."
        )
    }
}
