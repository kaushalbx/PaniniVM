package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.43 यजध्वैनमिति च: यजध्वैनं प्रियमेधाः, for यजध्वमेनम्. */
object YajadhvainamitiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.43", text = "यजध्वैनमिति च",
    hindiExplanation = "वेद में यजध्वम् के म् का एनम् परे लोप निपातन है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, optional = false, kramaValue = 710043,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, stage = SutraStage.VOWEL_SANDHI, scope = SutraScope.PADA_BOUNDARY, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun word(context: DerivationState) = if (!context.says(DerivationalEnvironment.CHANDAS)) null else context.terms.zipWithNext().firstOrNull { (word, next) -> word.surface == "यजध्वम्" && next.surface == "एनम्" }?.first

    override fun matches(context: DerivationState) = word(context) != null

    override fun apply(context: DerivationState): DerivationChange = requireNotNull(word(context)).let {
        DerivationChange(context.deleteTermVarnas(it.id, it.varnas.lastIndex, 1, sutra), "7.1.43 drops the म् of यजध्वम् before एनम्.") }
}
