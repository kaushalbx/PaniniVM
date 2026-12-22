package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.44 स्वरतिसूतिसूयतिधूञूदितो वा: after स्वृ, सू (अदादि and दिवादि), धूञ् and the ऊदित् roots a valādi ārdhadhātuka takes इट्
 * optionally: स्वरिता or स्वर्ता, सविता or सोता, गोपिता or गोप्ता (Kāśikā). The इट् branch comes first; the other leaves the root aniṭ.
 * Modelled before तास्, स्य, सिच् and सीयुट् and the kṛt तुमुन्, तृच्, तव्यत्; in लिट् 7.2.13 settles the इट्, and before kit affixes 7.2.11 and 7.2.15 deny it.
 * 7.2.45 reads the same place for the रधादि roots.
 */
object SvaratisutisuyatiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.44",
    text = "स्वरतिसूतिसूयतिधूञूदितो वा",
    hindiExplanation = "स्वृ, सू, धूञ् तथा ऊदित् धातुओं से परे वलादि आर्धधातुक को विकल्प से इट् होता है: स्वरिता, स्वर्ता; विगाहिता, विगाढा।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720044,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
    stage = SutraStage.IT_PROCESSING,
), DerivationSutra {
    private val named = setOf("स्वृ", "षूङ्", "धूञ्")

    private fun governs(root: DerivationTerm): Boolean {
        val upadesha = root.listedRoot()?.upadesha ?: return false
        return root.itStatus == ItStatus.VET && !radhadiRoot(root) &&
            (upadesha in named || (if (upadesha.endsWith("ष्")) upadesha.dropLast(2) else upadesha).endsWith("ूँ"))
    }

    /** The तास्, स्य or kṛt affix right after the root, where 7.2.44 or 7.2.45 gives its option. */
    internal fun valadiIndex(context: DerivationState): Int? {
        if (context.allEffectiveTerms.any { it.id == "it-agama" } || context.vrdadiAnit()) return null
        // The सन् itself is such an affix, right after the root: जुगुपिषति, जुगोपिषति, जुगुप्सति; the later ones follow the सन् stem.
        val san = context.terms.indexOfFirst { it.upadesha == "सन्" && it.kind == TermKind.PRATYAYA }
        if (san > 0) return san.takeIf { !context.terms[it].itProcessingPending && context.terms[it - 1].kind == TermKind.DHATU && context.terms[it - 1].id != "abhyasa" && context.terms.none { t -> t.id == "abhyasa" } &&
            context.terms[it - 1].listedRoot()?.upadesha !in SmipungRanjvashamSaniSutra.roots && context.terms[it - 1].listedRoot()?.upadesha != "गुहूँ" && // 7.2.12: जुघुक्षति
            // 7.2.12 withholds the इट् of सन् after an उक् vowel; that 7.2.49 names स्वृ apart shows it stands above this rule: सुसूषते, दुधूषति.
            context.terms[it - 1].varnas.last() is Vyanjana && !SanivantardhaSutra.governs(context.terms[it - 1]) }
        if (context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" } + 1
        if (index > 0 && context.effectiveContext.isAshirling && context.terms.getOrNull(index)?.let { it.id == "siyut" && !it.itProcessingPending && it.varnas.firstOrNull() == Vyanjana.SA } == true) return index
        val affix = context.terms.getOrNull(index)?.takeIf { index > 0 && it.kind == TermKind.PRATYAYA } ?: return null
        val future = context.effectiveContext.rupa.lakara in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG) && affix.upadesha in setOf("तासि", "स्य", "लुट्", "लृट्", "लृङ्")
        // सिच् and the सीयुट् of āśīrliṅ are valādi too: अगोपीत्, अगौप्सीत्; त्रपिषीष्ट, त्रप्सीष्ट. The roots of 7.2.72 have their own इट् before a parasmaipada सिच्.
        val sic = affix.upadesha == "सिँच्" && affix.varnas.isNotEmpty() && !StusudhunbhyahParasmaipadesuSutra.governs(context) && !AnjehSiciSutra.governs(context)
        return index.takeIf { sic || future || affix.matchesAnyAffix(KrtAffix.TUMUN, KrtAffix.TRC, KrtAffix.TAVYAT, KrtAffix.KTVA) }
    }

    private fun index(context: DerivationState) = valadiIndex(context)?.takeIf { governs(context.terms[it - 1]) }

    override val hasAlternatives = true

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) = applyAll(context).first()

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val index = requireNotNull(index(state))
        return listOf(
            DerivationChange(state.insertKvasuIt(index, sutra), "7.2.44 gives the affix its optional इट्."),
            DerivationChange(state.replaceTerm(state.terms[index - 1].id, state.terms[index - 1].copy(itStatus = ItStatus.ANIT)),
                "7.2.44: the affix stays without इट्."))
    }
}
