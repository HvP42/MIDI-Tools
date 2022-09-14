package de.vanpeeheinz.midi.blueline.reader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class BluelinePatchBankReader {
	private File file;

	public BluelinePatchBankReader(String filename) {
		file = new File(filename);
	}

	public List<Patch> process() throws IOException {
		List<Patch> returnList = new ArrayList<>();
		try (FileInputStream fos = new FileInputStream(file)) {
			byte[] bytes = new byte[512];
			for (int read = fos.read(bytes); read > 0; read = fos.read(bytes)) {
				BluelinePatchReader bluelinePatchReader = new BluelinePatchReader(bytes);
				returnList.add(bluelinePatchReader.getPatch());
			}
		}
		return returnList;
	}

}
