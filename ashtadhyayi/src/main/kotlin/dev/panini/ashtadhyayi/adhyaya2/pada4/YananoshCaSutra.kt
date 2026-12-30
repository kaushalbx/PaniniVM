package dev.panini.ashtadhyayi.adhyaya2.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 2.4.64 यञञोश्च: the gotra affixes यञ् and अञ् go for many: गर्गाः, वत्साः, बिदाः. The vārttika that makes this a choice before the head of a षष्ठी-तत्पुरुष (गर्गकुलम्, गार्ग्यकुलम्) is not given here. */
object YananoshCaSutra : TaddhitaLukSutra(
    "2.4.64", "यञञोश्च",
    "यञ् और अञ् गोत्र-प्रत्ययों का बहुत्व में लुक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA, DerivationalMeaning.GOTRA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = affix.upadesha in setOf("यञ्", "अञ्") && !state.hasSamjna(affix, Samjna.TADRAJA) && state.isManyMen()
}
