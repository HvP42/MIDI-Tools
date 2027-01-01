package de.vanpeeheinz.midi.blueline.reader;

import java.io.IOException;
import java.io.Writer;
import java.util.List;

final class PatchCsvExporter {
	private static final String[] HEADERS = { "Tastennummer", "Note", "Bezeichnung", "Discant1", "Chords", "Bass1",
			"Bass2", "D2/Hi", "D3/Lo", "Drums", "Sample", "D4/Split" };
	private static final String[] KEY_NAMES = { "F4", "G4", "A4", "H4", "C5", "D5", "E5", "F5", "G5", "A5", "H5",
			"C6", "D6", "E6", "F6", "G6", "A6", "H6", "C7", "D7", "E7", "F7", "G7", "A7", "NA" };

	private PatchCsvExporter() {
	}

	static void writeCsv(List<Patch> patches, Writer writer) throws IOException {
		writeRow(writer, HEADERS);
		for (int i = 0; i < patches.size(); i++) {
			Patch patch = patches.get(i);
			writeRow(writer, Integer.toString(i), KEY_NAMES[i % KEY_NAMES.length], patch.patchName(),
					channel(patch.diskantMSB(), patch.diskantProgramChange()),
					channel(patch.chordsMSB(), patch.chordsProgramChange()),
					channel(patch.bass1MSB(), patch.bass1ProgramChange()),
					channel(patch.bass2MSB(), patch.bass2ProgramChange()),
					channel(patch.highMSB(), patch.highProgramChange()),
					channel(patch.lowMSB(), patch.lowProgramChange()),
					channel(patch.drumsMSB(), patch.drumsProgramChange()),
					channel(patch.sampleMSB(), patch.sampleProgramChange()),
					channel(patch.splitMSB(), patch.splitProgramChange()));
		}
	}

	private static String channel(byte msb, byte programChange) {
		return msb + "/" + programChange;
	}

	private static void writeRow(Writer writer, String... values) throws IOException {
		for (int i = 0; i < values.length; i++) {
			if (i > 0) {
				writer.write(',');
			}
			writeField(writer, values[i]);
		}
		writer.write('\n');
	}

	private static void writeField(Writer writer, String value) throws IOException {
		if (value.indexOf(',') >= 0 || value.indexOf('"') >= 0 || value.indexOf('\n') >= 0
				|| value.indexOf('\r') >= 0) {
			writer.write('"');
			writer.write(value.replace("\"", "\"\""));
			writer.write('"');
		} else {
			writer.write(value);
		}
	}
}
