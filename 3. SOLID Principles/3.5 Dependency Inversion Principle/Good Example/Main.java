public class Main {
    public static void main(String[] args) {
        SMSService smsService = new SMSService();
        EmailService emailService = new EmailService();
        SlackService slackService = new SlackService();

        NotificationService ns = new NotificationService(smsService);
        ns.notify("Hello Bhargav");

        ns = new NotificationService(emailService);
        ns.notify("Hello Bhargav");

        ns = new NotificationService(slackService);
        ns.notify("Hello Bhargav");
    }
}

