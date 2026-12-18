package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.DerivationalEnvironment
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 8.3.88 सुविनिर्दुर्भ्यः सुपिसूतिसमाः: after सु, वि, निर्, दुर् the स् of सुप् (स्वप् after samprasāraṇa), सूति and सम becomes ष्: सुषुप्तः, सुषूतिः, विषमम्, दुःषमम्.
 */
internal object SuvinirdurbhyahSupisutisamahSutra : ShatvaSutra("8.3.88", "सुविनिर्दुर्भ्यः सुपिसूतिसमाः",
    "सु, वि, निर् और दुर् के बाद सुप् (स्वप् का सम्प्रसारण रूप), सूति और सम के सकार को षकार होता है, जैसे सुषुप्तः, सुषूतिः, विषमम्, दुःषमम्।", 830088) {
    override fun site(state: DerivationState): SaSite? =
        state.padadiSa(named("सु", "वि", "निस्", "निः", "निर्", "दुस्", "दुः", "दुर्"), startsWithAny("सुप", "सूति", "सम"), compound = true, upasarga = true)
}
