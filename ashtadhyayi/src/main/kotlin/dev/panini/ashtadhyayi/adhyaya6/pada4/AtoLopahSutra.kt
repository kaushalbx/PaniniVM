package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.isAshirling
import dev.panini.core.SanadiAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.HasDerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.derivation.matchesAffix
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.48 अतो लोपः. The final अ of an aṅga is deleted before an ārdhadhātuka affix: कथ + णिच् → कथ् + इ.
 * By 1.1.57 अचः परस्मिन् पूर्वविधौ the deleted अ stands in its place for a rule on what precedes it, so 7.2.116
 * finds no penultimate अ and the form is कथयति, कथनम्, not काथ-.
 */
object AtoLopahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.48",
    text = "अतो लोपः",
    hindiExplanation = "आर्धधातुक प्रत्यय परे होने पर अदन्त अङ्ग के अन्त्य अकार का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640048,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DHATU,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    dependencies = setOf("6.4.1"),
    // The lopa is nitya: it applies whether or not vṛddhi of the final vowel (7.2.115) has, so it takes precedence.
    // So does it over 6.4.51, for the अ of कथ goes before the णि that it needs: कथ्यमान.
    blocks = setOf("7.2.115", "6.4.51"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras || "6.4.50" in context.appliedSutras /* समिधिता: the अ has gone with the य् */) return false
        ayaIndex(context)?.let { aya ->
            // The आय of 3.1.28 before an ārdhadhātuka: गोपायिता, गोपायाम्, गोपाय्यात्.
            val next = context.terms.getOrNull(aya + 1) ?: return false
            if (next.itProcessingPending || next.varnas.isEmpty()) return false
            return next.id in setOf("it-agama", "yasut", "siyut") && context.effectiveContext.rupa.lakara.let { it != dev.panini.core.Lakara.LING || context.effectiveContext.isAshirling || context.terms.getOrNull(aya + 2)?.upadesha == "सन्" } ||
                next.upadesha in setOf("आम्", "यक्", "चिण्") || next.upadesha in context.effectiveContext.requestedKrt // गोपाय्यते, अगोपायि, गोपायक
        }
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        // The सन् of 3.1.5–3.1.6 ends the stem, and the इट् after it is ārdhadhātuka: अजुगुप्सिष्ट, जुगुप्सिता.
        svarthaSanBeforeIt(context, rootIndex)?.let { return true }
        val stemIndex = rootIndex
        if (stemIndex < 0 || context.terms[stemIndex].varnas.lastOrNull() != Svara.A) return false
        val affix = context.terms.drop(stemIndex + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return false
        // णिच् is ārdhadhātuka by 3.4.114; any affix of an ārdhadhātuka derivation is too.
        // सिच् is ārdhadhātuka by 3.4.114: अवधीत् (वध + इट् + सिच्).
        // Before a kṛt affix the अ is the root's own (कृपण), not that of भावनीय, which has taken its affix in.
        if (context.effectiveContext.requestedKrt.isNotEmpty() && context.terms[stemIndex].sourceDhatuId?.let { id ->
                dev.panini.dhatupatha.DhatuPatha.find(id)?.sourceVarnas?.lastOrNull() != Svara.A } == true) return false
        if (affix.upadesha == "चिण्" && !affix.itProcessingPending) return true // अवधि
        // The सन् of a verb made from a noun: पुपुत्रीयिषति.
        if (affix.upadesha == "सन्" && context.context.has(DerivationalEnvironment.NAMADHATU)) return context.terms.getOrNull(stemIndex + 1)?.id == "it-agama"
        if (affix.upadesha == "यक्" && !affix.itProcessingPending) return true // कण्डूय्यते; यक् is ārdhadhātuka by 3.4.114.
        if (affix.upadesha == "सिँच्" && affix.varnas.isNotEmpty()) return true
        // An āśīrliṅ ending is ārdhadhātuka by 3.4.116: वध्यात्.
        return affix.matchesAffix(SanadiAffix.NIC) || affix.upadesha == "यङ्" || context.effectiveContext.isAshirling ||
            HasDerivationalEnvironment(DerivationalEnvironment.ARDHADHATUKA).matches(context)
    }

    private fun ayaIndex(context: DerivationState) =
        context.terms.indexOfFirst { (it.matchesAffix(SanadiAffix.AYA) || it.hasCurrentAffix(SanadiAffix.IYANG)) && it.varnas.lastOrNull() == Svara.A }.takeIf { it >= 0 }

    override fun apply(context: DerivationState): DerivationChange {
        val rootIndex = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val stem = svarthaSanBeforeIt(context, rootIndex)?.let { context.terms[it] }
            ?: ayaIndex(context)?.let { context.terms[it] } ?: context.terms[rootIndex]
        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, emptyList(), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "6.4.48: Deleted the final अ of ${stem.surface} before an ārdhadhātuka affix.",
        )
    }
}

/** A सन् or यङ् stem still ending in अ, with the इट् of 7.2.35 or the यासुट् of āśīrliṅ after it: बुभूषिता, अबोभूयिष्ट, बुभूष्यात्. */
internal fun svarthaSanBeforeIt(context: DerivationState, rootIndex: Int): Int? {
    if (rootIndex < 0) return null
    val stem = context.terms.withIndex().drop(rootIndex + 1).firstOrNull { (_, term) ->
        (term.upadesha == "सन्" || term.upadesha == "यङ्") && term.kind == TermKind.PRATYAYA } ?: return null
    if (stem.value.varnas.lastOrNull() != Svara.A) return null
    // After a consonant 6.4.49 drops the whole य: बेभिदिता.
    if (stem.value.upadesha == "यङ्" && "6.4.43" !in context.appliedSutras && context.terms[stem.index - 1].varnas.lastOrNull() is dev.panini.shiksha.Vyanjana) return null
    return stem.index.takeIf { context.terms.getOrNull(it + 1)?.let { next -> next.id == "it-agama" || next.id == "krt" && !next.itProcessingPending && next.varnas.isNotEmpty() || // यायावर, लोलूया
        next.id == "yasut" && context.effectiveContext.isAshirling && !next.itProcessingPending } == true }
}
