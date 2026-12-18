package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationalEnvironment
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

/**
 * 8.3.68 अवाच्चालम्बनाविदूर्ययोः: after अव too the स् of स्तम्भ् becomes ष्, when support (आलम्बन) or nearness
 * (आविदूर्य) is meant. Kāśikā: अवष्टभ्य आस्ते, अवष्टब्धे शरत्; but अवस्तब्धो वृषलः शीतेन. The meaning is stated by the
 * speaker, never read from the form.
 */
object AvacCalambanavidurayayohSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.68",
    text = "अवाच्चालम्बनाविदूर्ययोः",
    hindiExplanation = "सहारा लेने या पास होने के अर्थ में अव के बाद भी स्तम्भ् के सकार को षकार होता है, जैसे अवष्टभ्नाति।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830068,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(state: DerivationState): String? {
        if (DerivationalEnvironment.ALAMBANA_AVIDURYA !in state.context.environments) return null
        for (index in 0 until state.terms.lastIndex) {
            val prefix = state.terms[index]
            val verb = state.terms[index + 1]
            if (prefix.upadesha != "अव" || state.samjnas.none { it.targetId == prefix.id && it.samjna == Samjna.UPASARGA }) continue
            if (verb.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "स्तन्भुँ") continue
            if (verb.varnas.firstOrNull() == Vyanjana.SA) return verb.id
        }
        return null
    }
    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange =
        DerivationChange(context.replaceTermVarna(requireNotNull(target(context)), 0, listOf(Vyanjana.SSA), sutra),
            "8.3.68: the स् of स्तम्भ् becomes ष् after अव, for support or nearness.")
}
