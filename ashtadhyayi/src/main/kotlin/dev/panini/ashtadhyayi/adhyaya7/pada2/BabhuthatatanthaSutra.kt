package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.64 बभूथाततन्थजगृभ्मववर्थेति निगमे: in the Veda बभूथ, आततन्थ, जगृभ्म and ववर्थ stand without इट्. In speech they are बभूविथ,
 * आतेनिथ, जगृहिम and ववरिथ (Kāśikā). That the form is Vedic is stated by the speaker.
 */
object BabhuthatatanthaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.64",
    text = "बभूथाततन्थजगृभ्मववर्थेति निगमे",
    hindiExplanation = "वेद में बभूथ, आततन्थ, जगृभ्म और ववर्थ बिना इट् के निपातित हैं।",
    type = SutraType.NISHEDHA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720064,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    /** Each root with the one ending the sūtra names. */
    private val words = setOf("भू" to TingAffix.SIP, "तन्" to TingAffix.SIP, "ग्रह्" to TingAffix.MAS, "वृ" to TingAffix.SIP)

    internal fun forbidsIt(context: DerivationState): Boolean {
        if (!context.effectiveContext.has(DerivationalEnvironment.CHANDAS) || context.effectiveContext.rupa.lakara != Lakara.LIT) return false
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        return (root.listedRoot()?.sourceSurface to context.terms.last().sourceTingAffix) in words
    }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && forbidsIt(context) &&
        context.terms.any { it.id == "abhyasa" } && "3.4.82" in context.appliedSutras && context.terms.none { it.itProcessingPending }

    override fun apply(context: DerivationState): DerivationChange {
        val root = context.terms.first { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        // जगृभ्म has भ् for the ह् of ग्रह्, as given.
        val state = if (root.listedRoot()?.sourceSurface == "ग्रह्") context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.BHA), sutra)
            else context.retainTermVarna(root.id, 0, root.varnas[0], sutra)
        return DerivationChange(state, "7.2.64 gives the Vedic form without इट्.")
    }
}
