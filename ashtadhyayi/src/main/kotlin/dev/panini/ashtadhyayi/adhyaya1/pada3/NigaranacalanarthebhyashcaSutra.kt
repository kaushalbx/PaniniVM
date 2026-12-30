package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.87 निगरणचलनार्थेभ्यश्च: भोजयति, आशयति; चलयति, कम्पयति. By the vārttika not अद्: आदयते. */
object NigaranacalanarthebhyashcaSutra : GeneralPadaSutra("1.3.87", "निगरणचलनार्थेभ्यश्च",
    "निगलने और हिलने के अर्थ वाले ण्यन्त धातुओं से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA)) {
    private val glosses = setOf("निगरणे", "भक्षणे", "अदने", "भ्यवहार", "भोजने", "पाने", "चलने", "कम्पने")

    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.sanadi == listOf("णिच्") && c.dhatu.gana != dev.panini.core.DhatuGana.CURADI && c.dhatu.id !in setOf("02.0001", "02.9901") && c.dhatu.artha.let { artha -> glosses.any { it in artha } } && !NaPadamyanyamanyasaparimuharucinrtivadavasahSutra.bars(c) }
}
