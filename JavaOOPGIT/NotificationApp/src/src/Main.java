import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String messageInterface = """
                    
                     How do you want to send your message?
                     Type in the option as seen on this display.
                    ════════════════════════════════
                           Message channel options
                    ════════════════════════════════
                          SMS
                          Email
                          Push Notification
                    ════════════════════════════════
                    
                    """;

        System.out.println(messageInterface);

        String userChoice = input.nextLine();

        switch (userChoice) {
            case "SMS" -> {
                System.out.println("Hi, please whats your name: ");
                String senderName = input.nextLine();
                System.out.println("Enter a message to send via SMS: ");
                String usersMessage = input.nextLine();
                System.out.println("who do you want to send this message to?");
                String receiversName = input.nextLine();
                Message userMessage = new Message(senderName, usersMessage, receiversName);
               SMS sms = new SMS();
                sms.SendMessage(usersMessage);

            }

            case "Email"->{
                System.out.println("Enter a message to send via Email: ");
                String userMessage = input.nextLine();
                Email email = new Email();
                email.SendMessage(userMessage);
            }

            case "Push Notification"->{
                System.out.println("Enter a message to send via Push Notification: ");
                String userMessage = input.nextLine();
                PushNotification pushNotification = new PushNotification();
                pushNotification.SendMessage(userMessage);
            }

        }

    }
}