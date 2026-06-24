package unit1.log;

import org.springframework.stereotype.Component;

@Component
public class ULogger implements ILogger {
    @Override
       public void log(String log) {
        System.out.println("U: " + log.toUpperCase());
    }
}
