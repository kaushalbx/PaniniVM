package dev.panini.execution

import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.SubantaPada

/**
 * A value brought from another file: `उपकरण + ङसिँ सीमाङ्क + अम् आङ् + णीञ् + लोट् + सिप्` (उपकरणात् सीमाङ्कम् आनय). The sentence
 * that sets it in that file, and the ones that set what it is worked out from, stand at the head of the program in place of
 * the import; nothing else of the file runs. A name the file sets more than once has no one value to bring.
 */
object SharedValues {
    /** The setting sentences that [wanted] needs, in written order; [refuse] is told what is wrong when there are none. */
    fun bring(statements: List<PvmScriptStatement>, wanted: Collection<String>, fileName: String, refuse: (String) -> Nothing): List<PvmScriptStatement.Sentence> {
        val setters = statements.filterIsInstance<PvmScriptStatement.Sentence>().map { it to names(it) }.filter { it.second.isNotEmpty() }
        val byName = setters.flatMap { (sentence, names) -> names.map { it to sentence } }.groupBy({ it.first }, { it.second })
        val needed = mutableSetOf<PvmScriptStatement.Sentence>()
        fun need(name: String) {
            val setting = byName[name].orEmpty()
            when (setting.size) {
                0 -> refuse("$fileName has no procedure or value $name.")
                1 -> Unit
                else -> refuse("$fileName sets $name ${setting.size} times; only a name set once can be brought.")
            }
            if (needed.add(setting.single())) words(setting.single().text).map { it.substringBefore('+') }
                .filter { it != name && it in byName }.distinct().forEach(::need)
        }
        wanted.forEach(::need)
        return setters.map { it.first }.filter { it in needed }
    }

    /** The names the sentence sets: X भवतु, … इति X नाम सूची अस्ति, … X-इत्यस्मिन् स्थापय, and a change of a name's value. */
    private fun names(sentence: PvmScriptStatement.Sentence): Set<String> = buildSet {
        val words = words(sentence.text)
        words.forEachIndexed { at, word ->
            if (word.startsWith("स्था+णिच्+") && words.getOrNull(at - 1)?.endsWith("+ङि") == true) add(words[at - 1].substringBefore('+'))
        }
        val named = words.indexOf("इति")
        if (named > 0 && words.last() == "असँ+लट्+तिप्" && words.getOrNull(named + 1)?.endsWith("+सुँ") == true)
            add(words[named + 1].substringBefore('+'))
        val invocation = sentence.program as? Invocation ?: return@buildSet
        NaturalUpdate.placing(invocation)?.vakya?.padas?.filterIsInstance<SubantaPada>()
            ?.firstOrNull { it.sup.affixCandidates == listOf(dev.panini.core.SupAffix.NGI) }?.pratipadika?.referenceKey()?.let(::add)
        NestedData.change(invocation, emptySet())?.path?.owner?.let { it as? SubantaPada }?.pratipadika?.referenceKey()?.let(::add)
    }

    private fun words(sentence: String): List<String> =
        sentence.trim().removeSuffix("।").replace(Regex("\\s*\\+\\s*"), "+").trim().split(Regex("\\s+"))
}
