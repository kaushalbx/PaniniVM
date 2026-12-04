package dev.panini.execution

import dev.panini.core.Lakara

object DispositionResolver {
    /** लिट्, लङ्, लुङ्: 3.2.110, 3.2.111 and 3.2.115 give them past time (भूते). */
    val PAST_LAKARAS = setOf(Lakara.LIT, Lakara.LANG, Lakara.LUNG)

    fun resolve(ukti: ExecutableUkti): ExecutionDisposition = when (ukti.prayojana) {
        VakyaPrayojana.AJNA -> if (ukti.polarity == Polarity.NEGATIVE) ExecutionDisposition.CONSTRAIN else ExecutionDisposition.EXECUTE
        VakyaPrayojana.PRARTHANA -> if (ukti.polarity == Polarity.NEGATIVE) ExecutionDisposition.CONSTRAIN else ExecutionDisposition.REQUEST_EXECUTION
        VakyaPrayojana.PRASHNA -> ExecutionDisposition.QUERY
        // A positive statement in past time asserts an action already done: recall it.
        VakyaPrayojana.VIDHANA -> if (ukti.lakara in PAST_LAKARAS && ukti.polarity == Polarity.POSITIVE)
            ExecutionDisposition.RECALL else ExecutionDisposition.DECLARE
        VakyaPrayojana.NISHEDHA -> ExecutionDisposition.CONSTRAIN
        VakyaPrayojana.ASHAMSA -> ExecutionDisposition.DESIRE
        VakyaPrayojana.ANUMATI -> ExecutionDisposition.GRANT
        VakyaPrayojana.NIMANTRANA -> ExecutionDisposition.OFFER
    }
}
