public class MobileMsgListener implements EventListener {

    private final String MobileName;

    public MobileMsgListener(String MobileName) {
        this.MobileName = MobileName;
    }

    @Override
    public void update() {
        System.out.println("Sending Mobile to this " + this.MobileName);
    }
}
