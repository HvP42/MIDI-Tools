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
		Patch patch = bluelineReader.getPatch();
		assertThat(patch.patchName()).isEqualTo("Abcdefghijkl");
		assertThat(patch.diskantMSB()).isEqualTo((byte) 0);
		assertThat(patch.diskantLSB()).isEqualTo((byte) 1);
		assertThat(patch.diskantProgramChange()).isEqualTo((byte) 0);
		assertThat(patch.chordsMSB()).isEqualTo((byte) 1);
		assertThat(patch.chordsLSB()).isEqualTo((byte) 1);
		assertThat(patch.chordsProgramChange()).isEqualTo((byte) 0);
		assertThat(patch.sampleMSB()).isEqualTo((byte) 44);
		assertThat(patch.sampleLSB()).isEqualTo((byte) 1);
		assertThat(patch.sampleProgramChange()).isEqualTo((byte) 5);
		assertThat(patch.splitMSB()).isEqualTo((byte) 6);
		assertThat(patch.splitLSB()).isEqualTo((byte) 1);
		assertThat(patch.splitProgramChange()).isEqualTo((byte) 6);
	}

}
