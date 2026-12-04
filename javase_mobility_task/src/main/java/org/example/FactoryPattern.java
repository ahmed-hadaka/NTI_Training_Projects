package org.example;
public class FactoryPattern{

    interface Notification{
        void notifyUser(String message);
    }

    class EmailNotification implements Notification {
        public void notifyUser(String message) {
            System.out.println("Sending EMAIL: " + message);
        }
    }

    class SmsNotification implements Notification {
        public void notifyUser(String message) {
            System.out.println("Sending SMS: " + message);
        }
    }

     class NotificationInitializer{

        public Notification notification;

        public NotificationInitializer(Notification notification){
            this.notification = notification;
        }

        public void executeNotification(String msg){
            notification.notifyUser(msg);
        }

    }

    public void main(String[] args) {
        String msg = "SMS notification!";
        NotificationInitializer notificationInitializer = new NotificationInitializer(new SmsNotification());
        notificationInitializer.executeNotification(msg);
    }
}

//// --- Concrete Product Classes ---
//class EmailNotification {
//    public void notifyUser(String message) {
//        System.out.println("Sending EMAIL: " + message);
//    }
//}
//
//class SmsNotification {
//    public void notifyUser(String message) {
//        System.out.println("Sending SMS: " + message);
//    }
//}
//
//// --- The Problematic Client Code ---
//public class NotificationService {
//
//    public void sendNotification(String channel, String message) {
//        System.out.println("[Log] Preparing to send notification...");
//
//        // BAD: Object creation is hardcoded and mixed with business logic.
//        if (channel.equalsIgnoreCase("EMAIL")) {
//            EmailNotification email = new EmailNotification();
//            email.notifyUser(message);
//        } else if (channel.equalsIgnoreCase("SMS")) {
//            SmsNotification sms = new SmsNotification();
//            sms.notifyUser(message);
//        } else {
//            throw new IllegalArgumentException("Unknown channel: " + channel);
//        }
//    }
//
//    public static void main(String[] args) {
//        NotificationService service = new NotificationService();
//        service.sendNotification("EMAIL", "Welcome to the course!");
//        service.sendNotification("SMS", "Your code is 1234.");
//    }
//}