package project.net;

public class Message {
    public MessageType type;
    public Object data;

    public Message(MessageType type, Object data) {
        this.type = type;
        this.data = data;
    }
}
