package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.133 ऋचि तुनुघमक्षुतङ्कुत्रोरुष्याणाम्: in a ṛk तु, नु, घ, मक्षु, कु, the त that stands for थ in the second plural, words in त्र, and उरुष्य end long: आ तू न इन्द्र,
 * नू करणे, मक्षू गोमन्तम्, भरता जातवेदसम्, अत्रा गौः, उरुष्या णः. The त with a प् of its own (7.1.45) is not meant: शृणोत ग्रावाणः.
 */
object RciTunughamakshutanSutra : SamhitaDirghaSutra("6.3.133", "ऋचि तुनुघमक्षुतङ्कुत्रोरुष्याणाम्",
    "ऋचा में तु, नु, घ, मक्षु, तङ्, कु, त्र और उरुष्य का अन्तिम स्वर दीर्घ होता है।", 630133, setOf(DerivationalEnvironment.RK)) {
    private val words = setOf("तु", "नु", "घ", "मक्षु", "कु", "उरुष्य")
    private val tral = setOf("अत्र", "यत्र", "तत्र", "कुत्र", "सर्वत्र", "अन्यत्र")

    override fun fits(state: DerivationState, word: DerivationTerm, next: DerivationTerm): Boolean {
        val rupa = word.formedPadaRupa
        val tan = rupa?.lakara != null && rupa.purusha == Purusha.MADHYAMA && rupa.vacana == Vacana.BAHUVACANA &&
            word.varnas.takeLast(2) == listOf(Vyanjana.TA, Svara.A) && word.varnas.getOrNull(word.varnas.size - 3) != Svara.O
        return word.surface in words || word.surface in tral || tan
    }
}
