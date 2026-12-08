import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<EventListener> customers;

    public NotificationService() {
        customers = new ArrayList<>();
    }

    public void subscrible(EventListener listener) {
        customers.add(listener);
    }

    public void unSubscrible(EventListener listener) {
        customers.remove(listener);
    }

    public void notifyy() {
        customers.forEach(listener -> listener.update());
    }

}
