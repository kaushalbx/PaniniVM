package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.38 देवब्रह्मणोरनुदात्तः: but in देवा ब्रह्माणः of that call it becomes anudātta. */
object DevabrahmanorAnudattahSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.38", "देवब्रह्मणोरनुदात्तः",
    "सुब्रह्मण्या में देव और ब्रह्मन् के स्वरित का अनुदात्त होता है।", SutraType.APAVADA, SutraAction.ADESHA, SutraRole.Vidhi) {
    fun names(vakya: PathaVakya, word: Int) = vakya.words[word] == "देवाः" && vakya.words.getOrNull(word + 1) == "ब्रह्माणः" || vakya.words[word] == "ब्रह्माणः" && vakya.words.getOrNull(word - 1) == "देवाः"

    override fun matches(context: PathaVakya) = context.says(PathaSense.SUBRAHMANYA) && context.words.indices.any { names(context, it) }

    override fun apply(context: PathaVakya) = context.map { word, _, tone, _ -> if (tone == PathaSvara.SVARITA && names(context, word)) PathaSvara.ANUDATTA else tone }
}
