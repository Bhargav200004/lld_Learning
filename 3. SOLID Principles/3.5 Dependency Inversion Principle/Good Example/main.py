from notification_service import NotificationService
from sms_service import SMSService
from email_service import EmailService
from slack_service import SlackService

sms_service = SMSService()
email_service = EmailService()
slack_service = SlackService()

ns=NotificationService(sms_service)
ns.notify("Hello Bhargav")

ns=NotificationService(email_service)
ns.notify("Hello Bhargav")

ns=NotificationService(slack_service)
ns.notify("Hello Bhargav")