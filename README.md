This Java tool reads Roland Blueline patch-bank data and exports it as CSV. Run
`CreateCommaSeparatedList` without arguments to open the graphical interface,
choose a `.bnk` input file and select the CSV output location. The export lists
each patch's key, note, name, and the channels Discant1, Chords, Bass1, Bass2,
D2/Hi, D3/Lo, Drums, Sample, and D4/Split in separate columns.

The project requires Java 25; use the included Gradle wrapper to build and test.

The command-line mode remains available by passing a bank filename as the first
argument; it writes the CSV to standard output.
