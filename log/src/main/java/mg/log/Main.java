package mg.log;
import mg.log.config.AppConfig;
import mg.log.core.LogWriter;
import mg.log.rabbitmq.QueueReceiver;

public class Main {
    public static void main(String[] args) throws Exception {
        try {

            String logLocation = AppConfig.get("log.location");
            String logQueue = AppConfig.get("rabbitmq.queue.log");
            String message = null;


            LogWriter log = new LogWriter(logLocation);

            QueueReceiver receiver = new QueueReceiver(logQueue);
            while(true){
                receiver.setMessage();
                message = receiver.getMessage();
                if(message!=null){
                    log.write(message);
                }
                Thread.sleep(100);
            }
            
        } catch(Exception e ){
            e.printStackTrace();
        }

    }
}
