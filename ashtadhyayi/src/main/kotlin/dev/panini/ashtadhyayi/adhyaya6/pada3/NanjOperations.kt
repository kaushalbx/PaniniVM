package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.core.SamasaType

internal val prakrtiUttara = setOf("भ्राज्", "पात्", "वेदस्", "असत्या", "मुचि", "कुल", "ख", "पुंसक", "क्षत्र", "क्र", "आक")

internal fun nanContext(c: SamasaRuleContext) =
    c.padas.size >= 2 &&
    c.samasaType == SamasaType.NAN_TATPURUSA &&
    c.purvaPada.upadesha in setOf("न", "नञ्")

internal fun prefixed(prefix: String, c: SamasaRuleContext) = prefix + c.padas.drop(1).joinToString("") { it.upadesha }
