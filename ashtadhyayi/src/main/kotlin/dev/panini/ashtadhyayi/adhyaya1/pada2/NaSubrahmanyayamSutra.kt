package dev.panini.ashtadhyayi.adhyaya1.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 1.2.37 न सुब्रह्मण्यायां स्वरितस्य तूदात्तः: not so the सुब्रह्मण्या call, where a svarita becomes udātta: सुब्रह्मण्यो३मिन्द्रागच्छ. */
object NaSubrahmanyayamSutra : PrashnaSutra<PathaVakya, PathaVakya>("1.2.37", "न सुब्रह्मण्यायां स्वरितस्य तूदात्तः",
    "सुब्रह्मण्या में एकश्रुति नहीं होती, स्वरित का उदात्त होता है।", SutraType.APAVADA, SutraAction.ADESHA, SutraRole.Vidhi) {
    override fun matches(context: PathaVakya) = context.says(PathaSense.SUBRAHMANYA)

    override fun apply(context: PathaVakya) = context.map { word, _, tone, _ -> if (tone == PathaSvara.SVARITA && !DevabrahmanorAnudattahSutra.names(context, word)) PathaSvara.UDATTA else tone }
}
