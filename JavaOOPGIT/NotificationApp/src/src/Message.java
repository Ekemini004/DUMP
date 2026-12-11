
public class Message {
    String MessageBody;
    //String TimeStamp;
    String sender;
    String receiver;

    public Message(String userMessageBody, String sender, String receiver) {
        this.MessageBody = userMessageBody;
        this.sender = sender;
        this.receiver = receiver;

    }



}
