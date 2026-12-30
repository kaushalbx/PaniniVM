package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.core.Prayoga

/** 1.3.13 भावकर्मणोः: क्रियते कटः, सुप्यते भवता: the passive and the impersonal. */
object BhavakarmanohSutra : PadaSutra("1.3.13", "भावकर्मणोः",
    "भाव और कर्म में लकार के स्थान पर आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.prayoga != Prayoga.KARTARI }
}
