public class Vehical {
    DriverStrategy driverStrategy;

    Vehical(DriverStrategy driverStrategy) {
        this.driverStrategy = driverStrategy;
    }

    public void drive() {
        driverStrategy.drive();
    }
}
