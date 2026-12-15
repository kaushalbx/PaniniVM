package dev.panini.dhatupatha.bhvadi

import dev.panini.actions.collection.ListSliceAction
import dev.panini.actions.collection.ListGroupByAction
import dev.panini.actions.collection.ListPartitionAction
import dev.panini.actions.numeric.DivisionAction
import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.PadaType
import dev.panini.core.Upasarga
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.numericOp
import dev.panini.execution.op
import dev.panini.shiksha.Accent
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Karmatva
import dev.panini.shiksha.Samjna

/** Executable Bhvādi dhātu भजँ सेवायाम् (विभागे / त्रैराशिके). */
class BhajDhatu : Dhatu(
    id = "01.1153",
    krama = 1153,
    upadesha = "भजँ",
    sourceSurface = "भज्",
    artha = "सेवायाम्",
    arthaHindi = "भजना, भाग करना, अंश निकालना",
    arthaEnglish = "to serve, to partition, to compute fraction/ratio",
    gana = DhatuGana.BHVADI,
    pada = PadaType.UBHAYAPADA,
    itStatus = ItStatus.ANIT,
    karmatva = Karmatva.SAKARMAKA,
    svara = Accent.ANUDATTA,
    operations = listOf(
        DivisionAction.numericOp {
            triggeredBy(requiredUpasargaIdentities = setOf(Upasarga.VI))
        },
        ListSliceAction.op {
            requires(Karaka.KARMAN) // list
            requires(Karaka.KARANA) // start index
            requires(Karaka.SAMPRADANA) // end index
            returns(Samjna.GANA)
        },
        ListGroupByAction.op {
            triggeredBy(
                requiredUpasargaIdentities = setOf(Upasarga.VI),
                forbiddenUpasargaIdentities = setOf(Upasarga.PRATI),
            )
            requires(Karaka.KARMAN) // सूची/गण to classify
            requires(Karaka.KARANA) // unary typed key operation
            returns(Samjna.GANA)
        },
        ListPartitionAction.op {
            triggeredBy(requiredUpasargaIdentities = setOf(Upasarga.VI, Upasarga.PRATI))
            requires(Karaka.KARMAN) // सूची/गण to split
            requires(Karaka.KARANA) // unary typed truth operation
            returns(Samjna.SHABDA)
        },
        // सूचीं त्रिधा विभज, सूचीं द्विशः विभज: a list divided into parts (5.3.42) or groups (5.4.43).
        dev.panini.actions.collection.ListPortionAction.Parts.op {
            triggeredBy(requiredUpasargaIdentities = setOf(Upasarga.VI), forbiddenUpasargaIdentities = setOf(Upasarga.PRATI))
            requires(Karaka.KARMAN, maximum = 1)
            requiresNominal(dev.panini.execution.NominalOperandRole.PARTS)
            returns(Samjna.GANA)
        },
        dev.panini.actions.collection.ListPortionAction.Groups.op {
            triggeredBy(requiredUpasargaIdentities = setOf(Upasarga.VI), forbiddenUpasargaIdentities = setOf(Upasarga.PRATI))
            requires(Karaka.KARMAN, maximum = 1)
            requiresNominal(dev.panini.execution.NominalOperandRole.GROUP_SIZE)
            returns(Samjna.GANA)
        },
        // रामायणं य्-वर्णे विभज: a word divided at a varṇa named in the locative.
        dev.panini.actions.linguistic.WordSplitAction.op {
            triggeredBy(
                requiredUpasargaIdentities = setOf(Upasarga.VI),
                forbiddenUpasargaIdentities = setOf(Upasarga.PRATI),
            )
            requires(Karaka.KARMAN, maximum = 1, valueType = dev.panini.execution.OperationValueType.TEXT) // the word
            // where it divides: at varṇas (य्-वर्णे), or at an ordinal place where the next part begins (तृतीये)
            requires(Karaka.ADHIKARANA, maximum = 1, valueType = dev.panini.execution.OperationValueType.DIVISION_PLACE)
            returns(Samjna.GANA)
        },
    ),
)
