package de.vanpeeheinz.midi.blueline.reader;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BluelinePatchReaderTest {

	@Test
	void test() {
		String patchFile = "Abcdefghijkl.ptc";
		BluelinePatchReader bluelineReader = new BluelinePatchReader(getClass().getResource(patchFile).getFile());
		assertThat(bluelineReader.readAndStore()).isEqualTo(true);
		assertThat(bluelineReader.getRead()).isEqualTo(512);
		byte[] bytes = bluelineReader.getBytes();
		assertThat(bytes[0]).isEqualTo((byte) 'A');
		assertThat(bluelineReader.getPatchName()).isEqualTo("Abcdefghijkl");
		assertThat(bluelineReader.getDiskantMSB()).isEqualTo((byte) 0);
		assertThat(bluelineReader.getDiskantLSB()).isEqualTo((byte) 1);
		assertThat(bluelineReader.getDiskantProgramChange()).isEqualTo((byte) 0);
		assertThat(bluelineReader.getChordMSB()).isEqualTo((byte) 1);
		assertThat(bluelineReader.getChordLSB()).isEqualTo((byte) 1);
		assertThat(bluelineReader.getChordProgramChange()).isEqualTo((byte) 0);
		assertThat(bluelineReader.getSplitMSB()).isEqualTo((byte) 6);
		assertThat(bluelineReader.getSplitLSB()).isEqualTo((byte) 1);
		assertThat(bluelineReader.getSplitProgramChange()).isEqualTo((byte) 6);
	}

}
