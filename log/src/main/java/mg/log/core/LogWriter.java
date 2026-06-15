package mg.log.core;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.time.LocalDateTime;

import com.fasterxml.jackson.databind.ObjectMapper;

public class LogWriter{
    public String logLocation ;

    public LogWriter(String logLocation){
        this.logLocation = logLocation;
    }

    public void write(String message) throws Exception{
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(logLocation,true));
            
            ObjectMapper mapper = new ObjectMapper();
            MessageContainer messageContainer = mapper.readValue(message, MessageContainer.class);
     
            writer.write(messageContainer.createMessage());

            writer.newLine();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            if(writer!=null) {
                writer.close();
            }
        }
    }

}