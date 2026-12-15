package dev.panini.execution

import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas

/** शब्दात् वर्णान् गृहाण and its converse, वर्णान् सन्धेहि. */
object WordVarnas {
    private const val PADA = "पद"

    /**
     * The varṇas of [text], or a plain error when it is not Devanāgarī Sanskrit: a value name such as प्रथम-शब्द
     * that was never given a word, or text with a hyphen, digit or Latin letter, has no varṇas to take.
     */
    private fun varnasOf(text: String) = try { text.toVarnas() } catch (error: IllegalStateException) {
        throw IllegalArgumentException("$text इत्यस्य वर्णाः न गृह्यन्ते: एषः संस्कृतशब्दः न। (Not a Sanskrit word; a value name that holds no word has no varṇas.)", error)
    }

    /** A word's varṇas in order, each written alone (र्, आ, म्, अ). */
    fun of(value: SanskritValue): SanskritValue.Suchi {
        val word = value as? SanskritValue.Shabda
            ?: throw IllegalArgumentException("वर्णाः शब्दादेव गृह्यन्ते; '${value.toDisplayText()}' शब्दः न।")
        return SanskritValue.Suchi(varnasOf(word.text).map { SanskritValue.Shabda(listOf(it).toDevanagari()) }, ListMemberType.TEXT)
    }

    /**
     * 1.4.109 परः सन्निकर्षः संहिता: the varṇas in their closest contiguity are the word. They are already
     * the word's sounds, so no sandhi rule acts between them: [र्, आ, म्, अ] is राम.
     *
     * A list of words, when some member is more than one varṇa, is joined as coordinated words are (रामम् अवतारं च
     * सन्धेहि): each word with the next by sandhi, through [joinWords]. Every member must then be a word.
     */
    fun join(value: SanskritValue, joinWords: ((String, String) -> String)? = null): SanskritValue.Shabda {
        val members = (value as? SanskritValue.Suchi)?.items
            ?: throw IllegalArgumentException("संहितायै वर्णानां सूची अपेक्षिता; '${value.toDisplayText()}' सूची न।")
        require(members.isNotEmpty()) { "संहितायै न्यूनातिन्यूनम् एकः वर्णः अपेक्षितः।" }
        val words = members.map { (it as? SanskritValue.Shabda)?.text }
        if (joinWords != null && words.all { it != null } && words.any { varnasOf(it!!).size > 1 }) {
            return SanskritValue.Shabda(words.map { it!! }.reduce(joinWords))
        }
        val varnas = members.flatMap { member ->
            val text = (member as? SanskritValue.Shabda)?.text
            val sounds = text?.let(::varnasOf)
            require(sounds?.size == 1) { "सूच्याः प्रत्येकं सदस्यः एकः वर्णः भवेत्; '${member.toDisplayText()}' न।" }
            sounds!!
        }
        return SanskritValue.Shabda(varnas.toDevanagari())
    }

    /** यण् रामायणे अस्ति: whether [part] occurs anywhere in [whole], compared as varṇas. */
    fun contains(whole: SanskritValue, part: SanskritValue): Boolean {
        val wholeVarnas = of(whole).items.map { it.toDisplayText() }
        val partVarnas = of(part).items.map { it.toDisplayText() }
        return partVarnas.isNotEmpty() && partVarnas.size <= wholeVarnas.size && wholeVarnas.windowed(partVarnas.size).any { it == partVarnas }
    }

    /**
     * रामायणे य्-वर्णस्य व्-वर्णम् आदिश: [adesha] in place of every occurrence of [sthanin] in [value] (1.1.49 षष्ठी
     * स्थानेयोगा), compared as varṇas and scanned left to right without overlap. The varṇas stay in saṃhitā, so no
     * sandhi acts at the seams. A word without the sthānin is returned as it is.
     */
    fun substitute(value: SanskritValue, sthanin: SanskritValue, adesha: SanskritValue): SanskritValue.Shabda {
        val word = (value as? SanskritValue.Shabda)?.text
            ?: throw IllegalArgumentException("आदेशाय शब्दः अपेक्षितः; '${value.toDisplayText()}' शब्दः न।")
        val from = (sthanin as? SanskritValue.Shabda)?.text?.let(::varnasOf)?.takeIf { it.isNotEmpty() }
            ?: throw IllegalArgumentException("स्थानी वर्णः वर्णसमूहः वा भवेत्; '${sthanin.toDisplayText()}' न।")
        val to = (adesha as? SanskritValue.Shabda)?.text?.let(::varnasOf)?.takeIf { it.isNotEmpty() }
            ?: throw IllegalArgumentException("आदेशः वर्णः वर्णसमूहः वा भवेत्; '${adesha.toDisplayText()}' न।")
        val sounds = varnasOf(word)
        val result = mutableListOf<dev.panini.shiksha.Varna>()
        var index = 0
        while (index < sounds.size) {
            if (index + from.size <= sounds.size && sounds.subList(index, index + from.size) == from) {
                result += to
                index += from.size
            } else result += sounds[index++]
        }
        return SanskritValue.Shabda(result.toDevanagari())
    }

    /**
     * रामायणं य्-वर्णे विभज: the word divided wherever the varṇas of [at] occur, compared as varṇas (so राम् is found
     * in रामायण but राम is not). The parts keep their own varṇas in saṃhitā; an empty part (at either end, or
     * between adjacent occurrences) is not a word and is left out. A word with no occurrence is one part.
     */
    fun split(value: SanskritValue, at: SanskritValue): SanskritValue.Suchi {
        val word = (value as? SanskritValue.Shabda)?.text
            ?: throw IllegalArgumentException("विभागाय शब्दः अपेक्षितः; '${value.toDisplayText()}' शब्दः न।")
        // पङ्क्तिं पदेषु विभज: पद is a saṃjñā (1.4.14 सुप्तिङन्तं पदम्), so as the place of division its name denotes the
        // padas, not its own varṇas (1.1.68 स्वं रूपं शब्दस्याशब्दसंज्ञा): a line is divided into the words written in it.
        if ((at as? SanskritValue.Shabda)?.text == PADA) {
            return SanskritValue.Suchi(word.split(Regex("\\s+")).filter { it.isNotEmpty() }.map { SanskritValue.Shabda(it) },
                ListMemberType.TEXT)
        }
        // रामायणं तृतीये विभज: an ordinal is the place where the second part begins, so the first part is the varṇas
        // before it (रा) and the second the rest (मायण). No varṇa is consumed, unlike a varṇa named as the place.
        if (at is SanskritValue.Purana) {
            val sounds = varnasOf(word)
            require(at.value in 2..sounds.size.toLong()) {
                "विभागस्थानं ${at.word} शब्दस्य वर्णेषु (२–${sounds.size}) भवेत्; '$word' इत्यस्य ${sounds.size} वर्णाः सन्ति।"
            }
            val cut = (at.value - 1).toInt()
            return SanskritValue.Suchi(listOf(sounds.subList(0, cut), sounds.subList(cut, sounds.size))
                .map { SanskritValue.Shabda(it.toDevanagari()) }, ListMemberType.TEXT)
        }
        val point = (at as? SanskritValue.Shabda)?.text?.let(::varnasOf)?.takeIf { it.isNotEmpty() }
            ?: throw IllegalArgumentException("विभागस्थानं वर्णः वर्णसमूहः वा भवेत्; '${at.toDisplayText()}' न।")
        val sounds = varnasOf(word)
        val parts = mutableListOf<List<dev.panini.shiksha.Varna>>()
        var start = 0
        var index = 0
        while (index <= sounds.size - point.size) {
            if (sounds.subList(index, index + point.size) == point) {
                parts += sounds.subList(start, index)
                index += point.size
                start = index
            } else index++
        }
        parts += sounds.subList(start, sounds.size)
        return SanskritValue.Suchi(parts.filter { it.isNotEmpty() }.map { SanskritValue.Shabda(it.toDevanagari()) },
            ListMemberType.TEXT)
    }
}
