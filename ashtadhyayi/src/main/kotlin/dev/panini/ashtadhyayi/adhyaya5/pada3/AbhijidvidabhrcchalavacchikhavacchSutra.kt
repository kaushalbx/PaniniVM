package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.118 अभिजिद्विदभृच्छालावच्छिखावच्छमीवदूर्णावच्छ्रुमदणो यञ्: आभिजित्य, वैदभृत्य, शालावत्य, शैखावत्य, शामीवत्य, और्णावत्य. */
object AbhijidvidabhrcchalavacchikhavacchSutra : TaddhitaAffixSutra(
    "5.3.118", "अभिजिद्विदभृच्छालावच्छिखावच्छमीवदूर्णावच्छ्रुमदणो यञ्",
    "आभिजित, वैदभृत, शालावत, शैखावत से सूत्र के अर्थ में यञ् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("यञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("आभिजित", "वैदभृत", "शालावत", "शैखावत", "शामीवत", "और्णावत", "श्रौमत") && state.says(DerivationalEnvironment.GOTRA)
}
