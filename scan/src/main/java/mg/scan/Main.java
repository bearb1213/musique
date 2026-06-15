package mg.scan;

import mg.scan.config.AppConfig;
import mg.scan.log.LogMessage;
import mg.scan.rabbitmq.QueueSender;

public class Main {
    public static void main(String[] args) {
        try{
            QueueSender sender = new QueueSender(AppConfig.get("rabbitmq.queue.log"));
            LogMessage lm = new LogMessage("SUCCESS", "test", "test d'envoie de log");
            sender.sendMessage(lm.toJson());
            throw new Exception("Test Error");

            // QueueReceiver receiver = new QueueReceiver(AppConfig.get("rabbitmq.queue.delete"));
            // receiver.setMessage();
            // String message = null;
            // while((message = receiver.getMessage()) == null) {
            //     Thread.sleep(100); // Attendre que le message soit reçu
            // }
            // System.out.println("Message reçu dans Main : " + message);
        }catch(Exception e) {
            e.printStackTrace();
            try {
                LogMessage lm = LogMessage.handleException(e);
                QueueSender sender = new QueueSender(AppConfig.get("rabbitmq.queue.log"));
                sender.sendMessage(lm.toJson());
            } catch (Exception ex) {
            }

        }
    }
}
