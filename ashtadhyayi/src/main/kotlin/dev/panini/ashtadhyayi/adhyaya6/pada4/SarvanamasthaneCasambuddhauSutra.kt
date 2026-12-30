package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.hasSarvanamasthanaSupIdentity
import dev.panini.derivation.TermKind
import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.isHrasva
import dev.panini.shiksha.toDirgha
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.8: sarvanāmasthāne cāsambuddhau.
 */
object SarvanamasthaneCasambuddhauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.8",
    text = "सर्वनामस्थाने चासम्बुद्धौ",
    hindiExplanation = "नकारान्त अङ्ग की उपधा को दीर्घ होता है सर्वनामस्थान परे होने पर (सम्बुद्धि को छोड़कर)।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640008,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    nimittaScope = NimittaScope.BOTH,
    dependencies = setOf("6.4.1"),
    blocks = setOf("1.4.14"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = "6.4.9" !in context.appliedSutras && lengthens(context)

    internal fun lengthens(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        // असम्बुद्धौ: never before a सम्बुद्धि (2.3.49).
        if (context.samjnas.any { it.targetId == affix.id && it.samjna == dev.panini.shiksha.Samjna.SAMBUDDHI }) return false

        // The neuter dual has already received śī by 7.1.19.  It yields forms
        // such as karman + auṭ -> karmaṇī, not *karmāṇī.  The plural śi
        // remains eligible (phala -> phalāni).
        if (context.effectiveContext.rupa.linga == Linga.NAPUMSAKA &&
            context.effectiveContext.rupa.vacana == Vacana.DVIVACANA &&
            affix.upadesha == "शी"
        ) return false

        // 1. Stem must end in consonant 'न्', or have received a 'num' augment substitution (7.1.70-73), or carry 'num'/'nuṭ' terms
        val isNStemOrNum = stem.varnas.lastOrNull() == Vyanjana.NA ||
            context.appliedSutras.any { it in setOf("7.1.70", "7.1.71", "7.1.72", "7.1.73") } ||
            context.terms.any { it.upadesha == "नुट्" || it.upadesha == "नुम्" }
        if (!isNStemOrNum) return false
        // नोपधायाः (6.4.7): the न् must be the aṅga's penultimate; after नुम् a final consonant other than न्
        // (गोमन्त्) leaves no न्-upadhā here (गोमन्तौ, not *गोमान्तौ).
        stem.varnas.lastOrNull()?.let { if (it is Vyanjana && it != Vyanjana.NA) return false }

        // 6.4.12 इन्हन्पूषार्यम्णां शौ, 6.4.13 सौ च (niyamas): for an इन्-, हन्-, पूषन्- or अर्यमन्-final stem the
        // lengthening comes only before शि or सु (दण्डीनि, दण्डी, वृत्रहा; but दण्डिनौ, वृत्रहणौ).
        if (InhanpushaaryamnamShauSutra.names(stem) && !InhanpushaaryamnamShauSutra.lets(affix) && !SauCaSutra.lets(affix)) return false

        // पथिन् and the like have अ for their इ first (7.1.86): पन्थानौ.
        if (stem.upadesha in dev.panini.ashtadhyayi.adhyaya7.pada1.pathyadi && stem.varnas.takeLast(2) == listOf(Svara.I, Vyanjana.NA)) return false
        // 6.4.127 gives अर्वन् a त् before every ending but सु: अर्वन्तौ.
        if (stem.upadesha == "अर्वन्" && affix.sourceSupAffix != dev.panini.core.SupAffix.SU) return false

        // 2. Affix must be Sarvanāmasthāna
        val isSarvanamasthana = (affix.kind == TermKind.PRATYAYA && affix.upadesha == "शि") ||
            affix.hasSarvanamasthanaSupIdentity()

        // 3. The upadhā may be an explicit vowel or a consonant carrying an
        // inherent a (फलन्/फलन).
        val upadha = stem.varnas.filterIsInstance<Svara>().lastOrNull() ?: return false
        return isSarvanamasthana && upadha.isHrasva
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val index = stem.varnas.indexOfLast { it is Svara }
        val source = stem.varnas[index] as Svara
        val replacement = source.toDirgha()

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, index, listOf(replacement), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "6.4.8: Lengthened the penultimate vowel of the 'n'-ending stem before Sarvanāmasthāna."
        )
    }
}

/** The stems 6.4.12 names: इन्-final, and हन्, पूषन्, अर्यमन् (also at the end of a compound: बहुवृत्रहन्). */
internal fun isInHanPushanAryaman(stem: dev.panini.derivation.DerivationTerm): Boolean {
    val v = stem.varnas
    if (v.size >= 2 && v.last() == Vyanjana.NA && v[v.size - 2] == Svara.I) return true
    val text = stem.upadesha
    return listOf("हन्", "पूषन्", "अर्यमन्").any { text.endsWith(it) }
}
