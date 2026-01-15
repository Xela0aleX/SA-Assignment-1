package gui;

import cars.CarBuilder;
import data.CarDatabase;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ConfigPanel extends JPanel {
    private MainFrame mainFrame;
    private JLabel titleLabel;
    
    // Single Select
    private JComboBox<String> engineBox;
    private JComboBox<String> transmissionBox;
    private JComboBox<String> colorBox;
    
    // Multi Select
    private JPanel interiorPanel;
    private JPanel exteriorPanel;
    private JPanel safetyPanel;

    public ConfigPanel(MainFrame frame) {
        this.mainFrame = frame;
        setLayout(new BorderLayout());

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10)); // Split screen
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        titleLabel = new JLabel("Car Name", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        
        JLabel subTitle = new JLabel("Please choose the wished Car configurations", SwingConstants.CENTER);

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        topPanel.add(titleLabel);
        topPanel.add(subTitle);
        add(topPanel, BorderLayout.NORTH);

        // Left Side: Single Selections (Dropdowns)
        JPanel leftPanel = new JPanel(new GridLayout(6, 1, 5, 5));
        engineBox = new JComboBox<>();
        transmissionBox = new JComboBox<>();
        colorBox = new JComboBox<>();
        
        leftPanel.add(new JLabel("Engine:"));
        leftPanel.add(engineBox);
        leftPanel.add(new JLabel("Transmission:"));
        leftPanel.add(transmissionBox);
        leftPanel.add(new JLabel("Color:"));
        leftPanel.add(colorBox);

        // Right Side: Multi Selections (Scrollable Checkboxes)
        JPanel rightPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        
        interiorPanel = new JPanel();
        interiorPanel.setLayout(new BoxLayout(interiorPanel, BoxLayout.Y_AXIS));
        
        exteriorPanel = new JPanel();
        exteriorPanel.setLayout(new BoxLayout(exteriorPanel, BoxLayout.Y_AXIS));
        
        safetyPanel = new JPanel();
        safetyPanel.setLayout(new BoxLayout(safetyPanel, BoxLayout.Y_AXIS));

        rightPanel.add(createScrollGroup("Interior Features:", interiorPanel));
        rightPanel.add(createScrollGroup("Exterior Options:", exteriorPanel));
        rightPanel.add(createScrollGroup("Safety Features:", safetyPanel));

        centerPanel.add(leftPanel);
        centerPanel.add(rightPanel);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> mainFrame.showCard("WELCOME"));
        
        JButton nextButton = new JButton("Next");
        nextButton.addActionListener(e -> {
            buildCar();
            mainFrame.showCard("SAVE");
        });

        bottomPanel.add(backButton);
        bottomPanel.add(nextButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JScrollPane createScrollGroup(String title, JPanel panel) {
        JPanel container = new JPanel(new BorderLayout());
        container.add(new JLabel(title), BorderLayout.NORTH);
        JScrollPane scroll = new JScrollPane(panel);
        container.add(scroll, BorderLayout.CENTER);
        return scroll; // Return scroll directly to add to grid
    }

    public void refreshOptions() {
        String carName = mainFrame.getSelectedCarName();
        titleLabel.setText(carName);
        
        CarDatabase.CarOptions options = CarDatabase.getOptions(carName);
        
        updateBox(engineBox, options.engines);
        updateBox(transmissionBox, options.transmissions);
        updateBox(colorBox, options.colors);
        
        updateCheckboxes(interiorPanel, options.interiors);
        updateCheckboxes(exteriorPanel, options.exteriors);
        updateCheckboxes(safetyPanel, options.safeties);
    }

    private void updateBox(JComboBox<String> box, String[] items) {
        box.removeAllItems();
        for (String item : items) {
            box.addItem(item);
        }
    }
    
    private void updateCheckboxes(JPanel panel, String[] items) {
        panel.removeAll();
        for (String item : items) {
            JCheckBox cb = new JCheckBox(item);
            panel.add(cb);
        }
        panel.revalidate();
        panel.repaint();
    }

    private List<String> getSelectedItems(JPanel panel) {
        List<String> selected = new ArrayList<>();
        for (Component c : panel.getComponents()) {
            if (c instanceof JCheckBox) {
                JCheckBox cb = (JCheckBox) c;
                if (cb.isSelected()) {
                    selected.add(cb.getText());
                }
            }
        }
        return selected;
    }

    private void buildCar() {
        CarBuilder builder = new CarBuilder();
        builder.setName(mainFrame.getSelectedCarName())
               .setEngine((String) engineBox.getSelectedItem())
               .setTransmission((String) transmissionBox.getSelectedItem())
               .setColor((String) colorBox.getSelectedItem())
               .addInterior(getSelectedItems(interiorPanel))
               .addExterior(getSelectedItems(exteriorPanel))
               .addSafety(getSelectedItems(safetyPanel));
        
        mainFrame.setBuiltCar(builder.build());
    }
}