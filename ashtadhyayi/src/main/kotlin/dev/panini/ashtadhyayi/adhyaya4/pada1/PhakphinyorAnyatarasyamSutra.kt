package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.91 फक्फिञोरन्यतरस्याम्: with फक् and फिञ् the elision of 4.1.90 is a choice: गार्गीय or गार्ग्यायणीय. */
object PhakphinyorAnyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.91", text = "फक्फिञोरन्यतरस्याम्",
    hindiExplanation = "फक् और फिञ् रूप युव-प्रत्यय का लुक् विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 4, pada = 1, optional = true, kramaValue = 410091,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("4.2.114", "4.2.111", "4.2.112", "4.3.120", "4.3.126", "4.3.127", "4.3.53", "4.3.74", "4.3.25"),
), DerivationSutra {
    private val lost = mapOf("फक्" to 5, "फिञ्" to 5)
    private val senses = TaddhitaArtha.shaishika

    private fun base(state: DerivationState): Pair<DerivationTerm, List<Varna>>? {
        if (state.context.requestedMeaning !in senses || !state.says(DerivationalEnvironment.YUVAN_ANTA) || state.allEffectiveTerms.any { it.kind == TermKind.PRATYAYA }) return null
        val stem = state.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA } ?: return null
        // The फिञ् of तैकायनि is the gotra's; the छ after it is the युवन्'s, which 4.1.90 elides.
        if (stem.madeWith("ण", "ठक्", "छ") || "4.1.90" in state.appliedSutras) return null
        val sounds = lost.entries.firstOrNull { (affix, _) -> stem.madeWith(affix) }?.value ?: return null
        val gotra = if (stem.madeWith("इञ्", "फिञ्") && !(stem.madeWith("फिञ्") && "फिञ्" in lost)) Svara.I else Svara.A
        return stem to stem.varnas.dropLast(sounds) + gotra
    }

    override fun matches(context: DerivationState) = base(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (stem, sounds) = requireNotNull(base(context))
        val without = context.replaceTermVarnaRange(stem.id, 0, stem.varnas.size, sounds, stem.varnas.indices.filter { stem.varnas[it] == sounds.getOrNull(it) }.associateWith { it }, sutra)
        val bare = without.terms.single { it.id == stem.id }.let { it.copy(sourceSuffixUpadeshas = it.sourceSuffixUpadeshas - lost.keys) }
        return DerivationChange(without.replaceTerm(stem.id, bare), "$number takes the युवन् affix from ${stem.surface}.")
    }

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "4.1.91 declined: the affix stays.", applied = false))
}
