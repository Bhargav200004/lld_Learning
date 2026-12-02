public class AsuManufacture extends Company {
    @Override
    public GPU getGpu() {
        return new AsusGpu();
    }

    @Override
    public Monitor getMonitor() {
        return new AsusMonitor();
    }
}
