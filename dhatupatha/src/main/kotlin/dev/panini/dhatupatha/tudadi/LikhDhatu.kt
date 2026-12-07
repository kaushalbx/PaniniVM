package dev.panini.dhatupatha.tudadi

import dev.panini.actions.io.DocumentWriteAction
import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.ExecutionEffect
import dev.panini.execution.op
import dev.panini.shiksha.Accent
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Karmatva
import dev.panini.shiksha.Samjna

/** Executable Tudādi dhātu लिखँ अक्षरविन्यासे: फलं दत्त-लेखे लिख writes into a document; अनु + लिख adds after its end. */
class LikhDhatu : Dhatu(
    id = "06.0092",
    krama = 92,
    upadesha = "लिखँ",
    sourceSurface = "लिख्",
    artha = "अक्षरविन्यासे",
    arthaHindi = "लिखना",
    arthaEnglish = "to write,to scratch,to draw, to scribble",
    gana = DhatuGana.TUDADI,
    pada = PadaType.PARASMAIPADA,
    itStatus = ItStatus.SET,
    karmatva = Karmatva.SAKARMAKA,
    svara = Accent.UDATTA,
    operations = listOf(
        DocumentWriteAction.APPEND.op {
            triggeredBy(requiredUpasargaIdentities = setOf(Upasarga.ANU))
            requires(Karaka.KARMAN)                    // what is written
            requires(Karaka.ADHIKARANA, maximum = 1)   // the document it is written in
            effects(ExecutionEffect.WRITE_RESOURCE)
            returns(Samjna.SHABDA)
        },
        DocumentWriteAction.WRITE.op {
            triggeredBy(forbiddenUpasargaIdentities = setOf(Upasarga.ANU))
            requires(Karaka.KARMAN)
            requires(Karaka.ADHIKARANA, maximum = 1)
            effects(ExecutionEffect.WRITE_RESOURCE)
            returns(Samjna.SHABDA)
        },
    ),
)
