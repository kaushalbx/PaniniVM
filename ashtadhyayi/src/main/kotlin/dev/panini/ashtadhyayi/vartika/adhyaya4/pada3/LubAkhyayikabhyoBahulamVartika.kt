package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.87: वासवदत्ता, the tale about her; the feminine affix stays, for this is लुप् (1.2.51). By बहुलम् other tales keep their affix (भैमरथी). */
object LubAkhyayikabhyoBahulamVartika : TaddhitaLukSutra(
    "vartika:4.3.87:lub-akhyayikabhyah", "लुबाख्यायिकाभ्यः प्रत्ययस्य बहुलम्",
    "आख्यायिका के नाम में प्रत्यय का बहुलता से लुप् होता है।",
    setOf(DerivationalMeaning.ADHIKRTYA_KRTA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("वासवदत्ता", "सुमनोत्तरा", "उर्वशी")
}
