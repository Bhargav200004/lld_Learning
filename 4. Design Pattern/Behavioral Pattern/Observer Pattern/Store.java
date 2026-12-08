public class Store {
    private final NotificationService notificationService;

    public Store() {
        this.notificationService = new NotificationService();
    }

    public void newItemPromotions() {
        notificationService.notifyy();
    }

    public NotificationService getNotificationService() {
        return notificationService;
    }
}
