package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.2.29 स्कोः संयोगाद्योरन्ते च: स् or क् at the start of a word-final cluster is dropped. It precedes 8.2.23
 * संयोगान्तस्य लोपः as its apavāda: भूयास्+त् → भूयात्, भूयास्+स् → भूयाः.
 */
object SkohSamyogadyorAnteCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.29",
    text = "स्कोः संयोगाद्योरन्ते च",
    hindiExplanation = "पदान्त संयोग के आदि सकार और ककार का लोप होता है।",
    type = SutraType.APAVADA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820029,
    role = SutraRole.Apavada,
    action = SutraAction.LOPA,
    scope = SutraScope.PRATYAYA,
    blocks = setOf("8.2.23"),
    stage = SutraStage.FINAL_CONSONANT_SANDHI,
), DerivationSutra {
    private fun site(context: DerivationState): Pair<String, Int>? {
        if (context.angaWorkPending()) return null
        jhaliSite(context)?.let { return it }
        kvibantaSite(context)?.let { return it }
        if (!context.effectiveContext.isAshirling) return null
        // Flatten the word's final cluster, remembering each varṇa's term.
        val flat = context.terms.flatMap { t -> t.varnas.indices.map { t.id to it } }
        val sounds = context.terms.flatMap { it.varnas }
        var start = sounds.size
        while (start > 0 && sounds[start - 1] is Vyanjana) start--
        if (sounds.size - start < 2) return null
        return flat[start].takeIf { sounds[start] == Vyanjana.SA || sounds[start] == Vyanjana.KA }
    }

    /**
     * झलि: the स्/क् that begins a root-final cluster before a झल्-initial affix (Kāśikā: लग्नः, मग्नः, तष्टः).
     * Kept to a root's own final cluster.
     */
    private fun jhaliSite(context: DerivationState): Pair<String, Int>? {
        // The cluster that ends the word is 8.2.23's, which comes first: अमङ्क्ष्यन्, अभ्रक्ष्यन्.
        if (SamyogantasyaLopaSutra.matches(context)) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        val next = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() }?.varnas?.firstOrNull() ?: return null
        if (next !in jhal) return null
        var start = root.varnas.size
        while (start > 0 && root.varnas[start - 1] is Vyanjana) start--
        if (root.varnas.size - start < 2) return null
        return (root.id to start).takeIf { root.varnas[start] == Vyanjana.SA || root.varnas[start] == Vyanjana.KA }
    }

    /** अन्ते च: a क्विबन्त root's cluster at the pada's end loses its first स् or क्: धानाभृट्, मूलवृट्, साधुलक् (Kāśikā). */
    fun kvibantaSite(context: DerivationState): Pair<String, Int>? {
        val stem = context.kvibantaRoot()?.takeIf { context.endsPadaBeforeSup(it) } ?: return null
        val start = stem.varnas.indexOfLast { it !is Vyanjana } + 1
        if (stem.varnas.size - start < 2) return null
        return (stem.id to start).takeIf { stem.varnas[start] == Vyanjana.SA || stem.varnas[start] == Vyanjana.KA }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (id, index) = requireNotNull(site(context))
        return DerivationChange(context.replaceTermVarnaRange(id, index, 1, emptyList(), emptyMap(), sutra),
            "8.2.29 drops the स्/क् that begins the cluster.")
    }
}
