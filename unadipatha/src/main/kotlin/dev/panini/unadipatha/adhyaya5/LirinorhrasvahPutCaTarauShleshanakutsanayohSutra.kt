package dev.panini.unadipatha.adhyaya5

import dev.panini.core.Linga
import dev.panini.unadipatha.UnadiRootPratyaya
import dev.panini.unadipatha.UnadiShabdaSutra
import dev.panini.unadipatha.UnadiWord

/** Uṇādi 5.55 लीरीङोर्ह्रस्वः पुट् च तरौ श्लेषणकुत्सनयोः: लिप्त, रिप्र. */
object LirinorhrasvahPutCaTarauShleshanakutsanayohSutra : UnadiShabdaSutra(
    number = "5.55", text = "लीरीङोर्ह्रस्वः पुट् च तरौ श्लेषणकुत्सनयोः", pratyaya = "त, र", surface = "त",
    note = "धातु को ह्रस्व और प्रत्यय को पुट् आगम होता है।",
    words = listOf(
        UnadiWord("04.0034", "ली", "लिप्त", "चिपका हुआ", setOf(Linga.PUMS, Linga.NAPUMSAKA, Linga.STRI), stem = "लि", affix = UnadiRootPratyaya("त", "प्त"), barred = setOf("7.3.84", "7.3.86"), inferred = true),
        UnadiWord("04.0033", "री", "रिप्र", "निन्दित, पाप", setOf(Linga.NAPUMSAKA), stem = "रि", affix = UnadiRootPratyaya("र", "प्र"), barred = setOf("7.3.84", "7.3.86"), inferred = true),
    ),
)
