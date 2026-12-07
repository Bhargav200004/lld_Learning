public class Main {

    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();

        EmailMsgListener email1 = new EmailMsgListener("Bhargav");
        EmailMsgListener email2 = new EmailMsgListener("Rajkumar");
        EmailMsgListener email3 = new EmailMsgListener("Rohit");
        EmailMsgListener email4 = new EmailMsgListener("Prodma");
        EmailMsgListener email5 = new EmailMsgListener("Sameer");

        notificationService.subscrible(email1);
        notificationService.subscrible(email3);
        notificationService.subscrible(email5);

        notificationService.unSubscrible(email3);
        Store store = new Store(notificationService);
        store.newItemPromotions();
    }
}
