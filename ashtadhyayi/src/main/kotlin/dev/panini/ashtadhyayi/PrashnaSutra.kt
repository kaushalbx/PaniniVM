package dev.panini.ashtadhyayi

import dev.panini.sutra.*

/** A sūtra that answers a question put to it: which name a word has, which number a noun takes, which tone a syllable. */
abstract class PrashnaSutra<A, R>(number: String, text: String, hindi: String, type: SutraType, action: SutraAction = SutraAction.SAMJNA, role: SutraRole = SutraRole.Samjna) : Sutra<A, R>(
    number = number, text = text, hindiExplanation = hindi, type = type, chapter = number.substringBefore('.').toInt(), pada = number.split('.')[1].toInt(),
    optional = type == SutraType.VIBHASHA, kramaValue = number.split('.').let { (a, p, n) -> a.toInt() * 100000 + p.toInt() * 10000 + n.toInt() },
    role = role, action = action, scope = SutraScope.VAKYA,
)
