package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.analysis.*
import dev.panini.ashtadhyayi.*
import dev.panini.ashtadhyayi.adhyaya6.pada3.*
import dev.panini.core.*
import dev.panini.shiksha.*

/** Vārttika on 6.3.18: अप्सुयोनि, born in the waters. */
object ApoYoniyanmatushuVartika : SamasaAlukSutra(
    "vartika:6.3.18:apo-yoniyanmatushu", "अपो योनियन्मतुषु सप्तम्या अलुग् वक्तव्यः",
    "योनि परे अप् की सप्तमी का अलुक् होता है।",
    Vibhakti.SAPTAMI, priority = 60, types = setOf(SamasaType.TATPURUSA, SamasaType.BAHUVRIHI),
) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = first.upadesha == "अप्" && second.upadesha == "योनि"
}
