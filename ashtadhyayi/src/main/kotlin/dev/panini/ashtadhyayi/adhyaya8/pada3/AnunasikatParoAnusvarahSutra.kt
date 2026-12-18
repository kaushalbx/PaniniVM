package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.shiksha.Ayogavaha
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object AnunasikatParoAnusvarahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.4",
    text = "अनुनासिकात् परोऽनुस्वारः",
    hindiExplanation = "पूर्व वर्ण के अनुनासिक न होने के पक्ष में उसके बाद अनुस्वार आगम होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830004,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PADA_BOUNDARY,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    private fun target(context: DerivationState): DerivationTerm? {
        val term = chaviRutvaTarget(context) ?: otherRutvaTarget(context) ?: return null
        val previous = term.phonologicalText.effectiveVarnas.getOrNull(term.varnas.lastIndex - 1) ?: return null
        return term.takeIf { !previous.isAnunasika() && previous.varna != Ayogavaha.ANUSVARA }
    }
    override fun matches(context: DerivationState): Boolean = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(target(context))
        return DerivationChange(context.insertTermVarnas(term.id, term.varnas.lastIndex,
            listOf(Ayogavaha.ANUSVARA), sutra),
            "8.3.4 adds anusvāra after the non-nasalized occurrence preceding the source of ru.")
    }
}
