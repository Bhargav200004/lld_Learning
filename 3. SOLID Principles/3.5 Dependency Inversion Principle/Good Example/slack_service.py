from notification_channel import NotificationChannel

class SlackService(NotificationChannel):
    def send(self, message):
        print(f"Sending Slack: {message}")