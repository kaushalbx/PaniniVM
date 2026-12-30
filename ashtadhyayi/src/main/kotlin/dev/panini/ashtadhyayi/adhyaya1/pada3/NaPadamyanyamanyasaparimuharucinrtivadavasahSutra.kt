package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Upasarga

/** 1.3.89 न पादम्याङ्यमाङ्यसपरिमुहरुचिनृतिवदवसः: पाययते, दमयते, आयामयते, आयासयते, परिमोहयते, रोचयते, नर्तयते, वादयते, वासयते; by the vārttika धापयते. */
object NaPadamyanyamanyasaparimuharucinrtivadavasahSutra : PadaSutra("1.3.89", "न पादम्याङ्यमाङ्यसपरिमुहरुचिनृतिवदवसः",
    "ण्यन्त पा, दम्, आङ्-यम्, आङ्-यस्, परि-मुह्, रुच्, नृत्, वद् और वस् से परस्मैपद का नियम नहीं होता।", emptySet(), action = dev.panini.sutra.SutraAction.NISHEDHA) {
    /** Whether it holds back the rule before it. */
    fun bars(c: PadaRuleContext): Boolean = c.dhatu.id in setOf("01.1074", "01.9903", "04.0100", "01.0847", "04.0010", "01.1164", "01.1160", "01.1050") ||
        c.dhatu.id in setOf("01.1031", "04.0107") && c.upasargas.lastOrNull() == Upasarga.ANG || c.dhatu.id == "04.0095" && c.upasargas.lastOrNull() == Upasarga.PARI

    override fun matches(context: PadaRuleContext): Boolean = false
}
