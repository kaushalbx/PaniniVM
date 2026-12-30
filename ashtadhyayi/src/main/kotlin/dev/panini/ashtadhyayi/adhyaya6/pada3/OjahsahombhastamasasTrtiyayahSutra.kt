package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaPada
import dev.panini.analysis.SamasaRuleContext
import dev.panini.ashtadhyayi.*
import dev.panini.core.Vibhakti

/** 6.3.3 ओजःसहोऽम्भस्तमसस्तृतीयायाः: ओजसाकृतम्, सहसाकृतम्; and by the vārttikas अञ्जसाकृतम्, पुंसानुजः, जनुषान्धः. */
object OjahsahombhastamasasTrtiyayahSutra : SamasaAlukSutra("6.3.3", "ओजःसहोऽम्भस्तमसस्तृतीयायाः",
    "ओजस्, सहस्, अम्भस्, तमस् की तृतीया का उत्तरपद परे अलुक् होता है।", Vibhakti.TRTIYA) {
    override fun keeps(first: SamasaPada, second: SamasaPada, context: SamasaRuleContext) = first.upadesha in setOf("ओजस्", "सहस्", "अम्भस्", "तमस्", "अञ्जस्") || first.upadesha == "पुंस्" && second.upadesha == "अनुज" || first.upadesha == "जनुस्" && second.upadesha == "अन्ध"
}
