package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.98 सुषामादिषु च: the सुषामादि words have ष्: सुषामन्, निःषामन्, दुःषामन्, सुषेध, निःषेध, दुःषेध, सुषन्धि, निःषन्धि, दुःषन्धि, सुष्ठु, दुष्ठु, गौरिषक्थ (as a name), प्रतिष्णिका, जलाषाह, नौषेचन, दुन्दुभिषेवण (the Kāśikā's list, complete).
 */
internal object SushamadishuCaSutra : ShatvaSutra("8.3.98", "सुषामादिषु च",
    "सुषामा आदि शब्दों में भी षकार होता है, जैसे सुषामा, निःषामा, दुःषेधः, सुषन्धिः, सुष्ठु, दुष्ठु।", 830098) {
    override fun site(state: DerivationState): SaSite? = sushamadi.firstNotNullOfOrNull { (left, right) ->
        state.padadiSa(named(*left.toTypedArray()), startsWithAny(right), compound = true, upasarga = true)
    } ?: if (DerivationalEnvironment.SAMJNA in state.context.environments)
        state.padadiSa(named("गौरि"), startsWithAny("सक्थ")) else null

    private val su = setOf("सु")
    private val nis = setOf("निस्", "निः", "निर्")
    private val dus = setOf("दुस्", "दुः", "दुर्")
    private val sushamadi: List<Pair<Set<String>, String>> = listOf(
        su to "साम", nis to "साम", dus to "साम", su to "सेध", nis to "सेध", dus to "सेध",
        su to "सन्धि", nis to "सन्धि", dus to "सन्धि", su to "स्थु", dus to "स्थु",
        setOf("प्रति") to "स्निका", setOf("जला") to "साह", setOf("नौ") to "सेचन", setOf("दुन्दुभि") to "सेवन",
    )
}
