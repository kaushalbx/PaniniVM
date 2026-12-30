package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya3.pada1.cliSite
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.80 मन्त्रे घसह्वरणशवृदहाद्वृच्कृगमिजनिभ्यो लेः: in a mantra च्लि goes after घस्, ह्वृ, नश्, वृ, दह्, a root in आ, वृज्, कृ, गम् and जन्: अक्षन्, अक्रन्, अग्मन्, अज्ञत. */
object MantreGhasahvaranashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "2.4.80", text = "मन्त्रे घसह्वरणशवृदहाद्वृच्कृगमिजनिभ्यो लेः",
    hindiExplanation = "मन्त्र में घस्, ह्वृ, नश्, वृ, दह्, आकारान्त, वृज्, कृ, गम्, जन् से परे च्लि का लुक् होता है।",
    type = SutraType.NITYA, chapter = 2, pada = 4, optional = false, kramaValue = 240080,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("3.1.44", "3.1.45", "3.1.48", "3.1.52", "3.1.53", "3.1.55", "3.1.56", "3.1.57", "3.1.61", "6.1.77"),
), DerivationSutra {
    private val roots = setOf("घस्", "ह्वृ", "नश्", "वृ", "दह्", "वृज्", "कृ", "गम्", "जन्")

    private fun cli(context: DerivationState): DerivationTerm? {
        val site = context.cliSite() ?: return null
        return site.cli.takeIf { context.says(DerivationalEnvironment.MANTRA) && (site.root.surface in roots || site.root.varnas.lastOrNull() == Svara.AA) }
    }

    override fun matches(context: DerivationState) = cli(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.removeTerm(requireNotNull(cli(context)).id, sutra), "2.4.80 drops च्लि by लुक् in a mantra.")
}
