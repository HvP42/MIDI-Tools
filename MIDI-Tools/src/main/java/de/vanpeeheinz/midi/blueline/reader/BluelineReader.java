package de.vanpeeheinz.midi.blueline.reader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class BluelineReader {
	private File file;
	private byte[] bytes;
	private int read;

	public BluelineReader(String string) {
		file = new File(string);
	}

	public boolean readAndStore() {
		try (FileInputStream fis = new FileInputStream(file)) {
			bytes = new byte[512];
			read = fis.read(bytes);
			return true;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}

	}

	public int getRead() {
		return read;
	}

	public byte[] getBytes() {
		return bytes.clone();
	}
}
