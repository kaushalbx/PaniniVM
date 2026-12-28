package dev.panini.dhatupatha.bhvadi

import dev.panini.core.DhatuGana
import dev.panini.core.PadaType
import dev.panini.dhatupatha.Dhatu
import dev.panini.shiksha.Accent
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Karmatva

/** जु, to hasten: no root of the Dhātupāṭha, but named by the sūtras themselves (सौत्रो धातुः, Kāśikā on 3.2.150, 3.2.156, 3.2.177 and 3.3.97). */
class JuDhatu : Dhatu(
    id = "01.9950",
    krama = 9950,
    upadesha = "जु",
    sourceSurface = "जु",
    artha = "गतौ वेगे च",
    arthaHindi = "वेग से चलना",
    arthaEnglish = "to hasten",
    gana = DhatuGana.BHVADI,
    pada = PadaType.PARASMAIPADA,
    itStatus = ItStatus.ANIT,
    karmatva = Karmatva.AKARMAKA,
    svara = Accent.UDATTA,
)
