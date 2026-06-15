package mg.scan.rabbitmq;

import com.rabbitmq.client.*;

import mg.scan.config.RabbitMQConfig;

public class QueueSender implements MessageSender {
    private final String queueName;
    private final Connection  connection;

    public QueueSender(String queueName) throws Exception {
        this.queueName = queueName;
        this.connection = RabbitMQConfig.getFactory().newConnection();
    }

    @Override
    public void sendMessage(String message) throws Exception {
        Channel channel = this.connection.createChannel();
        channel.queueDeclare(
            this.queueName, 
            true, 
            false, 
            false, 
            null
        );

        channel.basicPublish(
            "", 
            this.queueName, 
            null, 
            message.getBytes()
        );

        System.out.println("Message envoyé : " + message);
    }
}