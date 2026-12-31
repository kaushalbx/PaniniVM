package dev.panini.execution

import dev.panini.core.DhatuGana
import dev.panini.core.PadaType
import dev.panini.dhatupatha.Dhatu
import dev.panini.ganapatha.KandvadiRoots
import dev.panini.shiksha.Karmatva

/** The roots of the कण्ड्वादि gaṇa as the analysis of a sentence sees them: असु + यक् in असूयति. They are roots by 3.1.32 and no entries of the Dhātupāṭha. */
object KandvadiVerbs {
    private val roots = java.util.concurrent.ConcurrentHashMap<String, Dhatu>()

    fun root(stem: String, sanadi: List<String>): Dhatu? {
        if (sanadi != listOf(KandvadiRoots.YAK)) return null
        val listed = KandvadiRoots.find(stem) ?: return null
        return roots.getOrPut(listed.upadesha) {
            Dhatu(id = "यक्.${listed.upadesha}", krama = 0, upadesha = listed.upadesha, sourceSurface = listed.upadesha.removeSuffix("ञ्").removeSuffix("ङ्"), artha = listed.artha,
                arthaHindi = listed.artha, arthaEnglish = listed.english, gana = DhatuGana.BHVADI,
                pada = if (listed.takesBothPadas) PadaType.UBHAYAPADA else if (listed.isAtmanepadin) PadaType.ATMANEPADA else PadaType.PARASMAIPADA,
                karmatva = if (listed.takesObject) Karmatva.SAKARMAKA else Karmatva.AKARMAKA)
        }
    }
}
