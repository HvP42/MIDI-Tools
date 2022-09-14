package de.vanpeeheinz.midi.blueline.reader;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.util.List;

import org.junit.jupiter.api.Test;

class BluelinePatchBankReaderTest {

	@Test
	void test() throws IOException {
		BluelinePatchBankReader bluelinePatchBankReader = new BluelinePatchBankReader(
				getClass().getResource("Example.bnk").getFile());
		List<Patch> processed = bluelinePatchBankReader.process();
		assertThat(processed).isNotEmpty();
		assertThat(processed.size()).isEqualTo(50);
	}

}
