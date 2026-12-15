package dev.panini.dhatupatha.tudadi

import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.OperationValueType
import dev.panini.execution.op
import dev.panini.shiksha.Accent
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Karmatva
import dev.panini.shiksha.Samjna

/** Executable Tudādi dhātu दिशँ अतिसर्जने; with आङ् it enjoins an ādeśa. */
class DishDhatu : Dhatu(
    id = "06.0003",
    krama = 3,
    upadesha = "दिशँ",
    sourceSurface = "दिश्",
    artha = "अतिसर्जने",
    arthaHindi = "दान देना",
    arthaEnglish = "to give, to donate, to grant, to leave",
    gana = DhatuGana.TUDADI,
    pada = PadaType.UBHAYAPADA,
    itStatus = ItStatus.ANIT,
    karmatva = Karmatva.SAKARMAKA,
    svara = Accent.ANUDATTA,
    operations = listOf(
        // रामायणे य्-वर्णस्य व्-वर्णम् आदिश: the ādeśa (karman) in place of the sthānin (genitive, 1.1.49) in the word.
        dev.panini.actions.linguistic.WordSubstituteAction.op {
            triggeredBy(requiredUpasargaIdentities = setOf(Upasarga.ANG))
            requires(Karaka.KARMAN, maximum = 1, valueType = OperationValueType.TEXT)
            requires(Karaka.SAMBANDHA, maximum = 1, valueType = OperationValueType.TEXT)
            requires(Karaka.ADHIKARANA, maximum = 1, valueType = OperationValueType.TEXT)
            returns(Samjna.SHABDA)
        },
    ),
)
