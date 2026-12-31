package dev.panini.unadipatha

import dev.panini.derivation.SandhiEngine
import dev.panini.shiksha.toVarnas
import dev.panini.ashtadhyayi.adhyaya8.pada4.AnitehSutra
import dev.panini.derivation.SamjnaAssignment
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationEngine
import dev.panini.derivation.DerivationResult
import dev.panini.dhatupatha.DhatuPathaRegistration

/**
 * Derivation Engine for Uṇādi stems.
 * Coordinates initial Uṇādi match lookup, bridge state creation, and Aṣṭādhyāyī derivation rule execution.
 */
object UnadiDerivationEngine {

    /**
     * Executes full step-by-step derivation for a given Dhātu and Uṇādi pratyaya.
     */
    fun derive(dhatuSurface: String, pratyaya: String): DerivationResult {
        val named = (DhatuPathaRegistration.allDhatus + UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { it.root } }).filter {
            it.sourceSurface == dhatuSurface || it.upadesha == dhatuSurface
        }
        if (named.isEmpty()) error("Dhātu '$dhatuSurface' not found in DhātuPatha or Uṇādipāṭha.")
        // Several roots may sound alike (पा, मन्): the first that a sūtra joins to the affix.
        val match = named.firstNotNullOfOrNull { UnadiPatha.findSamjna(it, pratyaya).firstOrNull() }
            ?: error("No matching Uṇādi sūtra found for ($dhatuSurface, $pratyaya).")
        val sutra = UnadiPatha.sutras.first { it.number == match.sutraNumber }
        return derive(sutra, sutra.words.first { sutra.match(it).derivedStemVarnas == match.derivedStemVarnas })
    }

    private val engine = ThreadLocal.withInitial { DerivationEngine(Ashtadhyayi.executableSutras) }
    private val sandhi = ThreadLocal.withInitial { SandhiEngine(engine.get()) }

    /** The root as [sutra] leaves it for [word], and its affix, through the Aṣṭādhyāyī; without the upapada. */
    fun derive(sutra: UnadiSutra, word: UnadiWord): DerivationResult = engine.get().derive(
        UnadiDerivationBridge.createInitialState(word.root, sutra.match(word), word.stem?.let { if (it.isEmpty()) emptyList() else it.toVarnas() } ?: word.root.sourceVarnas, word.barred))

    /** The stem that the derivation of [word] gives, with its upapada and before any feminine affix. */
    fun stemOf(sutra: UnadiSutra, word: UnadiWord): String {
        val made = derive(sutra, word).final.surface
        val before = word.before ?: return made
        // 6.3.73–6.3.74: नञ् loses its न् and the word that begins with a vowel gets one: अनेहस्.
        if (before == "अन्") return "अ" + (listOf(Vyanjana.NA) + made.toVarnas()).toDevanagari()
        // A stem is not yet a pada, so a vowel holds the place of its ending: सुतपस्, not सुतपः.
        return sandhi.get().joinUpapada(before, made.toVarnas().let { if (it.last() is Vyanjana) it + Svara.AA else it }.toDevanagari(), word.root).final.let { joined ->
            // 8.4.19 looks for the root after its upasarga: प्राणथ.
            val prefixed = joined.copy(samjnas = joined.samjnas + SamjnaAssignment("sandhi_left", Samjna.UPASARGA))
            if (AnitehSutra.matches(prefixed)) AnitehSutra.apply(prefixed).state else joined
        }.surface.toVarnas()
            .let { if (made.toVarnas().last() is Vyanjana) it.dropLast(1) else it }.toDevanagari()
    }
}
