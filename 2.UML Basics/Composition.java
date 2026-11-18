// Composition Example - Car "owns" Engine (strong ownership)

class Engine {
    private String engineType;
    private int horsepower;

    public Engine(String engineType, int horsepower) {
        this.engineType = engineType;
        this.horsepower = horsepower;
    }

    public String getDetails() {
        return engineType + " Engine (" + horsepower + " HP)";
    }

    public void start() {
        System.out.println(engineType + " engine started!");
    }
}

class Car {
    private String brand;
    private String model;
    private Engine engine; // Composition: Engine is created inside Car

    public Car(String brand, String model, String engineType, int horsepower) {
        this.brand = brand;
        this.model = model;
        this.engine = new Engine(engineType, horsepower);
    }

    public void getCarDetails() {
        System.out.println("\nCar: " + brand + " " + model);
        System.out.println("Engine: " + engine.getDetails());
    }

    public void startCar() {
        System.out.println("\nStarting " + brand + " " + model);
        engine.start();
        System.out.println("Car is ready to drive!");
    }
}

public class Composition {
    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Fortuner", "Diesel", 204);

        myCar.getCarDetails();
        myCar.startCar();
    }
}

