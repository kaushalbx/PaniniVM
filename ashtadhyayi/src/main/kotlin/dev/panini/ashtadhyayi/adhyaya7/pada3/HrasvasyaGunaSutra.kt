package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varnamala
import dev.panini.shiksha.Svara
import dev.panini.shiksha.isHrasva
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.3.108: hrasvasya guṇaḥ.
 * The short vowel of an aṅga gets guṇa substitution when followed by a sambuddhi (vocative singular) affix.
 */
object HrasvasyaGunaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.108",
    text = "ह्रस्वस्य गुणः",
    hindiExplanation = "सम्बुद्धि (सम्बोधन एकवचन) परे होने पर ह्रस्वान्त अङ्ग को गुण होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730108,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    nimittaScope = NimittaScope.EXTERNAL,
    dependencies = setOf("6.4.1")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()

        // 1. Affix must be Sambuddhi (Vocative Singular Su)
        // In our engine, Sambuddhi is marked by semantic features or upadesha.
        // For now, we check the upadesha "सुँ" and context likely having a feature.
        val isSambuddhi = context.samjnas.any { it.targetId == affix.id && it.samjna == Samjna.SAMBUDDHI }

        // 2. Stem must end in a short vowel
        val finalVowel = stem.varnas.lastOrNull() as? Svara
        val isShort = finalVowel?.isHrasva == true && finalVowel != Svara.A && finalVowel != Svara.L

        // The short vowel of 7.3.107 stays, or the sūtra would be useless (Kāśikā): हे कुमारि, not *हे कुमारे.
        if (context.substitutions.any { it.targetId == stem.id && it.sutra == "7.3.107" }) return false
        return isSambuddhi && isShort
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]
        val source = stem.varnas.last() as Svara
        val replacement = requireNotNull(Varnamala.getGuna(source))

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, replacement, sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.108: Applied guna (${replacement.toDevanagari()}) to short final vowel before Sambuddhi."
        )
    }
}
