package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya6.pada1.DhatvadehShahSahSutra
import dev.panini.ashtadhyayi.adhyaya6.pada1.NoNahSutra
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.*
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** 6.1.64 and 6.1.65 against the Dhātupāṭha: each root taught with ष् or ण् is said with the sound the sūtras give. */
class DhatvadehTest {
    @Test
    fun `the first sounds of the roots taught in ष् and ण्`() {
        val taught = DhatuPatha.all.filter { it.upadesha != "-" && it.upadesha.toVarnas().first() in setOf<Varna>(Vyanjana.SSA, Vyanjana.NNA) }
        assertTrue(taught.size > 100, "${taught.size}")
        val wrong = taught.mapNotNull { root ->
            val want = NoNahSutra.said(DhatvadehShahSahSutra.said(root.upadesha.toVarnas())).takeWhile { it is Vyanjana }
            val said = root.sourceVarnas.takeWhile { it is Vyanjana }
            if (said.take(want.size) == want.take(said.size) && said.first() == want.first()) null else "${root.id} ${root.upadesha} ${root.sourceSurface}"
        }
        assertEquals(emptyList(), wrong)
    }
}
