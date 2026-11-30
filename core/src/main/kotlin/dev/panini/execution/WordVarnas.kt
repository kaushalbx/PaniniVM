package dev.panini.execution

import dev.panini.shiksha.toDevanagari
import dev.panini.shiksha.toVarnas

/** शब्दात् वर्णान् गृहाण and its converse, वर्णान् सन्धेहि. */
object WordVarnas {
    /** A word's varṇas in order, each written alone (र्, आ, म्, अ). */
    fun of(value: SanskritValue): SanskritValue.Suchi {
        val word = value as? SanskritValue.Shabda
            ?: throw IllegalArgumentException("वर्णाः शब्दादेव गृह्यन्ते; '${value.toDisplayText()}' शब्दः न।")
        return SanskritValue.Suchi(word.text.toVarnas().map { SanskritValue.Shabda(listOf(it).toDevanagari()) }, ListMemberType.TEXT)
    }

    /**
     * 1.4.109 परः सन्निकर्षः संहिता: the varṇas in their closest contiguity are the word. They are already
     * the word's sounds, so no sandhi rule acts between them: [र्, आ, म्, अ] is राम.
     */
    fun join(value: SanskritValue): SanskritValue.Shabda {
        val members = (value as? SanskritValue.Suchi)?.items
            ?: throw IllegalArgumentException("संहितायै वर्णानां सूची अपेक्षिता; '${value.toDisplayText()}' सूची न।")
        require(members.isNotEmpty()) { "संहितायै न्यूनातिन्यूनम् एकः वर्णः अपेक्षितः।" }
        val varnas = members.flatMap { member ->
            val text = (member as? SanskritValue.Shabda)?.text
            val sounds = text?.toVarnas()
            require(sounds?.size == 1) { "सूच्याः प्रत्येकं सदस्यः एकः वर्णः भवेत्; '${member.toDisplayText()}' न।" }
            sounds!!
        }
        return SanskritValue.Shabda(varnas.toDevanagari())
    }

    /**
     * रामायणं य्-वर्णे विभज: the word divided wherever the varṇas of [at] occur, compared as varṇas (so राम् is found
     * in रामायण but राम is not). The parts keep their own varṇas in saṃhitā; an empty part (at either end, or
     * between adjacent occurrences) is not a word and is left out. A word with no occurrence is one part.
     */
    fun split(value: SanskritValue, at: SanskritValue): SanskritValue.Suchi {
        val word = (value as? SanskritValue.Shabda)?.text
            ?: throw IllegalArgumentException("विभागाय शब्दः अपेक्षितः; '${value.toDisplayText()}' शब्दः न।")
        // रामायणं तृतीये विभज: an ordinal is the place where the second part begins, so the first part is the varṇas
        // before it (रा) and the second the rest (मायण). No varṇa is consumed, unlike a varṇa named as the place.
        if (at is SanskritValue.Purana) {
            val sounds = word.toVarnas()
            require(at.value in 2..sounds.size.toLong()) {
                "विभागस्थानं ${at.word} शब्दस्य वर्णेषु (२–${sounds.size}) भवेत्; '$word' इत्यस्य ${sounds.size} वर्णाः सन्ति।"
            }
            val cut = (at.value - 1).toInt()
            return SanskritValue.Suchi(listOf(sounds.subList(0, cut), sounds.subList(cut, sounds.size))
                .map { SanskritValue.Shabda(it.toDevanagari()) }, ListMemberType.TEXT)
        }
        val point = (at as? SanskritValue.Shabda)?.text?.toVarnas()?.takeIf { it.isNotEmpty() }
            ?: throw IllegalArgumentException("विभागस्थानं वर्णः वर्णसमूहः वा भवेत्; '${at.toDisplayText()}' न।")
        val sounds = word.toVarnas()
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
