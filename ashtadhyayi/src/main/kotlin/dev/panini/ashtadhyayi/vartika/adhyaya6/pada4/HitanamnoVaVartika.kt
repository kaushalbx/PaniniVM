package dev.panini.ashtadhyayi.vartika.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya5.pada3.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*
import dev.panini.sutra.runtime.SutraSource

/** Vārttika on 6.4.170: हैतनामन beside हैतनाम. */
object HitanamnoVaVartika : Sutra<DerivationState, DerivationChange>(
    number = "vartika:6.4.170:hitanamno-va", text = "मपूर्वप्रतिषेधे वा हितनाम्न इति वक्तव्यम्",
    hindiExplanation = "हितनामन् की टि का लोप विकल्प से होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 4, kramaValue = 640170, optional = true,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    override val source = SutraSource.Vartika("6.4.170", text, "https://sanskritdocuments.org/learning_tools/ashtadhyayi/vyakhya/6/6.4.170.htm")

    override val appliesByDefault = false

    private fun at(state: DerivationState) = state.bhaJunction()?.takeIf { it.stem.surface == "हितनामन्" || it.stem.surface == "हैतनामन्" }?.takeIf { it.affix.upadesha == "अण्" && !state.forbidden(it, "6.4.144") && sutra !in state.appliedSutras }

    override fun matches(context: DerivationState) = at(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.forbid(requireNotNull(at(context)), "6.4.144", sutra), "$text keeps the stem.")

    override fun applyAll(state: DerivationState) = listOf(apply(state), DerivationChange(state, "$number declined.", applied = false))
}
