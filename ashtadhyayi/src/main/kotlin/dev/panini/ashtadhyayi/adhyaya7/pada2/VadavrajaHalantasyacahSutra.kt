package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.adhyaya6.pada1.SrjidrsorJhalyAmAkitiSutra
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

private val vowels: Set<Varna> = Svara.entries.toSet()

/**
 * 7.2.3 वदव्रजहलन्तस्याचः: the vowel of वद्, व्रज् and of a हल्-final aṅga takes vṛddhi before parasmaipada सिच्:
 * अवादीत्, अव्राजीत्, अपाक्षीत्, अभैत्सीत्. 7.2.4 नेटि withholds it from a हलन्त aṅga before इट्-सिच् (अदेवीत्),
 * but not from वद् and व्रज्, which are named.
 */
object VadavrajaHalantasyacahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.3",
    text = "वदव्रजहलन्तस्याचः",
    hindiExplanation = "वद्, व्रज् और हलन्त अङ्ग के अच् को परस्मैपद सिच् परे वृद्धि होती है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720003,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun vowelIndex(context: DerivationState): Int? {
        val locus = sicLocus(context) ?: return null
        if (alreadyVrddhi(context, locus.dhatu)) return null
        val v = locus.dhatu.varnas
        if (v.lastOrNull() !is Vyanjana) return null
        val named = rootUpadesha(locus.dhatu) in setOf("वदँ", "व्रजँ")
        if (!named && NetiSutra.forbids(locus.dhatu, locus.withIt)) return null
        return v.indexOfLast { it in vowels }.takeIf { it >= 0 && vrddhiOf(v[it]) != null }
    }

    override fun matches(context: DerivationState) = 
        // 6.1.58 gives सृज् and दृश् their अम् first: अद्राक्षीत्.
        context.terms.none { it.kind == TermKind.DHATU &&
            SrjidrsorJhalyAmAkitiSutra.governs(it) } && vowelIndex(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, requireNotNull(vowelIndex(context)), sutra,
            "7.2.3 gives vṛddhi to the vowel of the हलन्त aṅga (or वद्/व्रज्) before parasmaipada सिच्.")
    }
}
