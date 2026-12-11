public class Email implements MessageSender{

    @Override
    public void SendMessage(String userMessage) {
        System.out.printf("Sending via Email: %s%n", userMessage);
        System.out.println("sent!");

    }
}
