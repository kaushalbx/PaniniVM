package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*

/** 4.4.75 प्राग्घिताद्यत्: यत् is the affix of every sense before 5.1.5. */
object PragghitadYatSutra : TaddhitaAdhikaraSutra(
    "4.4.75", "प्राग्घिताद्यत्",
    "तस्मै हितम् से पहले तक के अर्थों में यत् प्रत्यय का अधिकार है।",
    // to the end of the pāda; 5.1.2–5.1.4 give यत् in the senses of the heading 5.1.1
    440144, TaddhitaArtha.pragghitiya + dev.panini.derivation.DerivationalMeaning.TATRA_BHAVA + vedic, // 4.4.110 भवे छन्दसि
)

/** 4.4.123–4.4.144 give Vedic affixes in senses of other sections. */
private val vedic = listOf("TASYEDAM", "MATVARTHA", "SAMSKRTA", "ARHATI", "TATAH_AGATA", "VIKARA", "PRAKRTAVACANA", "SAMUHA", "SVARTHA", "TASYA_BHAVA")
    .map { dev.panini.derivation.DerivationalMeaning.valueOf(it) }.toSet()
