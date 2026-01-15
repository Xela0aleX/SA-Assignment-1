import cars.Car;
import cars.CarBuilder;
import data.CarDatabase;
import documents.Document;
import documents.DocumentFactory;

public class SimpleTests {
    public static void main(String[] args) {
        System.out.println("Running Tests...");
        int passed = 0;
        int failed = 0;

        // Test 1: Factory creates correct types
        try {
            Document d1 = DocumentFactory.createDocument("HTML");
            if (d1.getClass().getSimpleName().equals("HtmlDocument")) {
                System.out.println("[PASS] Factory created HtmlDocument");
                passed++;
            } else {
                throw new Exception("Wrong type created: " + d1.getClass().getSimpleName());
            }
        } catch (Exception e) {
            System.out.println("[FAIL] Factory HTML Test: " + e.getMessage());
            failed++;
        }

        // Test 2: Builder creates valid car (UPDATED FOR LISTS)
        try {
            java.util.List<String> dummyList = new java.util.ArrayList<>();
            dummyList.add("Feature A");
            
            Car c = new CarBuilder()
                    .setName("Test Car")
                    .setEngine("V8")
                    .setColor("Red")
                    .addInterior(dummyList)
                    .build();
            // toString() contains the set values
            if (c.toString().contains("V8") && c.toString().contains("Red") && c.toString().contains("Feature A")) {
                System.out.println("[PASS] Builder created valid car with properties");
                passed++;
            } else {
                throw new Exception("Car properties missing");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] Builder Valid Test: " + e.getMessage());
            failed++;
        }

        // Test 3: Database Data Integrity
        try {
            CarDatabase.CarOptions options = CarDatabase.getOptions("Car 1");
            if (options != null && options.engines.length > 0) {
                 String lastEngine = options.engines[options.engines.length - 1];
                 if ("Standard package".equals(lastEngine)) {
                     System.out.println("[PASS] Database includes Standard package option");
                     passed++;
                 } else {
                     throw new Exception("Standard package missing at end");
                 }
            } else {
                throw new Exception("Car 1 data missing");
            }
        } catch (Exception e) {
            System.out.println("[FAIL] Database Test: " + e.getMessage());
            failed++;
        }

        System.out.println("\nTest Results: " + passed + " Passed, " + failed + " Failed.");
    }
}