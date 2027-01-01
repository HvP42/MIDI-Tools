# Copilot instructions

## Build and test

The Gradle project is under `MIDI-Tools/`; run all build commands from that directory:

```bash
cd MIDI-Tools
./gradlew test
./gradlew build
./gradlew classes
```

- This project uses the Gradle 9.9.4 wrapper and a Java 25 toolchain.
- Use JDK 25 to build and test the project.
- Run one test class:

```bash
./gradlew test --tests 'de.vanpeeheinz.midi.blueline.reader.BluelinePatchReaderTest'
./gradlew test --tests 'de.vanpeeheinz.midi.blueline.reader.BluelinePatchBankReaderTest'
./gradlew test --tests 'de.vanpeeheinz.midi.blueline.reader.PatchCsvExporterTest'
```

- Test reports are written under `MIDI-Tools/build/reports/tests/test/`.
- No separate lint or formatting task is configured.

## Architecture

This is a small Java library/CLI for reading and exporting Roland Blueline patch data. The repository has a nested root layout: Gradle build files are in `MIDI-Tools/`, and source sets are under `MIDI-Tools/src/`.

The binary format pipeline is:

1. `BluelinePatchReader` reads one 512-byte `.ptc` patch file or wraps an existing 512-byte buffer.
2. `Patch` is the normalized record for one patch, including patch name and MIDI MSB/LSB/program-change values.
3. `BluelinePatchBankReader` repeatedly reads 512-byte records from a `.bnk` file and returns a `List<Patch>`.
4. `CreateCommaSeparatedList` is the executable entry point: without arguments it opens the GUI; with a bank filename as the first argument it prints CSV to stdout.

The main package is `de.vanpeeheinz.midi.blueline.reader`. Tests use JUnit Jupiter and AssertJ. Test fixtures are the binary `.ptc` and `.bnk` files in `src/test/resources/de/vanpeeheinz/midi/blueline/reader/`.

The `lib/` directory is a separate Eclipse/Gradle-generated library sample and is not included by the root `settings.gradle`. When changing or testing the Blueline reader, work in the root `MIDI-Tools/src` and `MIDI-Tools/build.gradle` tree.

## Repository conventions

- Patch format offsets are centralized as named constants in `BluelinePatchReader`; preserve the fixed 512-byte record size and hexadecimal byte positions when interpreting or changing the format.
- The patch name is decoded with ISO-8859-2 and is the first 12 bytes of a patch record.
- `Patch` uses Java record accessors such as `patchName()` and `diskantMSB()` rather than conventional JavaBean getters.
- Byte values read from binary patch data may be signed Java `byte` values. Assert and transform values with that representation in mind.
- Binary fixtures belong under `src/test/resources` and tests should load them via `getClass().getResource(...)` rather than relying on a working-directory-relative path.
