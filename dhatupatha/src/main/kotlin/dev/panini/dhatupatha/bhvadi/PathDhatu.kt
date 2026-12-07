package dev.panini.dhatupatha.bhvadi

import dev.panini.actions.io.DocumentReadAction
import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.PadaType
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.ExecutionEffect
import dev.panini.execution.op
import dev.panini.shiksha.Accent
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Karmatva
import dev.panini.shiksha.Samjna

/** Executable Bhvādi dhātu पठँ व्यक्तायां वाचि: दत्त-लेखं पठ reads a document's lines. */
class PathDhatu : Dhatu(
    id = "01.0381",
    krama = 381,
    upadesha = "पठँ",
    sourceSurface = "पठ्",
    artha = "व्यक्तायां वाचि",
    arthaHindi = "पढ़ना, सीखना",
    arthaEnglish = "to learn, to read, to study, to recite",
    gana = DhatuGana.BHVADI,
    pada = PadaType.PARASMAIPADA,
    itStatus = ItStatus.SET,
    karmatva = Karmatva.SAKARMAKA,
    svara = Accent.UDATTA,
    operations = listOf(
        DocumentReadAction.op {
            requires(Karaka.KARMAN, maximum = 1) // the document
            effects(ExecutionEffect.READ_RESOURCE)
            returns(Samjna.GANA)
        },
    ),
)
