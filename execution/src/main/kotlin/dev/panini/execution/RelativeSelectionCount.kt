package dev.panini.execution

import dev.panini.core.Vacana

class RelativeCountException(val diagnostic: ExecutionDiagnostic) : IllegalArgumentException(diagnostic.message)

/** What यद् of this number selects: यः the one member, यौ the two, ये the list. Any other count is an error. */
fun relativeSelection(selected: SanskritValue.Suchi, number: Vacana): SanskritValue {
    val count = selected.items.size
    return when {
        number == Vacana.EKAVACANA && count == 1 -> selected.items.single()
        number == Vacana.DVIVACANA && count == 2 || number == Vacana.BAHUVACANA -> selected
        else -> throw RelativeCountException(CollectionDiagnostics.selectionCount(number == Vacana.DVIVACANA, count))
    }
}
