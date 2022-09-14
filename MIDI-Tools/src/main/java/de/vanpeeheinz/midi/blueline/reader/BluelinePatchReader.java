package de.vanpeeheinz.midi.blueline.reader;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;

public class BluelinePatchReader {
	private static final int PATCHNAME_LENGTH = 12;
	//
	private static final int DISKANT_MSB_POS = 0x16;
	private static final int DISKANT_LSB_POS = 0x17;
	private static final int DISKANT_PROGRAM_CHANGE_POS = 0x18;
	//
	private static final int CHORDS_MSB_POS = 0x46;
	private static final int CHORDS_LSB_POS = 0x47;
	private static final int CHORDS_PROGRAM_CHANGE_POS = 0x48;
	//
	private static final int BASS1_MSB_POS = 0x76;
	private static final int BASS1_LSB_POS = 0x77;
	private static final int BASS1_PROGRAM_CHANGE_POS = 0x78;
	//
	private static final int BASS2_MSB_POS = 0xa6;
	private static final int BASS2_LSB_POS = 0xa7;
	private static final int BASS2_PROGRAM_CHANGE_POS = 0xa8;
	//
	private static final int HIGH_MSB_POS = 0xd6;
	private static final int HIGH_LSB_POS = 0xd7;
	private static final int HIGH_PROGRAM_CHANGE_POS = 0xd8;
	//
	private static final int LOW_MSB_POS = 0x106;
	private static final int LOW_LSB_POS = 0x107;
	private static final int LOW_PROGRAM_CHANGE_POS = 0x108;
	//
	private static final int DRUMS_MSB_POS = 0x136;
	private static final int DRUMS_LSB_POS = 0x137;
	private static final int DRUMS_PROGRAM_CHANGE_POS = 0x138;
	//
	private static final int SAMPLE_MSB_POS = 0x166;
	private static final int SAMPLE_LSB_POS = 0x167;
	private static final int SAMPLE_PROGRAM_CHANGE_POS = 0x168;
	//
	private static final int SPLIT_MSB_POS = 0x196;
	private static final int SPLIT_LSB_POS = 0x197;
	private static final int SPLIT_PROGRAM_CHANGE_POS = 0x198;
	//
	private File file;
	private byte[] bytes;
	private int read;

	public BluelinePatchReader(String string) {
		file = new File(string);
	}

	public BluelinePatchReader(byte[] bytes) {
		this.bytes = bytes.clone();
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

	public Patch getPatch() {
		byte[] patchNameBytes = Arrays.copyOf(bytes, PATCHNAME_LENGTH);
		return new Patch(new String(patchNameBytes, Charset.forName("iso8859-2")), //
				bytes[DISKANT_MSB_POS], bytes[DISKANT_LSB_POS], bytes[DISKANT_PROGRAM_CHANGE_POS], //
				bytes[CHORDS_MSB_POS], bytes[CHORDS_LSB_POS], bytes[CHORDS_PROGRAM_CHANGE_POS], //
				bytes[BASS1_MSB_POS], bytes[BASS1_LSB_POS], bytes[BASS1_PROGRAM_CHANGE_POS], //
				bytes[BASS2_MSB_POS], bytes[BASS2_LSB_POS], bytes[BASS2_PROGRAM_CHANGE_POS], //
				bytes[HIGH_MSB_POS], bytes[HIGH_LSB_POS], bytes[HIGH_PROGRAM_CHANGE_POS], //
				bytes[LOW_MSB_POS], bytes[LOW_LSB_POS], bytes[LOW_PROGRAM_CHANGE_POS], //
				bytes[DRUMS_MSB_POS], bytes[DRUMS_LSB_POS], bytes[DRUMS_PROGRAM_CHANGE_POS], //
				bytes[SAMPLE_MSB_POS], bytes[SAMPLE_LSB_POS], bytes[SAMPLE_PROGRAM_CHANGE_POS], //
				bytes[SPLIT_MSB_POS], bytes[SPLIT_LSB_POS], bytes[SPLIT_PROGRAM_CHANGE_POS]);
	}
}
