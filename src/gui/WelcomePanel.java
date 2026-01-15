package gui;

import data.CarDatabase;
import javax.swing.*;
import java.awt.*;

public class WelcomePanel extends JPanel {
    private MainFrame mainFrame;
    private JComboBox<String> carSelector;

    public WelcomePanel(MainFrame frame) {
        this.mainFrame = frame;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel titleLabel = new JLabel("Hello to your Car Management System App");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        add(titleLabel, gbc);

        gbc.gridy++;
        carSelector = new JComboBox<>(CarDatabase.getCarNames());
        add(carSelector, gbc);

        gbc.gridy++;
        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e -> {
            String selected = (String) carSelector.getSelectedItem();
            mainFrame.setSelectedCarName(selected);
            mainFrame.showCard("CONFIG");
        });
        add(continueButton, gbc);
    }
}