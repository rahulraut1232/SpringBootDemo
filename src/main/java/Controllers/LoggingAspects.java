package Controllers;

import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@Aspect
public class LoggingAspects {

    publc void logger(String message){
        System.out.println(message);
    }

}
