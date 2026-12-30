package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.4.106 प्रहासे च मन्योपपदे मन्यतेरुत्तम एकवच्च: in jest, with मन् near, the verb is in the second person and मन् itself in the first person singular: एहि मन्ये ओदनं भोक्ष्यसे, न हि भोक्ष्यसे. */
object PrahaseCaManyopapadeSutra : PrashnaSutra<PurushaPrashna, Purusha>("1.4.106", "प्रहासे च मन्योपपदे मन्यतेरुत्तम एकवच्च",
    "परिहास में मन् उपपद होने पर मध्यम और मन् का उत्तम एकवचन होता है।", SutraType.NITYA, SutraAction.NIYAMA, SutraRole.Niyama) {
    /** एकवत्: the number of मन्. */
    val manyateh = Vacana.EKAVACANA

    override fun matches(context: PurushaPrashna) = context.jest

    override fun apply(context: PurushaPrashna) = if ("मन्" in context.upapadas) Purusha.UTTAMA else Purusha.MADHYAMA
}
