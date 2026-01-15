package cars;

import java.util.ArrayList;
import java.util.List;

public class Car {
    private String name;
    private String engine;
    private String transmission;
    private List<String> interior = new ArrayList<>();
    private List<String> exterior = new ArrayList<>();
    private List<String> safety = new ArrayList<>();
    private String color;

    protected void setName(String name) { this.name = name; }
    protected void setEngine(String engine) { this.engine = engine; }
    protected void setTransmission(String transmission) { this.transmission = transmission; }
    protected void addInterior(String item) { this.interior.add(item); }
    protected void addExterior(String item) { this.exterior.add(item); }
    protected void addSafety(String item) { this.safety.add(item); }
    protected void setColor(String color) { this.color = color; }

    @Override
    public String toString() {
        return "Car Configuration: " + name + "\n" +
               "================================\n" +
               "Engine:       " + engine + "\n" +
               "Transmission: " + transmission + "\n" +
               "Interior:     " + String.join(", ", interior) + "\n" +
               "Exterior:     " + String.join(", ", exterior) + "\n" +
               "Safety:       " + String.join(", ", safety) + "\n" +
               "Color:        " + color + "\n";
    }
}