public class MSIManufacture extends Company {
    @Override
    public GPU getGpu() {
        return new MSIGpu();
    }

    @Override
    public Monitor getMonitor() {
        return new MSIMonitor();
    }
}
