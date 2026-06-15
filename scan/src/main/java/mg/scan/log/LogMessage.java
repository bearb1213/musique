package mg.scan.log;

import java.io.PrintWriter;
import java.io.StringWriter;

import com.fasterxml.jackson.databind.ObjectMapper;

public class LogMessage{
    public String code;
    public String title;
    public String content;

    public LogMessage(String code, String title, String content){
        this.code = code;
        this.title = title;
        this.content = content;
    }
    public LogMessage(){
    }

    public String toJson()throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(this);
        return json;        
    }

    public static LogMessage handleException(Exception e){
        StringWriter sw = new StringWriter();
        e.printStackTrace(new PrintWriter(sw));
        String trace = sw.toString();

        LogMessage lm = new LogMessage();
        lm.code="ERROR";
        lm.title=e.getMessage();
        lm.content=trace;

        return lm;
    }

}