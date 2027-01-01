package de.vanpeeheinz.midi.blueline.reader;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.StringWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class PatchCsvExporterTest {
	@TempDir
	Path temporaryDirectory;

	@Test
	void exportsNineSeparateChannelColumnsAndEscapesPatchNames() throws Exception {
		Patch patch = new Patch("Patch, \"one\"", //
				(byte) 1, (byte) 0, (byte) 3, //
				(byte) 4, (byte) 0, (byte) 6, //
				(byte) 7, (byte) 0, (byte) 9, //
				(byte) 10, (byte) 0, (byte) 12, //
				(byte) 13, (byte) 0, (byte) 15, //
				(byte) 16, (byte) 0, (byte) 18, //
				(byte) 19, (byte) 0, (byte) 21, //
				(byte) 22, (byte) 0, (byte) 24, //
				(byte) 25, (byte) 0, (byte) 27);
		StringWriter writer = new StringWriter();

		PatchCsvExporter.writeCsv(List.of(patch), writer);

		assertThat(writer.toString()).isEqualTo(
				"Tastennummer,Note,Bezeichnung,Discant1,Chords,Bass1,Bass2,D2/Hi,D3/Lo,Drums,Sample,D4/Split\n"
						+ "0,F4,\"Patch, \"\"one\"\"\",1/3,4/6,7/9,10/12,13/15,16/18,19/21,22/24,25/27\n");
	}

	@Test
	void overwritesAnExistingCsvFileDuringBankExport() throws Exception {
		Path input = Path.of(getClass().getResource("Example.bnk").toURI());
		Path output = temporaryDirectory.resolve("existing.csv");
		Files.writeString(output, "alter Inhalt");

		int patchCount = PatchBankExportFrame.exportPatchBank(input, output);

		assertThat(patchCount).isPositive();
		assertThat(Files.readString(output))
				.startsWith("Tastennummer,Note,Bezeichnung");
		assertThat(Files.readString(output)).doesNotContain("alter Inhalt");
	}

	@Test
	void exportsToDefaultCsvWhenOutputPathIsADirectory() throws Exception {
		Path input = Path.of(getClass().getResource("Example.bnk").toURI());

		int patchCount = PatchBankExportFrame.exportPatchBank(input, temporaryDirectory);

		assertThat(patchCount).isPositive();
		assertThat(Files.readString(temporaryDirectory.resolve("patches.csv")))
				.startsWith("Tastennummer,Note,Bezeichnung");
	}
}
