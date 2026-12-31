package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.KrtAffixSutra
import dev.panini.ashtadhyayi.KrtAsk
import dev.panini.derivation.DerivationalMeaning

/**
 * 3.1.134 नन्दिग्रहिपचादिभ्यो ल्युणिन्यचः: नन्दन, रमण; ग्राहिन्, स्थायिन्; पच, चर, देव.
 *
 * It speaks where the speaker states the affix. By अज्विधिः सर्वधातुभ्यः (Kāśikā) अच् is for every root, but a root of 3.1.135–3.1.144 has the क or ण of its own
 * sūtra, an affix of the same shape (3.1.94), unless पचादि lists it: देव, कोप, नर्त, दर्श. दरिद्रा has अच् and not ण, since its आ is gone before the affix is
 * chosen (6.4.114, vārttika): दरिद्र. याच् and the rest have णिनि with नञ् only: अयाचिन्, अव्याहारिन्, अवादिन्; and so a root
 * in a vowel whose agent has no mind (अचित्तकर्तृक, gaṇa): अकारिन्, अहारिन्, अविनायिन्.
 */
object NandigrahipacadibhyoLyuninyacahSutra : KrtAffixSutra(
    "3.1.134", "नन्दिग्रहिपचादिभ्यो ल्युणिन्यचः",
    "कर्तृ अर्थ में नन्द्यादि, ग्रह्यादि और पचादि से क्रमशः ल्यु, णिनि और अच् प्रत्यय होते हैं।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ल्यु", "णिनिँ", "अच्"),
) {
    override fun applies(it: KrtAsk) = when (it.affix) {
        "ल्यु" -> nandyadi(it)
        "णिनिँ" -> !it.nic && (it.upapada == null && grahyadi(it) || it.up("नञ्") && denied(it))
        "अच्" -> pacadi(it) || it.upapada == null && !ownSutra(it)
        else -> false
    }

    override fun affixesFor(ask: KrtAsk) = listOfNotNull(ask.affix)

    /** नन्दिवाशिमदिदूषिसाधिवर्धिशोभिरोचिभ्यो ण्यन्तेभ्यः, सहितपिदमेः, and the words read after them. */
    private fun nandyadi(it: KrtAsk) = if (it.nic) it.upapada == null && it.pres.isEmpty() && it.root("नन्द्", "वाश्", "मद्", "दुष्", "साध्", "वृध्", "शुभ्", "रुच्") || it.pre == "वि" && it.root("भी")
        else it.upapada == null && (it.pres.isEmpty() && it.root("सह्", "तप्", "दम्", "जल्प्", "रम्", "दृप्", "यु", "लू") || it.pre == "सम्" && it.root("क्रन्द्", "कृष्", "हृष्")) ||
            it.pres.isEmpty() && (it.up("कुल", "शत्रु") && it.root("दम्") || it.up("मधु") && it.root("सूद्") || it.up("जन") && it.root("अर्द्"))

    /** याचिव्याहृसंव्याहृव्रजवदवसां प्रतिषिद्धानाम्, अचामचित्तकर्तृकाणाम्. The speaker says that the agent has no mind. */
    private fun denied(it: KrtAsk) = when (it.pres) {
        emptyList<String>() -> it.root("याच्", "व्रज्", "वद्", "वस्")
        listOf("वि", "आङ्"), listOf("सम्", "वि", "आङ्") -> it.root("हृ")
        else -> false
    } || it.says(dev.panini.derivation.DerivationalEnvironment.ACITTA) && (it.endsInI || it.endsInVowelNotR || it.root("कृ", "हृ"))

    /** 6.3.73 takes the न् of नञ्. */
    override fun upapadaForm(ask: KrtAsk): String? = if (ask.up("नञ्")) "अ" else null

    private fun grahyadi(it: KrtAsk) = when (it.pre) {
        null -> it.pres.isEmpty() && it.root("ग्रह्", "स्था", "मन्त्र्")
        "उत्", "उद्" -> it.root("सह्", "दस्", "भास्")
        "सम्" -> it.root("मृद्")
        "नि" -> it.root("रक्ष्", "श्रु", "वस्", "वप्", "शो")
        "वि" -> it.root("शी", "सि")
        "अभि", "परि" -> it.root("भू")
        "अप" -> it.root("राध्")
        "उप" -> it.root("रुध्")
        else -> false
    }

    /** The roots of पचादि that a later sūtra would claim, and those that are read there with an upapada. */
    private fun pacadi(it: KrtAsk) = it.pres.isEmpty() && (it.upapada == null && (it.root("दिव्", "मुद्", "मिष्", "कुप्", "मिध्", "नृत्", "दृश्", "सूद्", "दरिद्रा") || it.root("चल्", "पत्")) ||
        it.up("श्वन्") && it.root("पच्") || it.up("जार") && it.root("भृ"))

    /** 3.1.135–3.1.144 name the root. */
    private fun ownSutra(it: KrtAsk) = !it.nic && (it.endsInA || it.root("प्री", "कॄ", "भू", "ग्रह्", "दु", "नी") || it.isJvaladi || it.isIgupadha)
}
