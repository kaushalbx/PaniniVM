package dev.panini.dhatupatha.adadi

import dev.panini.actions.collection.ListContainsAction
import dev.panini.actions.comparison.CopularEqualityAction
import dev.panini.actions.comparison.CopularOrderAction
import dev.panini.core.DhatuGana
import dev.panini.core.Karaka
import dev.panini.core.Lakara
import dev.panini.core.PadaType
import dev.panini.dhatupatha.Dhatu
import dev.panini.shiksha.Samjna
import dev.panini.execution.ExpressionShape
import dev.panini.execution.OperationValueType
import dev.panini.execution.op
import dev.panini.shiksha.Accent
import dev.panini.shiksha.ItStatus
import dev.panini.shiksha.Karmatva

/** Executable Adādi root असँ भुवि. */
class AsDhatu : Dhatu(
    id = "02.0060",
    krama = 60,
    upadesha = "असँ",
    sourceSurface = "अस्",
    artha = "भुवि",
    arthaHindi = "होना, रहना",
    arthaEnglish = "to be, to exist",
    gana = DhatuGana.ADADI,
    pada = PadaType.PARASMAIPADA,
    itStatus = ItStatus.SET,
    karmatva = Karmatva.AKARMAKA,
    svara = Accent.UDATTA,
    operations = listOf(
        CopularEqualityAction.op {
            predicates(dev.panini.execution.CopularPredicate.EQUAL)
            requires(Karaka.KARTR, maximum = 1)
            requiresNominal(dev.panini.execution.NominalOperandRole.COMPARISON_STANDARD)
            triggeredBy(allowedLakaras = setOf(Lakara.LAT))
            returns(Samjna.SATYA)
        },
        CopularOrderAction.op {
            predicates(dev.panini.execution.CopularPredicate.LESS_THAN, dev.panini.execution.CopularPredicate.GREATER_THAN)
            requires(Karaka.KARTR, maximum = 1, samjnas = arrayOf(Samjna.SANKHYA),
                valueType = OperationValueType.NUMBER)
            requiresNominal(dev.panini.execution.NominalOperandRole.COMPARISON_STANDARD,
                valueType = OperationValueType.NUMBER)
            triggeredBy(allowedLakaras = setOf(Lakara.LAT))
            returns(Samjna.SATYA)
        },
        dev.panini.actions.linguistic.WordBoundaryAction.op {
            predicates(dev.panini.execution.CopularPredicate.BEGINS, dev.panini.execution.CopularPredicate.ENDS)
            requires(Karaka.KARTR, maximum = 1)     // the part that begins or ends the word
            requires(Karaka.SAMBANDHA, maximum = 1) // the word whose beginning or end it is
            triggeredBy(allowedLakaras = setOf(Lakara.LAT))
            returns(Samjna.SATYA)
        },
        ListContainsAction.op {
            requires(Karaka.KARTR, maximum = 1) // the entity whose presence is asserted
            requires(Karaka.ADHIKARANA, maximum = 1,
                valueType = OperationValueType.MEMBERS) // the collection, or kośa, in which it exists
            triggeredBy(allowedLakaras = setOf(Lakara.LAT))
            returns(Samjna.SATYA)
        },
        // यण् रामायणे अस्ति: the part occurs somewhere in the locative word.
        dev.panini.actions.linguistic.WordContainsAction.op {
            requires(Karaka.KARTR, maximum = 1, valueType = OperationValueType.TEXT)
            requires(Karaka.ADHIKARANA, maximum = 1, valueType = OperationValueType.TEXT)
            triggeredBy(allowedLakaras = setOf(Lakara.LAT))
            returns(Samjna.SATYA)
        }
    )
)
