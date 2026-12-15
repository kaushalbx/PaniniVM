package dev.panini.dhatupatha.bhvadi

import dev.panini.actions.state.SmritiLoadAction
import dev.panini.actions.state.SmritiSaveAction
import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.PadaType
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.ExecutionEffect
import dev.panini.shiksha.Samjna
import dev.panini.execution.op
import dev.panini.shiksha.Accent
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Karmatva

/**
 * 01.0601 स्मृँ (आध्याने) - Context persistence and state memory retrieval.
 */
class SmrDhatu : Dhatu(
    id = "01.0601",
    krama = 601,
    upadesha = "स्मृँ",
    sourceSurface = "स्मृ",
    artha = "आध्याने",
    arthaHindi = "याद करना, स्मरण रखना",
    arthaEnglish = "to remember, to keep in mind, to retain context",
    gana = DhatuGana.BHVADI,
    pada = PadaType.PARASMAIPADA,
    // anit, as 01.0919 स्मृ आध्याने: a one-syllable ऋ-final root (anit-kārikā; only वृङ्, वृञ् take इट्).
    itStatus = ItStatus.ANIT,
    karmatva = Karmatva.SAKARMAKA,
    svara = Accent.ANUDATTA,
    operations = listOf(
       SmritiSaveAction.op {
            requires(Karaka.KARMAN)
            triggeredBy(forbiddenAvyayas = setOf("पुनः"))
            effects(ExecutionEffect.WRITE_RESOURCE)
            returns(Samjna.SHABDA)
        },
        SmritiLoadAction.op {
            requires(Karaka.KARMAN)
            triggeredBy(requiredAvyayas = setOf("पुनः"))
            effects(ExecutionEffect.READ_RESOURCE)
            returns(Samjna.SHABDA)
        },
    ),
)
