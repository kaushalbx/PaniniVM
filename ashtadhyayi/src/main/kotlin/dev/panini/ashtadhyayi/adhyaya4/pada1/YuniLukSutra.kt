package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 4.1.90 यूनि लुक्: before an affix of 4.1.83–4.4.2 the affix of the युवन् goes: the pupils of फाण्टाहृत, son of फाण्टाहृति, are फाण्टाहृताः by 4.2.112. */
object YuniLukSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.1.90", text = "यूनि लुक्",
    hindiExplanation = "प्राग्दीव्यतीय अजादि प्रत्यय की विवक्षा में युव-प्रत्यय का लुक् होता है।",
    type = SutraType.APAVADA, chapter = 4, pada = 1, optional = false, kramaValue = 410090,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("4.2.114", "4.2.111", "4.2.112", "4.3.120", "4.3.126", "4.3.127", "4.3.53", "4.3.74", "4.3.25"),
), DerivationSutra {
    /** The affix of the युवन्, with how many sounds it has. */
    private val lost = mapOf("ण" to 1, "ठक्" to 3, "छ" to 3)
    private val senses = TaddhitaArtha.shaishika

    private fun base(state: DerivationState): Pair<DerivationTerm, List<Varna>>? {
        if (state.context.requestedMeaning !in senses || !state.says(DerivationalEnvironment.YUVAN_ANTA) || state.allEffectiveTerms.any { it.kind == TermKind.PRATYAYA }) return null
        val stem = state.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA } ?: return null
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
}
