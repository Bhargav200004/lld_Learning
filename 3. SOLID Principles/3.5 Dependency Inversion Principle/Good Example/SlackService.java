public class SlackService implements NotificationChannel {
    @Override
    public void send(String message) {
        System.out.println("Sending Slack: " + message);
    }
}

