# 6. Projects and checks

A program can bring procedures from another file of its folder, or from the [standard library](../reference/standard-library.md)
that ships with PVM. It can also state what should hold, and be run as a test:

```pvm
गणित + ङसिँ वर्गयोग + अम् आङ् + णीञ् + लोट् + सिप् ।
त्रि + शस् चतुर् + शस् च वर्गयोग + टा डुकृञ् + उ + लोट् + सिप् ततः फल + अम् कर्ण-वर्ग + ङि स्था + णिच् + लोट् + सिप् ।
कर्ण-वर्ग + सुँ पञ्चन् + विंशति + टा सम + सुँ भू + लिङ् + तिप् ।
कर्ण-वर्ग + अम् मुद्र् + णिच् + लोट् + सिप् ।
```

```text
पञ्चविंशतिः
```

- **Import** (line 1): `गणितात् वर्गयोगम् आनय`, "bring वर्गयोग from गणित". The file is the ablative.
- **Self-test** (line 3): `कर्णवर्गः पञ्चविंशत्या समः भवेत्`, "the square of the hypotenuse should be 25". The
  optative (लिङ्) says what should be; if it does not hold, the program stops with `SHOULD_HOLD`.

Three commands help while you work:

```sh
cli --test program.pvm        # run the self-tests only: "1 of 1 program(s) passed."
cli --trace program.pvm       # show each step and the sūtras that assigned its roles
cli --explain SHOULD_HOLD     # explain an error code
```

That is the language in outline. The [how-to pages](../how-to/README.md) take particular tasks further, and the
[language reference](../reference/language/README.md) has every form.
