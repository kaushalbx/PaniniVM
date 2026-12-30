package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.17 शब्दवैरकलहाभ्रकण्वमेघेभ्यः करणे: शब्दायते, वैरायते, कलहायते; सुदिनायते, दुर्दिनायते, नीहारायते by a vārttika. */
object ShabdavairakalahabhraSutra : NamadhatuSutra(
    "3.1.17", "शब्दवैरकलहाभ्रकण्वमेघेभ्यः करणे",
    "शब्द, वैर, कलह, अभ्र, कण्व, मेघ से करने अर्थ में क्यङ् होता है।",
    DerivationalMeaning.NAMA_KARANA, "क्यङ्",
) {
    override fun takes(stem: String, context: DerivationState) = stem in setOf("शब्द", "वैर", "कलह", "अभ्र", "कण्व", "मेघ", "सुदिन", "दुर्दिन", "नीहार", "अटा", "अट्टा", "शीका", "कोटा", "पोटा", "सोटा", "प्रुष्टा", "प्लुष्टा")
}
