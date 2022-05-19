package de.vanpeeheinz.midi.blueline.reader;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class BluelineReaderTest {

	@Test
	void test() {
		String patchFile = "Abcdefghijkl.ptc";
		BluelineReader bluelineReader = new BluelineReader(getClass().getResource(patchFile).getFile());
		assertThat(bluelineReader.readAndStore()).isEqualTo(true);
		assertThat(bluelineReader.getRead()).isEqualTo(512);
		byte[] bytes = bluelineReader.getBytes();
		assertThat(bytes[0]).isEqualTo((byte) 'A');
	}

}
