package de.vanpeeheinz.midi.blueline.reader;

public record Patch(String patchName//
		, byte diskantMSB, byte diskantLSB, byte diskantProgramChange, //
		byte chordsMSB, byte chordsLSB, byte chordsProgramChange, //
		byte bass1MSB, byte bass1LSB, byte bass1ProgramChange, //
		byte bass2MSB, byte bass2LSB, byte bass2ProgramChange, //
		byte highMSB, byte highLSB, byte highProgramChange, //
		byte lowMSB, byte lowLSB, byte lowProgramChange, //
		byte drumsMSB, byte drumsLSB, byte drumsProgramChange, //
		byte sampleMSB, byte sampleLSB, byte sampleProgramChange, //
		byte splitMSB, byte splitLSB, byte splitProgramChange) {

}
