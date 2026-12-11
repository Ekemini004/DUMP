public class PushNotification implements MessageSender{

    @Override
    public void SendMessage(String usermessage) {
        System.out.printf("Sending via Push Notification: %s%n", usermessage);
        System.out.println("sent!");

    }
}
