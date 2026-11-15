from email_service import EmailService
from sms_service import SMSService

class NotificationService:
    def __init__(self):
        self.email_service = EmailService()
        self.sms_service = SMSService()

    def notifyByEmail(self, message):
        self.email_service.send_email(message=message)

    def notifyBySMS(self, message):
        self.sms_service.send_sms(message=message)

ns = NotificationService()

ns.notifyByEmail("Hello From email")
ns.notifyBySMS("Hello From SMS")