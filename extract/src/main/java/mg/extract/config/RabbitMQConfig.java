package mg.extract.config;

import com.rabbitmq.client.ConnectionFactory;
import mg.extract.config.AppConfig;

public class RabbitMQConfig {

    private static final ConnectionFactory factory =
            new ConnectionFactory();

    static {

        factory.setHost(
                AppConfig.get("rabbitmq.host")
        );

        factory.setPort(
                AppConfig.getInt("rabbitmq.port")
        );

        factory.setUsername(
                AppConfig.get("rabbitmq.username")
        );

        factory.setPassword(
                AppConfig.get("rabbitmq.password")
        );
    }

    public static ConnectionFactory getFactory() {
        return factory;
    }
}