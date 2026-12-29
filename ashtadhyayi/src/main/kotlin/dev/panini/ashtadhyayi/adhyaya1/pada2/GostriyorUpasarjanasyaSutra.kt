package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.48 गोस्त्रियोरुपसर्जनस्य: बहुमालः, चित्रगुः, निष्कौशाम्बिः. In a bahuvrīhi every member is upasarjana. Before कप् 7.4.14 refuses it (बहुनदीकः). */
object GostriyorUpasarjanasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "1.2.48", text = "गोस्त्रियोरुपसर्जनस्य",
    hindiExplanation = "उपसर्जन गो और स्त्रीप्रत्ययान्त प्रातिपदिक का अन्त्य स्वर ह्रस्व होता है।",
    type = SutraType.NITYA, chapter = 1, pada = 2, optional = false, kramaValue = 120048,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI, samasaPriority = 3,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.samasaType != SamasaType.BAHUVRIHI || context.padas.size < 2) return false
        // 7.4.14 न कपि.
        if (dev.panini.ashtadhyayi.adhyaya5.pada4.NadyrtaschaSutra.matches(context)) return false
        val last = context.uttaraPada
        return last.upadesha == "गो" || last.linga == Linga.STRI && last.varnas.lastOrNull() in setOf(Svara.AA, Svara.II, Svara.UU)
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val last = context.uttaraPada.varnas
        val short = if (last.last() == Svara.O) Svara.U else (last.last() as Svara).toHrasva()
        val member = (last.dropLast(1) + short).toDevanagari()
        return SamasaRuleResult.Formed(context.padas.dropLast(1).joinToString("") { it.upadesha } + member, "1.2.48 shortens the end of $member, an upasarjana.",
            memberEdits = mapOf(context.padas.lastIndex to member))
    }
}
