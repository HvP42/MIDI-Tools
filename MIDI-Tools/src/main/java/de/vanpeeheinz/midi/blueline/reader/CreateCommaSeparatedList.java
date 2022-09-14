package de.vanpeeheinz.midi.blueline.reader;

import java.io.IOException;
import java.util.List;

public class CreateCommaSeparatedList {

	private static enum KEYNAME {
		F4, G4, A4, H4, //
		C5, D5, E5, F5, G5, A5, H5, //
		C6, D6, E6, F6, G6, A6, H6, //
		C7, D7, E7, F7, G7, A7, NA//
	};

	public static void main(String[] args) throws IOException {

		BluelinePatchBankReader bluelinePatchBankReader = new BluelinePatchBankReader(args[0]);
		List<Patch> process = bluelinePatchBankReader.process();
		KEYNAME[] keynameValues = KEYNAME.values();
		if (!process.isEmpty()) {
			StringBuilder sb = new StringBuilder();
			sb.append("Tastennummer, Note, Bezeichnung, Details\n");
			for (int i = 0, n = process.size(); i < n; i++) {
				sb.append(String.format("%d, %s, %s, %s%n", i, keynameValues[i % keynameValues.length],
						process.get(i).patchName(), getDetails(process.get(i))));

			}
			System.out.println(sb);

		}
	}

	private static String getDetails(Patch patch) {
		return String.format("%d/%d; %d/%d; %d/%d; %d/%d; %d/%d; %d/%d; %d/%d; %d/%d; %d/%d", //
				patch.diskantMSB(), patch.diskantProgramChange()//
				, patch.chordsMSB(), patch.chordsProgramChange()//
				, patch.bass1MSB(), patch.bass1ProgramChange()//
				, patch.bass2MSB(), patch.bass2ProgramChange()//
				, patch.highMSB(), patch.highProgramChange()//
				, patch.lowMSB(), patch.lowProgramChange()//
				, patch.drumsMSB(), patch.drumsProgramChange()//
				, patch.sampleMSB(), patch.sampleProgramChange()//
				, patch.splitMSB(), patch.splitProgramChange()//
		);
	}

}
