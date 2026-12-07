import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<EmailMsgListener> customers;

    public NotificationService() {
        customers = new ArrayList<>();
    }

    public void subscrible(EmailMsgListener listener) {
        customers.add(listener);
    }

    public void unSubscrible(EmailMsgListener listener) {
        customers.remove(listener);
    }

    public void notifyy() {
        customers.forEach(listener -> listener.update());
    }

}
