public class Main {

    public static void main(String[] args) {

        EventListener email1 = new EmailMsgListener("Bhargav");
        EventListener mobile1 = new MobileMsgListener("Rajkumar");
        EventListener email3 = new EmailMsgListener("Rohit");
        EventListener mobile2 = new MobileMsgListener("Prodma");
        EventListener email5 = new EmailMsgListener("Sameer");

        Store store = new Store();

        store.getNotificationService().subscrible(email1);
        store.getNotificationService().subscrible(email3);
        store.getNotificationService().subscrible(email5);

        store.getNotificationService().subscrible(mobile1);
        store.getNotificationService().subscrible(mobile2);

        store.newItemPromotions();
    }
}
