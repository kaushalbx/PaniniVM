package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationTerm
import dev.panini.dhatupatha.DhatuPatha

internal fun DerivationTerm.hinuRootUpadesha(): String? = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }
