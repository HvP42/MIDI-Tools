package de.vanpeeheinz.midi.blueline.reader;

import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;

import javax.swing.SwingUtilities;

public class CreateCommaSeparatedList {

	public static void main(String[] args) throws IOException {
		if (args.length == 0) {
			SwingUtilities.invokeLater(PatchBankExportFrame::new);
			return;
		}

		BluelinePatchBankReader bluelinePatchBankReader = new BluelinePatchBankReader(args[0]);
		List<Patch> process = bluelinePatchBankReader.process();
		OutputStreamWriter writer = new OutputStreamWriter(System.out, StandardCharsets.UTF_8);
		PatchCsvExporter.writeCsv(process, writer);
		writer.flush();
	}

}
