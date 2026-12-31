package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya7.pada3.listedRootEndsIn
import dev.panini.ashtadhyayi.adhyaya7.pada3.ArtihriPukSutra
import dev.panini.core.ItMarker
import dev.panini.core.Lakara
import dev.panini.core.SanadiAffix
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.isAshirling
import dev.panini.derivation.matchesAffix
import dev.panini.derivation.term
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/** 6.1.45: आदेच उपदेशेऽशिति, limited here to ṇic, so गै becomes गा and then takes पुक्. */
object AdecaUpadeshaNicSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.45",
    text = "आदेच उपदेशेऽशिति",
    hindiExplanation = "उपदेश में एच्-अन्त धातु को अशित् प्रत्यय परे आ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610045,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private val ecFinals = setOf(Svara.E, Svara.AI, Svara.O)
    /** "In upadeśa": the root as listed must end in एच्, not a form reached by vṛddhi or guṇa. */
    private fun eligible(term: DerivationTerm, lit: Boolean) = term.kind == TermKind.DHATU && term.id != "abhyasa" && term.varnas.lastOrNull() in ecFinals &&
        // 7.4.9 दयतेर्दिगि लिटि replaces देङ् whole.
        !(lit && term.sourceDhatuId == "01.1117") &&
        listedRootEndsIn(term, ecFinals)
    /** अशिति: the next affix has had its it-letters found, and श् is not among them. */
    private fun followedByAshit(context: DerivationState, root: DerivationTerm): Boolean {
        // अशिति is the sphere of the affix, not its presence: before लिट् the आ comes first and the root is doubled with it
        // (जग्लौ, दध्यौ, ततौ). 6.1.46 न व्यो लिटि excepts व्येञ्.
        if (context.effectiveContext.rupa.lakara == Lakara.LIT && context.terms.none { it.id == "abhyasa" })
            return !dev.panini.ashtadhyayi.adhyaya6.pada1.NaVyoLitiSutra.forbids(context)
        // Once doubled, an एच् before लिट् is one that guṇa made (जुहोथ from ह्वे), or the ए of व्ये.
        if (context.effectiveContext.rupa.lakara == Lakara.LIT) return false
        // त्राध्वम्: with शप् gone by 2.4.73 no śit affix follows (1.1.63), and the ending is not one.
        if (context.appliedSutras.any { it == "2.4.73" || it == "2.4.76" } && context.terms.none { it.upadesha == "शप्" }) return true
        val next = context.terms.dropWhile { it !== root }.drop(1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        if (next.matchesAffix(SanadiAffix.NIC)) return true
        // मयते: in a sārvadhātuka lakāra the śit vikaraṇa will stand between root and ending, so wait for it.
        if (context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT,
                Lakara.LANG, Lakara.LING) && !context.effectiveContext.isAshirling &&
            (next.upadesha in setOf("लट्", "लोट्", "लङ्", "लिङ्") || TingAffix.entries.any(next::hasCurrentAffix))) return false
        return !next.itProcessingPending && !next.hasEffectiveMarker(ItMarker.SH)
    }

    override fun matches(context: DerivationState): Boolean =
        // The ए of 6.4.67–68 (गेयात्) is not the upadeśa एच्.
        context.appliedSutras.none { it == "6.4.67" || it == "6.4.68" || it == "6.4.65" || it == "6.1.34" /* होति of ह्वे */ } &&
        context.terms.any { eligible(it, context.bareLit()) && followedByAshit(context, it) }

    /** लिट् right after the root, not after णिच् or यङ् (दापयाञ्चक्रे, देदीयाञ्चक्रे). */
    private fun DerivationState.bareLit() = effectiveContext.rupa.lakara == Lakara.LIT && effectiveContext.requestedSanadi.isEmpty()

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { eligible(it, context.bareLit()) && followedByAshit(context, it) }
        val replaced = context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra)
        // विनिमाय, ध्यातः: before any other aśit affix only the vowel changes.
        if (context.terms.none { it.matchesAffix(SanadiAffix.NIC) }) return DerivationChange(replaced,
            "6.1.45 replaces the final एच् of ${root.surface} with आ before an aśit affix.")
        val needsYuk = root.upadesha in setOf("ह्वेञ्", "ह्वे", "व्येञ्", "व्ये", "वेञ्", "वे", "शो", "छो", "षो", "सो", "पै", "शै", "षै")
        if (needsYuk) return DerivationChange(replaced, "6.1.45 replaces the final एच् of ${root.surface} with आ before ṇic.")
        // Replacing the vowel also rewrites the term's upadeśa, so पुक् (7.3.36) is attached here for this root.
        val puk = DerivationTerm(id = "${root.id}-puk", surface = "पुँक्", upadesha = "पुँक्",
            kind = TermKind.AGAMA, createdBySutra = ArtihriPukSutra.sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = root.id)
        return DerivationChange(replaced.addTerm(puk), "6.1.45 replaces the final एच् of ${root.surface} with आ before ṇic, and पुक् follows.")
    }
}
