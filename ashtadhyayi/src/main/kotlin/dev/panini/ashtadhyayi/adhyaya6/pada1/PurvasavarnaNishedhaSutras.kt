package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.core.SupAffix
import dev.panini.derivation.hasCurrentAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Svara
import dev.panini.shiksha.firstVarna
import dev.panini.shiksha.lastVarna
import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toDirgha
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.derivation.DerivationTerm
import dev.panini.sutra.SutraPriority

/** The prathamā/dvitīyā vowel-initial sup before which 6.1.102 would act, after the stem. */
private fun boundary(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
    if (context.stage != DerivationStage.IT_PROCESSED && context.stage != DerivationStage.PADA_FORMED) return null
    if (context.terms.size < 2) return null
    val stem = context.terms[context.terms.size - 2]
    val suffix = context.terms.last()
    if (listOf(SupAffix.AU, SupAffix.JAS, SupAffix.AUT, SupAffix.SAS).none(suffix::hasCurrentAffix)) return null
    if (context.isBlockedAtBoundary("6.1.102", stem.id, suffix.id)) return null
    return stem to suffix
}

/** 6.1.104 नादिचि: after अ/आ, no pūrvasavarṇa dīrgha before an इच्. Kāśikā: वृक्षौ, प्लक्षौ, खट्वे, कुण्डे. */
object NadiciSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.104", text = "नादिचि",
    hindiExplanation = "अवर्ण से इच् परे होने पर पूर्वसवर्ण दीर्घ नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610104,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(context: DerivationState) = boundary(context)?.takeIf { (stem, suffix) ->
        stem.varnas.lastOrNull() in setOf(Svara.A, Svara.AA) &&
            suffix.varnas.firstOrNull()?.let { Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.IC, it) } == true
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val (stem, suffix) = requireNotNull(target(context))
        return DerivationChange(context.blockAtBoundary("6.1.102", stem.id, suffix.id, sutra),
            "6.1.104 forbids pūrvasavarṇa dīrgha after अ/आ before इच्.")
    }
}

/** 6.1.105 दीर्घाज्जसि च: after a long vowel, no pūrvasavarṇa dīrgha before जस् or an इच्. Kāśikā: कुमार्यौ, कुमार्यः, ब्रह्मबन्ध्वः. */
object DirghajJasiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.105", text = "दीर्घाज्जसि च",
    hindiExplanation = "दीर्घ से जस् या इच् परे होने पर पूर्वसवर्ण दीर्घ नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 6, pada = 1, optional = false, kramaValue = 610105,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(context: DerivationState) = boundary(context)?.takeIf { (stem, suffix) ->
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
