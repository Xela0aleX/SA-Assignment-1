package cars;

import java.util.List;

public class CarBuilder {
    private Car car;

    public CarBuilder() {
        this.car = new Car();
    }
    
    public CarBuilder setName(String name) {
        car.setName(name);
        return this;
    }

    public CarBuilder setEngine(String engine) {
        car.setEngine(engine);
        return this;
    }

    public CarBuilder setTransmission(String transmission) {
        car.setTransmission(transmission);
        return this;
    }

    public CarBuilder addInterior(List<String> items) {
        for (String item : items) {
            car.addInterior(item);
        }
        return this;
    }

    public CarBuilder addExterior(List<String> items) {
        for (String item : items) {
            car.addExterior(item);
        }
        return this;
    }

    public CarBuilder addSafety(List<String> items) {
        for (String item : items) {
            car.addSafety(item);
        }
        return this;
    }
    
    public CarBuilder setColor(String color) {
        car.setColor(color);
        return this;
    }

    public Car build() {
        return car;
    }
}