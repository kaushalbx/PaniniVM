package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.2.2 अतो ल्रान्तस्य: the अ just before a final र् or ल् takes vṛddhi before parasmaipada सिच्: अज्वालीत्, अक्षारीत्. */
object AtoLrantasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.2",
    text = "अतो ल्रान्तस्य",
    hindiExplanation = "रेफान्त और लकारान्त अङ्ग के समीपवर्ती अकार को परस्मैपद सिच् परे वृद्धि होती है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720002,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val locus = sicLocus(context) ?: return false
        if (alreadyVrddhi(context, locus.dhatu)) return false
        if (locus.withIt && rootUpadesha(locus.dhatu) in setOf("जागृ", "टुओँश्वि")) return false // 7.2.5: अजागरीत्
        val v = locus.dhatu.varnas
        return v.size >= 2 && v.last() in setOf(Vyanjana.RA, Vyanjana.LA) && v[v.size - 2] == Svara.A
    }

    override fun apply(context: DerivationState): DerivationChange {
        val dhatu = requireNotNull(sicLocus(context)).dhatu
        return vrddhiChange(context, dhatu, dhatu.varnas.size - 2, sutra,
            "7.2.2 gives vṛddhi to the अ before the final र्/ल् of the aṅga before parasmaipada सिच्.")
    }
}
