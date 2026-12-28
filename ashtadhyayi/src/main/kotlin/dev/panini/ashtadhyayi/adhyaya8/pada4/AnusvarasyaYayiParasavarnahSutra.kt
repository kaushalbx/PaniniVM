package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.ashtadhyayi.taddhitaIsGiven
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.settledTogether
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna
import dev.panini.shiksha.nasalParasavarna
import dev.panini.sutra.SutraStage
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 8.4.58: anusvārasya yayi parasavarṇaḥ.
 * Anusvāra is replaced by a sound homogeneous with the following sound (parasavarṇa)
 * if that sound is in the 'yay' pratyāhāra (all consonants except ś, ṣ, s, h).
 */
object AnusvarasyaYayiParasavarnahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.4.58",
    text = "अनुस्वारस्य ययि परसवर्णः",
    hindiExplanation = "यय् वर्ण परे होने पर अनुस्वार के स्थान पर परसवर्ण (बाद वाले वर्ण का सवर्ण) आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 4,
    optional = false,
    kramaValue = 840058,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean = findTarget(context) != null

    // पदान्तवच्चेति वक्तव्यम् (vārttika on 7.4.85): the abhyāsa's नुक् counts as pada-final, so 8.4.59 makes this optional:
    // जङ्गम्यते or जंगम्यते, यय्ँयम्यते or यंयम्यते. Before य्, व्, ल् the plain anusvāra is given first, as the Kāśikā writes it.
    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val done = apply(state)
        val target = findTarget(state) ?: return listOf(done)
        // An anusvāra inside a word that comes finished to a joining is one that 8.4.58 did not reach: it ended a pada (सम् in संगति, किम् in किंचित्),
        // and 8.4.59 gives both संगति and सङ्गति.
        if (target.varnaIndex < target.term.varnas.lastIndex && state.settledTogether(target.term, target.varnaIndex, target.varnaIndex + 1)) return listOf(
            DerivationChange(state.retainTermVarna(target.term.id, target.varnaIndex, Ayogavaha.ANUSVARA, "8.4.59"), "8.4.59: the finished word keeps its anusvāra."), done)
        if (target.term.id != "abhyasa" || "7.4.85" !in state.appliedSutras) return listOf(done)
        val kept = DerivationChange(state.retainTermVarna(target.term.id, target.varnaIndex, Ayogavaha.ANUSVARA, "8.4.59"),
            "8.4.59 (with the vārttika on 7.4.85): the anusvāra of the abhyāsa may stay.")
        return if (target.follower in setOf(dev.panini.shiksha.Vyanjana.YA, dev.panini.shiksha.Vyanjana.VA, dev.panini.shiksha.Vyanjana.LA)) listOf(kept, done) else listOf(done, kept)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val target = findTarget(context) ?: return DerivationChange(context, "8.4.58: Target anusvāra not found.")
        val substitute = requireNotNull(target.follower.nasalParasavarna())

        return DerivationChange(
            state = context.replaceTermVarna(target.term.id, target.varnaIndex, listOf(substitute.varna), sutra,
                nasalizedReplacement = substitute.nasalized),
            explanation = "8.4.58: Replaced Anusvāra with nasal parasavarṇa $substitute."
        )
    }

    private fun findTarget(context: DerivationState): Target? {
        val positions = context.terms.flatMap { term -> term.varnas.indices.map { index -> term to index } }
        for (position in 0 until positions.lastIndex) {
            val (term, index) = positions[position]
            if (term.varnas[index] != Ayogavaha.ANUSVARA || "8.4.59" in term.establishedBySutras) continue
            // Pada-final parasavarṇa is optional under 8.4.59, not this mandatory operation.
            if (context.isPadaFinalVarna(term, index)) continue
            val follower = positions[position + 1].first.varnas[positions[position + 1].second]
            // The anusvāra a taddhita's stem is stated with ends a pada (संवत्सर from सम्), so 8.4.59 leaves it: सांवत्सरिक.
            if (context.taddhitaIsGiven() && term.kind == dev.panini.derivation.TermKind.PRATIPADIKA && follower in semivowels) continue
            // So does a stem given whole for its case endings: संयोगः, संवृत्तः.
            if (context.effectiveContext.rupa.vibhakti != null && term.kind == dev.panini.derivation.TermKind.PRATIPADIKA && term.sourceDhatuId == null && follower in semivowels) continue
            if (Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.YAY, follower) && follower.nasalParasavarna() != null)
                return Target(term, index, follower)
        }
        return null
    }

    private val semivowels = setOf<Varna>(dev.panini.shiksha.Vyanjana.YA, dev.panini.shiksha.Vyanjana.VA, dev.panini.shiksha.Vyanjana.LA)

    private data class Target(val term: dev.panini.derivation.DerivationTerm, val varnaIndex: Int, val follower: Varna)
}
