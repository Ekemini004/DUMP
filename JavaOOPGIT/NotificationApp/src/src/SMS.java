public class SMS implements MessageSender{

    @Override
    public void SendMessage(String userMessage) {
       // Message message = new Message(userMessage);
        System.out.printf("Sending via SMS: %s%n", userMessage);
        System.out.println("sent!");

    }
}
