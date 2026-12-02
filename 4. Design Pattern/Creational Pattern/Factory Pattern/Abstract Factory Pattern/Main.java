public class Main {
    public static void main(String[] args) {
        Company msi = new MSIManufacture();
        GPU misGPU = msi.getGpu();
        Monitor msiMonitor = msi.getMonitor();

        misGPU.assemble();
        msiMonitor.assemble();

        Company asus = new AsuManufacture();
        GPU asusGPU = asus.getGpu();
        Monitor asusMonitor = asus.getMonitor();

        asusGPU.assemble();
        asusMonitor.assemble();
    }
}
