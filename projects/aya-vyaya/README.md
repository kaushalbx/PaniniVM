# आय-व्यय: an account book

Reads the day-book `दिन.txt`, one entry to a line (month, person, आय or व्यय, amount), and prints what each person and each month
took in, spent and has left.

```text
./cli/build/install/cli/bin/cli --eval projects/aya-vyaya/mukhya.pvm
```

| File | What it holds |
|---|---|
| `pathana.pvm` | `विवेक`: one line taken apart into a kośa; a line that is no entry fails with its cause |
| `ganana.pvm` | `विध-योग`, `सारणी-करण` and `दर्शन`: a total of one kind, a table by any key, and its printing |
| `mukhya.pvm` | The report |

Lines that are not entries are reported and set aside, and the rest are counted. The tables by person and by month must leave the
same remainder, or the program stops (`SHOULD_HOLD`). What each person has left is written to `विवरण.txt` beside the program and read back.
