package data;

import java.util.HashMap;
import java.util.Map;

public class CarDatabase {
    private static final Map<String, CarOptions> database = new HashMap<>();

    static {
        // Car 1
        database.put("Car 1", new CarOptions(
            new String[]{"1.0 Benzin", "1.2 Benzin", "1.6 Benzin", "2.0 Benzin"},
            new String[]{"Manual"},
            new String[]{"Fabric seats", "Built-in GPS", "15\" infotainment touchscreen", "All-weather floor mats"},
            new String[]{"Standard halogen headlights", "Panoramic sunroof"},
            new String[]{"ABS", "Rear camera", "Front + side airbags"},
            new String[]{"Arctic White", "Deep Ocean Blue", "Dark Red"}
        ));

        // Car 2
        database.put("Car 2", new CarOptions(
            new String[]{"2.4 Diesel", "2.6 Diesel", "3.0 Diesel", "3.6 Diesel"},
            new String[]{"Automatic"},
            new String[]{"Leather seats", "Dual-zone climate control", "Premium sound system", "Built-in GPS", "17\" infotainment touchscreen"},
            new String[]{"LED headlights", "Panoramic glass roof"},
            new String[]{"ABS", "Airbags (Front, Side, Curtain)", "Blind spot monitoring", "Lane-keep assist", "360° camera"},
            new String[]{"White", "Light blue", "Fire Red", "Midnight Black"}
        ));

        // Car 3
        database.put("Car 3", new CarOptions(
            new String[]{"2.0 Benzin", "2.4 Benzin", "3.0 Benzin", "4.0 Benzin"},
            new String[]{"Automatic"},
            new String[]{"Alcantara sport seats", "Digital cockpit", "Premium sound system", "19\" infotainment touchscreen"},
            new String[]{"Carbon fiber roof", "Sport exhaust system", "LED headlights"},
            new String[]{"Performance traction control", "Adaptive stability management", "ABS", "Airbags (Front, Side, Curtain)"},
            new String[]{"Fire Red", "Grey", "Midnight Black"}
        ));

        // Car 4
        database.put("Car 4", new CarOptions(
            new String[]{"3.0 Diesel", "3.6 Diesel", "4.0 Diesel"},
            new String[]{"Automatic"},
            new String[]{"Leather-reinforced seats", "All-weather floor mats", "17\" infotainment touchscreen", "Built-in GPS"},
            new String[]{"Steel skid plates", "Roof-mounted LED bar", "Standard halogen headlights"},
            new String[]{"Hill descent control", "Traction management system", "Rear camera", "ABS"},
            new String[]{"Deep Ocean Blue", "Red", "Dark Red", "Grey", "Midnight Black"}
        ));

        // Car 5
        database.put("Car 5", new CarOptions(
            new String[]{"2.4 Benzin", "3.0 Benzin", "4.0 Benzin"},
            new String[]{"Automatic"},
            new String[]{"Vegan leather seats", "Heated + ventilated seats", "3-zone climate control", "Digital cockpit", "19\" infotainment touchscreen"},
            new String[]{"Panoramic glass roof", "LED headlights"},
            new String[]{"Advanced autopilot", "Automatic emergency braking", "360° camera", "Blind spot monitoring", "ABS"},
            new String[]{"Fire Red", "Grey", "Midnight Black", "Arctic White", "Blue"}
        ));
    }

    public static String[] getCarNames() {
        return new String[]{"Car 1", "Car 2", "Car 3", "Car 4", "Car 5"};
    }

    public static CarOptions getOptions(String carName) {
        return database.get(carName);
    }

    public static class CarOptions {
        public String[] engines;
        public String[] transmissions;
        public String[] interiors;
        public String[] exteriors;
        public String[] safeties;
        public String[] colors;

        public CarOptions(String[] engines, String[] transmissions, String[] interiors, String[] exteriors, String[] safeties, String[] colors) {
            this.engines = addStandard(engines);
            this.transmissions = addStandard(transmissions);
            this.interiors = addStandard(interiors);
            this.exteriors = addStandard(exteriors);
            this.safeties = addStandard(safeties);
            this.colors = addStandard(colors);
        }

        private String[] addStandard(String[] arr) {
            String[] newArr = new String[arr.length + 1];
            System.arraycopy(arr, 0, newArr, 0, arr.length);
            newArr[arr.length] = "Standard package";
            return newArr;
        }
    }
}