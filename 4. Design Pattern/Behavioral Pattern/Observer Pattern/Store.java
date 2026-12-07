public class Store {
    private final NotificationService notificationService;

    public Store(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void newItemPromotions() {
        notificationService.notifyy();
    }

    public NotificationService getNotificationService() {
        return notificationService;
    }
}
