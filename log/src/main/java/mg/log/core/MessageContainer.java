package mg.log.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class MessageContainer{
    public String code;
    public String title;
    public String content;

    public MessageContainer(String code, String title, String content){
        this.code = code;
        this.title = title;
        this.content = content;
    }

    public MessageContainer(){
    }

    public String createMessage(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String message = String.format("%s \t[%s] \t%s\n\t%s",
                                        now.format(formatter),code,title,content);
        return message;
    }

}