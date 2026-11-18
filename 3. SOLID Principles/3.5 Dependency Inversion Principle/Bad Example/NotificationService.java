// Bad Example - NotificationService directly depends on concrete classes

public class NotificationService {
    private EmailService emailService;
    private SMSService smsService;

    public NotificationService() {
        this.emailService = new EmailService();
        this.smsService = new SMSService();
    }

    public void notifyByEmail(String message) {
        emailService.sendEmail(message);
    }

    public void notifyBySMS(String message) {
        smsService.sendSms(message);
    }

    public static void main(String[] args) {
        NotificationService ns = new NotificationService();

        ns.notifyByEmail("Hello From email");
        ns.notifyBySMS("Hello From SMS");
    }
}

