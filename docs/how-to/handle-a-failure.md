# Handle a failure

`अन्यथा` after an action says what to do if it fails. Here the list has no fifth member:

```pvm
एक + सुँ द्वि + औ इति जन + सुँ नाम सूची + सुँ असँ + लट् + तिप् ।
जन + ङसिँ पञ्चन् + तम + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
शून्य
```

Inside the alternate, `दोष` holds the reason. A trial (`लृङ्`) runs an action and undoes it if it fails; a cause
in the ablative (`रिक्तत्वात्`) catches only failures of that kind.

A procedure can also fail with a cause of its own: `ऊनत्व + ङसिँ न सिध् + श्यन् + लट् + तिप्` (ऊनत्वात् न सिध्यति), which the
caller handles with `अन्यथा ऊनत्व + ङसिँ …`. See [`named_failure.pvm`](../../examples/control_flow/named_failure.pvm).

Reference: [§9.4](../reference/language/08-input-conditions-loops.md),
[§19.5](../reference/language/19-further-forms.md), [§19.8](../reference/language/19-further-forms.md).
