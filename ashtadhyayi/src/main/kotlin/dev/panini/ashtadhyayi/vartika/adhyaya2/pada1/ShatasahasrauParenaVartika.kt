package dev.panini.ashtadhyayi.vartika.adhyaya2.pada1

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.core.*

/** Vārttika on 2.1.39: परश्शत, परस्सहस्र, more than a hundred and than a thousand. पर stands first
 * as in 2.2.31, and the सुट् is that of 6.1.157. */
object ShatasahasrauParenaVartika : SamasaVidhiSutra(
    "vartika:2.1.39:shatasahasrau-parena", "शतसहस्रौ परेणेति वक्तव्यम्",
    "शत और सहस्र का पर के साथ समास होता है; पर पहले आता है और सुट् होता है।",
    setOf(SamasaType.TATPURUSA), priority = 90,
) {
    override fun applies(context: SamasaRuleContext) = context.purvaPada.vibhakti == Vibhakti.PANCHAMI && context.purvaPada.upadesha in setOf("शत", "सहस्र") && context.uttaraPada.upadesha == "पर"

    override fun apply(context: SamasaRuleContext) = formed(context, mapOf(0 to "पर", 1 to if (context.purvaPada.upadesha == "शत") "श्शत" else "स्सहस्र"))
}
