package de.vanpeeheinz.midi.blueline.reader;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

final class PatchBankExportFrame extends JFrame {
	private final JTextField inputPath = new JTextField();
	private final JTextField outputPath = new JTextField();

	PatchBankExportFrame() {
		super("Blueline Patch CSV Export");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		outputPath.setText("patches.csv");

		JPanel paths = new JPanel(new BorderLayout(0, 10));
		paths.setBorder(BorderFactory.createEmptyBorder(12, 12, 8, 12));
		paths.add(createPathRow("Eingabedatei:", inputPath, "Auswählen...",
				this::chooseInputFile), BorderLayout.NORTH);
		paths.add(createPathRow("CSV-Ausgabe:", outputPath, "Speicherort...",
				this::chooseOutputFile), BorderLayout.CENTER);

		JButton exportButton = new JButton("Exportieren");
		exportButton.addActionListener(event -> export());
		JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		actions.setBorder(BorderFactory.createEmptyBorder(0, 12, 8, 12));
		actions.add(exportButton);

		add(paths, BorderLayout.CENTER);
		add(actions, BorderLayout.SOUTH);
		setSize(640, 165);
		setLocationRelativeTo(null);
		setVisible(true);
	}

	private JPanel createPathRow(String labelText, JTextField pathField, String buttonText, Runnable chooseFile) {
		JPanel row = new JPanel(new BorderLayout(8, 0));
		JLabel label = new JLabel(labelText);
		label.setPreferredSize(new java.awt.Dimension(105, 25));
		row.add(label, BorderLayout.WEST);
		row.add(pathField, BorderLayout.CENTER);
		JButton browseButton = new JButton(buttonText);
		browseButton.addActionListener(event -> chooseFile.run());
		row.add(browseButton, BorderLayout.EAST);
		return row;
	}

	private void chooseInputFile() {
		JFileChooser chooser = new JFileChooser();
		chooser.setFileFilter(new FileNameExtensionFilter("Patch-Bank (*.bnk)", "bnk"));
		if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
			inputPath.setText(chooser.getSelectedFile().getAbsolutePath());
		}
	}

	private void chooseOutputFile() {
		JFileChooser chooser = new JFileChooser();
		chooser.setFileFilter(new FileNameExtensionFilter("CSV-Datei (*.csv)", "csv"));
		chooser.setSelectedFile(new File("patches.csv"));
		if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
			outputPath.setText(chooser.getSelectedFile().getAbsolutePath());
		}
	}

	private void export() {
		try {
			Path input = Path.of(inputPath.getText().trim()).toAbsolutePath().normalize();
			Path output = resolveOutputPath(Path.of(outputPath.getText().trim()));
			if (!Files.isRegularFile(input) || !Files.isReadable(input)) {
				showError("Die Eingabedatei ist nicht lesbar.");
				return;
			}
			if (input.equals(output)) {
				showError("Eingabe- und Ausgabedatei müssen verschieden sein.");
				return;
			}
			int patchCount = exportPatchBank(input, output);
			JOptionPane.showMessageDialog(this, patchCount + " Patches wurden nach " + output + " exportiert.",
					"Export abgeschlossen", JOptionPane.INFORMATION_MESSAGE);
		} catch (IOException | InvalidPathException e) {
			showError("Export fehlgeschlagen: " + e.getMessage());
		}
	}

	static int exportPatchBank(Path input, Path output) throws IOException {
		output = resolveOutputPath(output);
		List<Patch> patches = new BluelinePatchBankReader(input.toString()).process();
		try (BufferedWriter writer = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
			PatchCsvExporter.writeCsv(patches, writer);
		}
		return patches.size();
	}

	private static Path resolveOutputPath(Path output) {
		Path normalized = output.toAbsolutePath().normalize();
		return Files.isDirectory(normalized) ? normalized.resolve("patches.csv") : normalized;
	}

	private void showError(String message) {
		JOptionPane.showMessageDialog(this, message, "Fehler", JOptionPane.ERROR_MESSAGE);
	}
}
