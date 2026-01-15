package gui;

import documents.Document;
import documents.DocumentFactory;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class SavePanel extends JPanel {
    private MainFrame mainFrame;
    private JComboBox<String> formatBox;
    private JLabel pathLabel;
    private String selectedPath;

    public SavePanel(MainFrame frame) {
        this.mainFrame = frame;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel title = new JLabel("Save Configuration");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        add(title, gbc);

        gbc.gridy++;
        add(new JLabel("Select Format:"), gbc);
        
        gbc.gridy++;
        formatBox = new JComboBox<>(DocumentFactory.getAvailableTypes());
        add(formatBox, gbc);

        gbc.gridy++;
        JButton chooseButton = new JButton("Choose Save Location...");
        pathLabel = new JLabel("No path selected");
        
        chooseButton.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Directory and Name");
            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                selectedPath = fileToSave.getAbsolutePath();
                pathLabel.setText(selectedPath);
            }
        });
        add(chooseButton, gbc);
        
        gbc.gridy++;
        add(pathLabel, gbc);

        gbc.gridy++;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> mainFrame.showCard("CONFIG"));

        JButton saveButton = new JButton("Save & Exit");
        saveButton.addActionListener(e -> {
            if (selectedPath == null || selectedPath.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select a save location first.");
                return;
            }
            try {
                String format = (String) formatBox.getSelectedItem();
                Document doc = DocumentFactory.createDocument(format);
                doc.setContent(mainFrame.getBuiltCar().toString());
                doc.save(selectedPath);
                
                JOptionPane.showMessageDialog(this, "Saved successfully!");
                System.exit(0);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving: " + ex.getMessage());
            }
        });

        buttonPanel.add(backButton);
        buttonPanel.add(saveButton);
        
        gbc.gridy++;
        add(buttonPanel, gbc);
    }
}