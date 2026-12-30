package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.12 सनि ग्रहगुहोश्च: जिघृक्षति, जुघुक्षति; रुरूषति, लुलूषति. */
object SaniGrahaguhoshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.12", text = "सनि ग्रहगुहोश्च",
    hindiExplanation = "ग्रह्, गुह् और उगन्त से पर सन् को इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720012,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun forbids(dhatu: DerivationTerm): Boolean {
        val entry = dhatu.sourceDhatuId?.let(DhatuPatha::find)
        val taught = entry?.derivationalSurface?.toVarnas() ?: dhatu.varnas
        return taught.lastOrNull() in setOf(Svara.U, Svara.UU, Svara.R, Svara.RR, Svara.L) || entry?.upadesha in setOf("ग्रहँ", "गुहूँ")
    }

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.12 acts through 7.2.35.")
}
