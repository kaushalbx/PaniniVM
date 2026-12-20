package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 7.4.61 शर्पूर्वाः खयः: in an abhyāsa that begins with a शर् followed by a खय्, the खय् remains and the other
 * consonants go; the apavāda of 7.4.60. स्था → थ, then 8.4.54 त: तस्थौ; स्पृध् → प: पस्पर्ध.
 */
object SharpurvahKhayahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.61", text = "शर्पूर्वाः खयः",
    hindiExplanation = "अभ्यास में शर् से परे खय् शेष रहता है, अन्य हलों का लोप होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 4, optional = false, kramaValue = 740061,
    role = SutraRole.Apavada, action = SutraAction.LOPA, scope = SutraScope.DHATU,
    blocks = setOf("7.4.60"),
), DerivationSutra {
    private val khay = Pratyahara(Vyanjana.KHA, dev.panini.pratyahara.ItMarker.Y)
    override fun matches(context: DerivationState): Boolean {
        if (sutra in context.appliedSutras) return false
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return false
        if (context.samjnas.none { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA }) return false
        val first = abhyasa.varnas.getOrNull(0) as? Vyanjana ?: return false
        val second = abhyasa.varnas.getOrNull(1) as? Vyanjana ?: return false
        return Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.SHAR, first) &&
            Ashtadhyayi.pratyaharaEngine.contains(khay, second)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val abhyasa = context.terms.first { it.id == "abhyasa" }
        val removed = abhyasa.varnas.indices.filter { it != 1 && abhyasa.varnas[it] !is dev.panini.shiksha.Svara }.toSet()
        return DerivationChange(context.deleteTermVarnaOccurrences(abhyasa.id, removed, sutra),
            "7.4.61 keeps the खय् after the शर् of the abhyāsa ${abhyasa.surface}.")
    }
}
