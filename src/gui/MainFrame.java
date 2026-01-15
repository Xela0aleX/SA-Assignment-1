package gui;

import cars.Car;
import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private String selectedCarName;
    private Car builtCar;

    private WelcomePanel welcomePanel;
    private ConfigPanel configPanel;
    private SavePanel savePanel;

    public MainFrame() {
        setTitle("Car Management System App");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        welcomePanel = new WelcomePanel(this);
        configPanel = new ConfigPanel(this);
        savePanel = new SavePanel(this);

        mainPanel.add(welcomePanel, "WELCOME");
        mainPanel.add(configPanel, "CONFIG");
        mainPanel.add(savePanel, "SAVE");

        add(mainPanel);
    }

    public void showCard(String cardName) {
        if ("CONFIG".equals(cardName)) {
            configPanel.refreshOptions();
        }
        cardLayout.show(mainPanel, cardName);
    }

    public void setSelectedCarName(String name) {
        this.selectedCarName = name;
    }

    public String getSelectedCarName() {
        return selectedCarName;
    }

    public void setBuiltCar(Car car) {
        this.builtCar = car;
    }

    public Car getBuiltCar() {
        return builtCar;
    }
}