package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals

/** Root names with इक् keep their upadhā, as Pāṇini writes them: वञ्चेः (7.3.63), गमेः (7.2.58), जनि (7.3.35). */
class RootNameIkTest {
    private fun name(root: String) =
        (KrdantaEngine().deriveSourceStem(root, "इक्") as KrdantaSourceStem.Productive).surface

    @Test fun vanchiKeepsNasal() = assertEquals("वञ्चि", name("वन्चुँ"))
    @Test fun gamiKeepsUpadha() = assertEquals("गमि", name("गमॢँ"))
    @Test fun janiKeepsUpadha() = assertEquals("जनि", name("जनीँ"))
}
