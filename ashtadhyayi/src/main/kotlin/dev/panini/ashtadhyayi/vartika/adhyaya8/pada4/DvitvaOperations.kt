package dev.panini.ashtadhyayi.vartika.adhyaya8.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya8.pada2.env
import dev.panini.derivation.*
import dev.panini.pratyahara.Pratyahara
import dev.panini.pratyahara.ItMarker
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** A vārttika on 8.4.47 that doubles a sound where the speaker says so ([DerivationalEnvironment.DVITVA_VISHESHA]). [doubles] says whether it takes the sound at an index. */
abstract class DvitvaVartika(name: String, text: String, hindi: String, krama: Int = 840047) : Sutra<DerivationState, DerivationChange>(
    number = "vartika:8.4.47:$name", text = text, hindiExplanation = hindi,
    type = SutraType.VIBHASHA, chapter = 8, pada = 4, optional = true, kramaValue = krama,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, stage = SutraStage.SANDHI,
), DerivationSutra {
    override val source = SutraSource.Vartika("8.4.47", text, "https://ashtadhyayi.com/sutraani/8/4/47")
    abstract fun doubles(sounds: List<Varna>, at: Int, state: DerivationState): Boolean

    private fun sites(state: DerivationState): List<Pair<DerivationTerm, Int>> {
        if (!state.env(DerivationalEnvironment.DVITVA_VISHESHA) || sutra in state.appliedSutras) return emptyList()
        if (state.terms.any { it.itProcessingPending || it.itDesignations.isNotEmpty() || it.deferredItDesignations.isNotEmpty() }) return emptyList()
        val placed = state.terms.flatMap { term -> term.varnas.indices.map { term to it } }
        val sounds = placed.map { (term, at) -> term.varnas[at] }
        return placed.filterIndexed { at, _ -> sounds.getOrNull(at - 1) != sounds[at] && sounds.getOrNull(at + 1) != sounds[at] && doubles(sounds, at, state) }
    }

    override val hasAlternatives = true
    override fun matches(context: DerivationState) = sites(context).isNotEmpty()
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState) = listOf(
        DerivationChange(sites(state).asReversed().fold(state) { made, (term, at) -> made.insertTermVarnas(term.id, at, listOf(term.varnas[at]), sutra) }, "$sutra doubles the sound."),
        DerivationChange(state, "$sutra declined.", applied = false))
}

private fun named(name: Pratyahara): Set<Varna> = Vyanjana.entries.filter { Ashtadhyayi.pratyaharaEngine.contains(name, it) }.toSet()
internal val khay by lazy { named(Pratyahara(Vyanjana.KHA, ItMarker.Y)) }
internal val shar by lazy { named(Pratyahara.SHAR) }
internal val yan by lazy { named(Pratyahara.YAN) }
internal val may by lazy { named(Pratyahara(Vyanjana.MA, ItMarker.Y)) }
