package mg.scan.rabbitmq;

import mg.scan.config.RabbitMQConfig;

import java.util.List;
import java.util.ArrayList;

import com.rabbitmq.client.*;

public class QueueReceiver implements MessageReceiver {
    private final String queueName;
    private List<String> messages;



    public QueueReceiver(String queueName) {
        this.queueName = queueName;
        this.messages = new ArrayList<>();
    }


    public void setMessage() throws Exception {
        Connection connection = RabbitMQConfig.getFactory().newConnection();
        Channel channel = connection.createChannel();
        channel.queueDeclare(
            this.queueName, 
            true, 
            false, 
            false, 
            null
        );

        DeliverCallback callback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            messages.add(message);     
            System.out.println("Message reçu : " + message);
        };

        channel.basicConsume(
            this.queueName,
            true,
            callback,
            consumerTag -> {}
        );   

    }

    @Override
    public String getMessage() throws Exception {
        return messages.isEmpty() ? null : messages.remove(0);
    }

}