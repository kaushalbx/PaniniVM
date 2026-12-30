package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.2.11 श्र्युकः किति: श्रित्वा, श्रितः; युत्वा, लूनः, वृतः, तीर्णः; but श्रयिता, विदितः. */
object ShryukahKitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.11", text = "श्र्युकः किति",
    hindiExplanation = "श्रि और उगन्त धातुओं से पर कित् प्रत्यय को इट् नहीं होता।",
    type = SutraType.NISHEDHA, chapter = 7, pada = 2, optional = false, kramaValue = 720011,
    role = SutraRole.Nishedha, action = SutraAction.NISHEDHA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(dhatu: DerivationTerm): Boolean {
        val varnas = dhatu.sourceDhatuId?.let { DhatuPatha.find(it)?.sourceVarnas } ?: return false
        return varnas.count { it is Svara } == 1 && (dhatu.sourceDhatuId == "01.1044" || varnas.last() in setOf(Svara.U, Svara.UU, Svara.R, Svara.RR))
    }

    /** 7.2.35 asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "7.2.11 acts through 7.2.35.")
}
