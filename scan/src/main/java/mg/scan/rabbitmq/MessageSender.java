package mg.scan.rabbitmq;

public interface MessageSender {
    void sendMessage(String message) throws Exception;
}