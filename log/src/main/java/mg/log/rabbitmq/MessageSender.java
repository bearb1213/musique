package mg.log.rabbitmq;

public interface MessageSender {
    void sendMessage(String message) throws Exception;
}