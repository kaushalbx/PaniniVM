package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.hasCurrentAffix
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.1.105 दीर्घाज्जसि च: after a long vowel, no pūrvasavarṇa dīrgha before जस् or an इच्. Kāśikā: कुमार्यौ, कुमार्यः, ब्रह्मबन्ध्वः. */
object DirghajJasiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.105",
    text = "दीर्घाज्जसि च",
    hindiExplanation = "दीर्घ से जस् या इच् परे होने पर पूर्वसवर्ण दीर्घ नहीं होता।",
    type = SutraType.NISHEDHA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610105,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    internal fun target(context: DerivationState) = purvasavarnaBoundary(context)?.takeIf { (stem, suffix) ->
        !context.isBlockedAtBoundary("6.1.105", stem.id, suffix.id) &&
        stem.varnas.lastOrNull() in setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR) && (suffix.hasCurrentAffix(SupAffix.JAS) ||
            suffix.varnas.firstOrNull()?.let { Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IC, it) } == true)
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (stem, suffix) = requireNotNull(target(context))
        return DerivationChange(context.blockAtBoundary("6.1.102", stem.id, suffix.id, sutra),
            "6.1.105 forbids pūrvasavarṇa dīrgha after a long vowel before जस् or इच्.")
    }
}
